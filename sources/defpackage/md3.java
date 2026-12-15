package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
public final class md3 extends Handler {
    public final byte a = 1;
    public boolean b;
    public final Object c;

    public md3(d17 d17Var, Looper looper) {
        super(looper);
        this.c = d17Var;
        this.b = false;
    }

    public final boolean a(Message message, vy6 vy6Var) {
        Throwable iOException;
        long min;
        nd3 nd3Var = (nd3) message.obj;
        if (nd3Var.b) {
            int i = nd3Var.e + 1;
            nd3Var.e = i;
            ((od3) this.c).i.getClass();
            if (i <= 3) {
                bh6 bh6Var = new bh6(nd3Var.a, vy6Var.a, SystemClock.elapsedRealtime());
                bh6Var.d = vy6Var.b;
                bh6Var.e = vy6Var.c;
                bh6Var.f = SystemClock.elapsedRealtime() - nd3Var.c;
                bh6Var.g = vy6Var.d;
                ch6 ch6Var = new ch6(bh6Var);
                if (vy6Var.getCause() instanceof IOException) {
                    iOException = (IOException) vy6Var.getCause();
                } else {
                    iOException = new IOException(vy6Var.getCause());
                }
                aif aifVar = ((od3) this.c).i;
                int i2 = nd3Var.e;
                aifVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof w68) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof uo5) && !(iOException instanceof jh6) && (!(iOException instanceof fa3) || ((fa3) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((od3) this.c).o) {
                        yl4 yl4Var = ((od3) this.c).y;
                        if (yl4Var != null) {
                            ((wu5) yl4Var.b).c(ch6Var);
                        }
                    }
                    synchronized (this) {
                        if (this.b) {
                            return false;
                        }
                        sendMessageDelayed(Message.obtain(message), min);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final synchronized void b() {
        removeCallbacksAndMessages(null);
        this.b = true;
    }

    @Override
    public final void handleMessage(Message message) {
        uy6 uy6Var;
        ch6 ch6Var;
        switch (this.a) {
            case 0:
                nd3 nd3Var = (nd3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            od3 od3Var = (od3) this.c;
                            uy6 q = od3Var.k.q(od3Var.l, (a94) nd3Var.d);
                            synchronized (((od3) this.c).o) {
                                try {
                                    yl4 yl4Var = ((od3) this.c).y;
                                    if (yl4Var != null && (ch6Var = q.b) != null) {
                                        bh6 a = ch6Var.a();
                                        a.a = nd3Var.a;
                                        a.f = SystemClock.elapsedRealtime() - nd3Var.c;
                                        ((wu5) yl4Var.b).c(new ch6(a));
                                    }
                                } finally {
                                }
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        uy6Var = ((od3) this.c).k.r((b94) nd3Var.d);
                    }
                } catch (vy6 e) {
                    boolean a2 = a(message, e);
                    uy6Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    lqd.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    uy6Var = e2;
                }
                aif aifVar = ((od3) this.c).i;
                long j = nd3Var.a;
                aifVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((od3) this.c).n.obtainMessage(message.what, Pair.create(nd3Var.d, uy6Var)).sendToTarget();
                    }
                }
                return;
            default:
                d17 d17Var = (d17) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            w37.D(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            d17Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            d17Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            hv6 hv6Var = (hv6) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            w37.D((Bundle) message.obj);
                            return;
                        case 8:
                            d17Var.d();
                            return;
                        case 9:
                            ((Integer) message.obj).getClass();
                            return;
                        case 10:
                        default:
                            return;
                        case 11:
                            ((Boolean) message.obj).getClass();
                            return;
                        case 12:
                            ((Integer) message.obj).getClass();
                            return;
                    }
                }
                return;
        }
    }

    public md3(od3 od3Var, Looper looper) {
        super(looper);
        this.c = od3Var;
    }
}
