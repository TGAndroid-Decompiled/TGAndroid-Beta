package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;
public final class df6 extends Handler implements Runnable {
    public final int a;
    public final ef6 b;
    public final long c;
    public bf6 d;
    public IOException e;
    public int f;
    public Thread h;
    public boolean n;
    public volatile boolean r;
    public final f27 s;

    public df6(f27 f27Var, Looper looper, ef6 ef6Var, bf6 bf6Var, int i, long j) {
        super(looper);
        this.s = f27Var;
        this.b = ef6Var;
        this.d = bf6Var;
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
                this.b.c();
                Thread thread = this.h;
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
        if (z) {
            this.s.c = null;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            bf6 bf6Var = this.d;
            bf6Var.getClass();
            bf6Var.w(this.b, elapsedRealtime, elapsedRealtime - this.c, true);
            this.d = null;
        }
    }

    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.c;
        bf6 bf6Var = this.d;
        bf6Var.getClass();
        bf6Var.K0(this.b, elapsedRealtime, j, this.f);
        this.e = null;
        f27 f27Var = this.s;
        df6 df6Var = (df6) f27Var.c;
        df6Var.getClass();
        ((qg9) f27Var.b).execute(df6Var);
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
                bf6 bf6Var = this.d;
                bf6Var.getClass();
                if (this.n) {
                    bf6Var.w(this.b, elapsedRealtime, j, false);
                    return;
                }
                int i2 = message.what;
                if (i2 != 2) {
                    if (i2 == 3) {
                        IOException iOException = (IOException) message.obj;
                        this.e = iOException;
                        int i3 = this.f + 1;
                        this.f = i3;
                        cf6 b2 = bf6Var.b2(this.b, elapsedRealtime, j, iOException, i3);
                        byte b = b2.a;
                        if (b == 3) {
                            this.s.d = this.e;
                            return;
                        } else if (b != 2) {
                            if (b == 1) {
                                this.f = 1;
                            }
                            long j2 = b2.b;
                            if (j2 == -9223372036854775807L) {
                                j2 = Math.min((this.f - 1) * 1000, 5000);
                            }
                            f27 f27Var = this.s;
                            if (((df6) f27Var.c) == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            u4f.p(z);
                            f27Var.c = this;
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
                    bf6Var.e0(this.b, elapsedRealtime, j);
                } catch (RuntimeException e) {
                    vnd.d("LoadTask", "Unexpected exception handling load completed", e);
                    this.s.d = new gf6(e);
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
                vnd.d("LoadTask", "Unexpected error loading stream", e2);
                obtainMessage(4, e2).sendToTarget();
            }
            throw e2;
        } catch (Exception e3) {
            if (!this.r) {
                vnd.d("LoadTask", "Unexpected exception loading stream", e3);
                obtainMessage(3, new gf6(e3)).sendToTarget();
            }
        } catch (OutOfMemoryError e4) {
            if (!this.r) {
                vnd.d("LoadTask", "OutOfMemory error loading stream", e4);
                obtainMessage(3, new gf6(e4)).sendToTarget();
            }
        }
    }
}
