package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;
public final class td6 extends Handler implements Runnable {
    public final int a;
    public final ud6 b;
    public final long c;
    public rd6 d;
    public IOException e;
    public int f;
    public Thread h;
    public boolean n;
    public volatile boolean r;
    public final v07 s;

    public td6(v07 v07Var, Looper looper, ud6 ud6Var, rd6 rd6Var, int i, long j) {
        super(looper);
        this.s = v07Var;
        this.b = ud6Var;
        this.d = rd6Var;
        this.a = i;
        this.c = j;
    }

    public final void a(boolean z) {
        this.r = z;
        this.e = null;
        if (hasMessages(1)) {
            this.n = true;
            removeMessages(1);
            if (!z) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                this.n = true;
                this.b.e();
                Thread thread = this.h;
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
        if (z) {
            this.s.c = null;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            rd6 rd6Var = this.d;
            rd6Var.getClass();
            rd6Var.w(this.b, elapsedRealtime, elapsedRealtime - this.c, true);
            this.d = null;
        }
    }

    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        rd6 rd6Var = this.d;
        rd6Var.getClass();
        rd6Var.W0(this.b, elapsedRealtime, j, this.f);
        this.e = null;
        v07 v07Var = this.s;
        td6 td6Var = (td6) v07Var.c;
        td6Var.getClass();
        ((ke9) v07Var.b).execute(td6Var);
    }

    @Override
    public final void handleMessage(Message message) {
        boolean z;
        if (!this.r) {
            int i = message.what;
            if (i == 1) {
                b();
            } else if (i != 4) {
                this.s.c = null;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = elapsedRealtime - this.c;
                rd6 rd6Var = this.d;
                rd6Var.getClass();
                if (this.n) {
                    rd6Var.w(this.b, elapsedRealtime, j, false);
                    return;
                }
                int i2 = message.what;
                if (i2 != 2) {
                    if (i2 == 3) {
                        IOException iOException = (IOException) message.obj;
                        this.e = iOException;
                        int i3 = this.f + 1;
                        this.f = i3;
                        sd6 f2 = rd6Var.f2(this.b, elapsedRealtime, j, iOException, i3);
                        byte b = f2.a;
                        if (b == 3) {
                            this.s.d = this.e;
                            return;
                        } else if (b != 2) {
                            if (b == 1) {
                                this.f = 1;
                            }
                            long j2 = f2.b;
                            if (j2 == -9223372036854775807L) {
                                j2 = Math.min((this.f - 1) * 1000, 5000);
                            }
                            v07 v07Var = this.s;
                            if (((td6) v07Var.c) == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            x1f.p(z);
                            v07Var.c = this;
                            if (j2 > 0) {
                                sendEmptyMessageDelayed(1, j2);
                                return;
                            } else {
                                b();
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    return;
                }
                try {
                    rd6Var.g0(this.b, elapsedRealtime, j);
                } catch (RuntimeException e) {
                    ald.d("LoadTask", "Unexpected exception handling load completed", e);
                    this.s.d = new wd6(e);
                }
            } else {
                throw ((Error) message.obj);
            }
        }
    }

    @Override
    public final void run() {
        boolean z;
        try {
            synchronized (this) {
                z = this.n;
                this.h = Thread.currentThread();
            }
            if (!z) {
                Trace.beginSection("load:".concat(this.b.getClass().getSimpleName()));
                try {
                    this.b.a();
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
            synchronized (this) {
                this.h = null;
                Thread.interrupted();
            }
            if (!this.r) {
                sendEmptyMessage(2);
            }
        } catch (IOException e) {
            if (!this.r) {
                obtainMessage(3, e).sendToTarget();
            }
        } catch (Error e2) {
            if (!this.r) {
                ald.d("LoadTask", "Unexpected error loading stream", e2);
                obtainMessage(4, e2).sendToTarget();
            }
            throw e2;
        } catch (Exception e3) {
            if (!this.r) {
                ald.d("LoadTask", "Unexpected exception loading stream", e3);
                obtainMessage(3, new wd6(e3)).sendToTarget();
            }
        } catch (OutOfMemoryError e4) {
            if (!this.r) {
                ald.d("LoadTask", "OutOfMemory error loading stream", e4);
                obtainMessage(3, new wd6(e4)).sendToTarget();
            }
        }
    }
}
