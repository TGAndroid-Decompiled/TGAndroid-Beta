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
public final class hd3 extends Handler {
    public final byte a = 1;
    public boolean b;
    public final Object c;

    public hd3(i27 i27Var, Looper looper) {
        super(looper);
        this.c = i27Var;
        this.b = false;
    }

    public final boolean a(Message message, zz6 zz6Var) {
        Throwable iOException;
        long min;
        id3 id3Var = (id3) message.obj;
        if (id3Var.b) {
            int i = id3Var.e + 1;
            id3Var.e = i;
            ((jd3) this.c).i.getClass();
            if (i <= 3) {
                ph6 ph6Var = new ph6(id3Var.a, zz6Var.a, SystemClock.elapsedRealtime());
                ph6Var.d = zz6Var.b;
                ph6Var.e = zz6Var.c;
                ph6Var.f = SystemClock.elapsedRealtime() - id3Var.c;
                ph6Var.g = zz6Var.d;
                qh6 qh6Var = new qh6(ph6Var);
                if (zz6Var.getCause() instanceof IOException) {
                    iOException = (IOException) zz6Var.getCause();
                } else {
                    iOException = new IOException(zz6Var.getCause());
                }
                llf llfVar = ((jd3) this.c).i;
                int i2 = id3Var.e;
                llfVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof p88) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof hp5) && !(iOException instanceof xh6) && (!(iOException instanceof aa3) || ((aa3) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((jd3) this.c).o) {
                        gm3 gm3Var = ((jd3) this.c).y;
                        if (gm3Var != null) {
                            ((iv5) gm3Var.b).c(qh6Var);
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
        yz6 yz6Var;
        qh6 qh6Var;
        switch (this.a) {
            case 0:
                id3 id3Var = (id3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            jd3 jd3Var = (jd3) this.c;
                            yz6 p = jd3Var.k.p(jd3Var.l, (x84) id3Var.d);
                            synchronized (((jd3) this.c).o) {
                                try {
                                    gm3 gm3Var = ((jd3) this.c).y;
                                    if (gm3Var != null && (qh6Var = p.b) != null) {
                                        ph6 a = qh6Var.a();
                                        a.a = id3Var.a;
                                        a.f = SystemClock.elapsedRealtime() - id3Var.c;
                                        ((iv5) gm3Var.b).c(new qh6(a));
                                    }
                                } finally {
                                }
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        yz6Var = ((jd3) this.c).k.r((y84) id3Var.d);
                    }
                } catch (zz6 e) {
                    boolean a2 = a(message, e);
                    yz6Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    rtd.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    yz6Var = e2;
                }
                llf llfVar = ((jd3) this.c).i;
                long j = id3Var.a;
                llfVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((jd3) this.c).n.obtainMessage(message.what, Pair.create(id3Var.d, yz6Var)).sendToTarget();
                    }
                }
                return;
            default:
                i27 i27Var = (i27) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            b57.D(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            i27Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            i27Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            kw6 kw6Var = (kw6) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            b57.D((Bundle) message.obj);
                            return;
                        case 8:
                            i27Var.d();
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

    public hd3(jd3 jd3Var, Looper looper) {
        super(looper);
        this.c = jd3Var;
    }
}
