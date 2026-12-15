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

    public md3(f17 f17Var, Looper looper) {
        super(looper);
        this.c = f17Var;
        this.b = false;
    }

    public final boolean a(Message message, xy6 xy6Var) {
        Throwable iOException;
        long min;
        nd3 nd3Var = (nd3) message.obj;
        if (nd3Var.b) {
            int i = nd3Var.e + 1;
            nd3Var.e = i;
            ((od3) this.c).i.getClass();
            if (i <= 3) {
                dh6 dh6Var = new dh6(nd3Var.a, xy6Var.a, SystemClock.elapsedRealtime());
                dh6Var.d = xy6Var.b;
                dh6Var.e = xy6Var.c;
                dh6Var.f = SystemClock.elapsedRealtime() - nd3Var.c;
                dh6Var.g = xy6Var.d;
                eh6 eh6Var = new eh6(dh6Var);
                if (xy6Var.getCause() instanceof IOException) {
                    iOException = (IOException) xy6Var.getCause();
                } else {
                    iOException = new IOException(xy6Var.getCause());
                }
                cif cifVar = ((od3) this.c).i;
                int i2 = nd3Var.e;
                cifVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof y68) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof wo5) && !(iOException instanceof lh6) && (!(iOException instanceof fa3) || ((fa3) iOException).a != 2008)) {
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
                            ((yu5) yl4Var.b).c(eh6Var);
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
        wy6 wy6Var;
        eh6 eh6Var;
        switch (this.a) {
            case 0:
                nd3 nd3Var = (nd3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            od3 od3Var = (od3) this.c;
                            wy6 q = od3Var.k.q(od3Var.l, (a94) nd3Var.d);
                            synchronized (((od3) this.c).o) {
                                try {
                                    yl4 yl4Var = ((od3) this.c).y;
                                    if (yl4Var != null && (eh6Var = q.b) != null) {
                                        dh6 a = eh6Var.a();
                                        a.a = nd3Var.a;
                                        a.f = SystemClock.elapsedRealtime() - nd3Var.c;
                                        ((yu5) yl4Var.b).c(new eh6(a));
                                    }
                                } finally {
                                }
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        wy6Var = ((od3) this.c).k.r((b94) nd3Var.d);
                    }
                } catch (xy6 e) {
                    boolean a2 = a(message, e);
                    wy6Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    nqd.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    wy6Var = e2;
                }
                cif cifVar = ((od3) this.c).i;
                long j = nd3Var.a;
                cifVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((od3) this.c).n.obtainMessage(message.what, Pair.create(nd3Var.d, wy6Var)).sendToTarget();
                    }
                }
                return;
            default:
                f17 f17Var = (f17) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            y37.D(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            f17Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            f17Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            jv6 jv6Var = (jv6) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            y37.D((Bundle) message.obj);
                            return;
                        case 8:
                            f17Var.d();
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
