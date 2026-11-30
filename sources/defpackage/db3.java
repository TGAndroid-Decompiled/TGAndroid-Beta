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
public final class db3 extends Handler {
    public final byte a = 1;
    public boolean b;
    public final Object c;

    public db3(ex6 ex6Var, Looper looper) {
        super(looper);
        this.c = ex6Var;
        this.b = false;
    }

    public final boolean a(Message message, vu6 vu6Var) {
        Throwable iOException;
        long min;
        eb3 eb3Var = (eb3) message.obj;
        if (eb3Var.b) {
            int i = eb3Var.e + 1;
            eb3Var.e = i;
            ((fb3) this.c).i.getClass();
            if (i <= 3) {
                qc6 qc6Var = new qc6(eb3Var.a, vu6Var.a, SystemClock.elapsedRealtime());
                qc6Var.d = vu6Var.b;
                qc6Var.e = vu6Var.c;
                qc6Var.f = SystemClock.elapsedRealtime() - eb3Var.c;
                qc6Var.g = vu6Var.d;
                rc6 rc6Var = new rc6(qc6Var);
                if (vu6Var.getCause() instanceof IOException) {
                    iOException = (IOException) vu6Var.getCause();
                } else {
                    iOException = new IOException(vu6Var.getCause());
                }
                obf obfVar = ((fb3) this.c).i;
                int i2 = eb3Var.e;
                obfVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof l18) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof nk5) && !(iOException instanceof yc6) && (!(iOException instanceof w73) || ((w73) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((fb3) this.c).o) {
                        yj3 yj3Var = ((fb3) this.c).y;
                        if (yj3Var != null) {
                            ((pq5) yj3Var.b).c(rc6Var);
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
        uu6 uu6Var;
        rc6 rc6Var;
        switch (this.a) {
            case 0:
                eb3 eb3Var = (eb3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            fb3 fb3Var = (fb3) this.c;
                            uu6 o = fb3Var.k.o(fb3Var.l, (m64) eb3Var.d);
                            synchronized (((fb3) this.c).o) {
                                yj3 yj3Var = ((fb3) this.c).y;
                                if (yj3Var != null && (rc6Var = o.b) != null) {
                                    qc6 a = rc6Var.a();
                                    a.a = eb3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - eb3Var.c;
                                    ((pq5) yj3Var.b).c(new rc6(a));
                                }
                            }
                            uu6Var = o;
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        uu6Var = ((fb3) this.c).k.q((n64) eb3Var.d);
                    }
                } catch (vu6 e) {
                    boolean a2 = a(message, e);
                    uu6Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    xjd.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    uu6Var = e2;
                }
                obf obfVar = ((fb3) this.c).i;
                long j = eb3Var.a;
                obfVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((fb3) this.c).n.obtainMessage(message.what, Pair.create(eb3Var.d, uu6Var)).sendToTarget();
                    }
                }
                return;
            default:
                ex6 ex6Var = (ex6) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            wz6.C(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            ex6Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            ex6Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            hr6 hr6Var = (hr6) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            wz6.C((Bundle) message.obj);
                            return;
                        case 8:
                            ex6Var.d();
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

    public db3(fb3 fb3Var, Looper looper) {
        super(looper);
        this.c = fb3Var;
    }
}
