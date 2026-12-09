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
public final class ad3 extends Handler {
    public final byte a = 0;
    public boolean b;
    public final Object c;

    public ad3(r07 r07Var, Looper looper) {
        super(looper);
        this.c = r07Var;
        this.b = false;
    }

    public final boolean a(Message message, iy6 iy6Var) {
        Throwable iOException;
        long min;
        bd3 bd3Var = (bd3) message.obj;
        if (bd3Var.b) {
            int i = bd3Var.e + 1;
            bd3Var.e = i;
            ((cd3) this.c).i.getClass();
            if (i <= 3) {
                dg6 dg6Var = new dg6(bd3Var.a, iy6Var.a, SystemClock.elapsedRealtime());
                dg6Var.d = iy6Var.b;
                dg6Var.e = iy6Var.c;
                dg6Var.f = SystemClock.elapsedRealtime() - bd3Var.c;
                dg6Var.g = iy6Var.d;
                eg6 eg6Var = new eg6(dg6Var);
                if (iy6Var.getCause() instanceof IOException) {
                    iOException = (IOException) iy6Var.getCause();
                } else {
                    iOException = new IOException(iy6Var.getCause());
                }
                egf egfVar = ((cd3) this.c).i;
                int i2 = bd3Var.e;
                egfVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof c68) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof xn5) && !(iOException instanceof lg6) && (!(iOException instanceof t93) || ((t93) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((cd3) this.c).o) {
                        so4 so4Var = ((cd3) this.c).y;
                        if (so4Var != null) {
                            ((zt5) so4Var.b).c(eg6Var);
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
        hy6 hy6Var;
        eg6 eg6Var;
        switch (this.a) {
            case 0:
                bd3 bd3Var = (bd3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            cd3 cd3Var = (cd3) this.c;
                            hy6 o = cd3Var.k.o(cd3Var.l, (k84) bd3Var.d);
                            synchronized (((cd3) this.c).o) {
                                so4 so4Var = ((cd3) this.c).y;
                                if (so4Var != null && (eg6Var = o.b) != null) {
                                    dg6 a = eg6Var.a();
                                    a.a = bd3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - bd3Var.c;
                                    ((zt5) so4Var.b).c(new eg6(a));
                                }
                            }
                            hy6Var = o;
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        hy6Var = ((cd3) this.c).k.p((l84) bd3Var.d);
                    }
                } catch (iy6 e) {
                    boolean a2 = a(message, e);
                    hy6Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    ood.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    hy6Var = e2;
                }
                egf egfVar = ((cd3) this.c).i;
                long j = bd3Var.a;
                egfVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((cd3) this.c).n.obtainMessage(message.what, Pair.create(bd3Var.d, hy6Var)).sendToTarget();
                    }
                }
                return;
            default:
                r07 r07Var = (r07) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            j37.E(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            r07Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            r07Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            uu6 uu6Var = (uu6) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            j37.E((Bundle) message.obj);
                            return;
                        case 8:
                            r07Var.d();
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

    public ad3(cd3 cd3Var, Looper looper) {
        super(looper);
        this.c = cd3Var;
    }
}
