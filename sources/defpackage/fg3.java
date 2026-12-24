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
public final class fg3 extends Handler {
    public final byte a = 0;
    public boolean b;
    public final Object c;

    public fg3(i87 i87Var, Looper looper) {
        super(looper);
        this.c = i87Var;
        this.b = false;
    }

    public final boolean a(Message message, c67 c67Var) {
        Throwable iOException;
        long min;
        gg3 gg3Var = (gg3) message.obj;
        if (gg3Var.b) {
            int i = gg3Var.e + 1;
            gg3Var.e = i;
            ((hg3) this.c).i.getClass();
            if (i <= 3) {
                qn6 qn6Var = new qn6(gg3Var.a, c67Var.a, SystemClock.elapsedRealtime());
                qn6Var.d = c67Var.b;
                qn6Var.e = c67Var.c;
                qn6Var.f = SystemClock.elapsedRealtime() - gg3Var.c;
                qn6Var.g = c67Var.d;
                rn6 rn6Var = new rn6(qn6Var);
                if (c67Var.getCause() instanceof IOException) {
                    iOException = (IOException) c67Var.getCause();
                } else {
                    iOException = new IOException(c67Var.getCause());
                }
                sye syeVar = ((hg3) this.c).i;
                int i2 = gg3Var.e;
                syeVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof bf8) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof vu5) && !(iOException instanceof yn6) && (!(iOException instanceof pc3) || ((pc3) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((hg3) this.c).o) {
                        up4 up4Var = ((hg3) this.c).y;
                        if (up4Var != null) {
                            ((z06) up4Var.b).c(rn6Var);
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
        b67 b67Var;
        rn6 rn6Var;
        switch (this.a) {
            case 0:
                gg3 gg3Var = (gg3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            hg3 hg3Var = (hg3) this.c;
                            b67 m = hg3Var.k.m(hg3Var.l, (gd4) gg3Var.d);
                            synchronized (((hg3) this.c).o) {
                                up4 up4Var = ((hg3) this.c).y;
                                if (up4Var != null && (rn6Var = m.b) != null) {
                                    qn6 a = rn6Var.a();
                                    a.a = gg3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - gg3Var.c;
                                    ((z06) up4Var.b).c(new rn6(a));
                                }
                            }
                            b67Var = m;
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        b67Var = ((hg3) this.c).k.o((hd4) gg3Var.d);
                    }
                } catch (c67 e) {
                    boolean a2 = a(message, e);
                    b67Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    j3e.h("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    b67Var = e2;
                }
                sye syeVar = ((hg3) this.c).i;
                long j = gg3Var.a;
                syeVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((hg3) this.c).n.obtainMessage(message.what, Pair.create(gg3Var.d, b67Var)).sendToTarget();
                    }
                }
                return;
            default:
                i87 i87Var = (i87) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            bb7.C(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            i87Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            i87Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            n27 n27Var = (n27) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            bb7.C((Bundle) message.obj);
                            return;
                        case 8:
                            i87Var.d();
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

    public fg3(hg3 hg3Var, Looper looper) {
        super(looper);
        this.c = hg3Var;
    }
}
