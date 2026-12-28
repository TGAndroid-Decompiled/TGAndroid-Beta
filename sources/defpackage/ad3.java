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

    public ad3(d17 d17Var, Looper looper) {
        super(looper);
        this.c = d17Var;
        this.b = false;
    }

    public final boolean a(Message message, xy6 xy6Var) {
        Throwable iOException;
        long min;
        bd3 bd3Var = (bd3) message.obj;
        if (bd3Var.b) {
            int i = bd3Var.e + 1;
            bd3Var.e = i;
            ((cd3) this.c).i.getClass();
            if (i <= 3) {
                dh6 dh6Var = new dh6(bd3Var.a, xy6Var.a, SystemClock.elapsedRealtime());
                dh6Var.d = xy6Var.b;
                dh6Var.e = xy6Var.c;
                dh6Var.f = SystemClock.elapsedRealtime() - bd3Var.c;
                dh6Var.g = xy6Var.d;
                eh6 eh6Var = new eh6(dh6Var);
                if (xy6Var.getCause() instanceof IOException) {
                    iOException = (IOException) xy6Var.getCause();
                } else {
                    iOException = new IOException(xy6Var.getCause());
                }
                k4i k4iVar = ((cd3) this.c).i;
                int i2 = bd3Var.e;
                k4iVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof c78) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof xo5) && !(iOException instanceof lh6) && (!(iOException instanceof k93) || ((k93) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((cd3) this.c).o) {
                        ae3 ae3Var = ((cd3) this.c).y;
                        if (ae3Var != null) {
                            ((bv5) ae3Var.b).c(eh6Var);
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
                bd3 bd3Var = (bd3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            cd3 cd3Var = (cd3) this.c;
                            wy6 q = cd3Var.k.q(cd3Var.l, (k94) bd3Var.d);
                            synchronized (((cd3) this.c).o) {
                                try {
                                    ae3 ae3Var = ((cd3) this.c).y;
                                    if (ae3Var != null && (eh6Var = q.b) != null) {
                                        dh6 a = eh6Var.a();
                                        a.a = bd3Var.a;
                                        a.f = SystemClock.elapsedRealtime() - bd3Var.c;
                                        ((bv5) ae3Var.b).c(new eh6(a));
                                    }
                                } finally {
                                }
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        wy6Var = ((cd3) this.c).k.r((l94) bd3Var.d);
                    }
                } catch (xy6 e) {
                    boolean a2 = a(message, e);
                    wy6Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    cdg.h("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    wy6Var = e2;
                }
                k4i k4iVar = ((cd3) this.c).i;
                long j = bd3Var.a;
                k4iVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((cd3) this.c).n.obtainMessage(message.what, Pair.create(bd3Var.d, wy6Var)).sendToTarget();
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
                            jv6 jv6Var = (jv6) message.obj;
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

    public ad3(cd3 cd3Var, Looper looper) {
        super(looper);
        this.c = cd3Var;
    }
}
