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
public final class rc3 extends Handler {
    public final byte a = 0;
    public boolean b;
    public final Object c;

    public rc3(vy6 vy6Var, Looper looper) {
        super(looper);
        this.c = vy6Var;
        this.b = false;
    }

    public final boolean a(Message message, nw6 nw6Var) {
        Throwable iOException;
        long min;
        sc3 sc3Var = (sc3) message.obj;
        if (sc3Var.b) {
            int i = sc3Var.e + 1;
            sc3Var.e = i;
            ((tc3) this.c).i.getClass();
            if (i <= 3) {
                je6 je6Var = new je6(sc3Var.a, nw6Var.a, SystemClock.elapsedRealtime());
                je6Var.d = nw6Var.b;
                je6Var.e = nw6Var.c;
                je6Var.f = SystemClock.elapsedRealtime() - sc3Var.c;
                je6Var.g = nw6Var.d;
                ke6 ke6Var = new ke6(je6Var);
                if (nw6Var.getCause() instanceof IOException) {
                    iOException = (IOException) nw6Var.getCause();
                } else {
                    iOException = new IOException(nw6Var.getCause());
                }
                qdf qdfVar = ((tc3) this.c).i;
                int i2 = sc3Var.e;
                qdfVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof g38) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof gm5) && !(iOException instanceof re6) && (!(iOException instanceof k93) || ((k93) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((tc3) this.c).o) {
                        gj4 gj4Var = ((tc3) this.c).y;
                        if (gj4Var != null) {
                            ((hs5) gj4Var.b).c(ke6Var);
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
        mw6 mw6Var;
        ke6 ke6Var;
        switch (this.a) {
            case 0:
                sc3 sc3Var = (sc3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            tc3 tc3Var = (tc3) this.c;
                            mw6 o = tc3Var.k.o(tc3Var.l, (d84) sc3Var.d);
                            synchronized (((tc3) this.c).o) {
                                try {
                                    gj4 gj4Var = ((tc3) this.c).y;
                                    if (gj4Var != null && (ke6Var = o.b) != null) {
                                        je6 a = ke6Var.a();
                                        a.a = sc3Var.a;
                                        a.f = SystemClock.elapsedRealtime() - sc3Var.c;
                                        ((hs5) gj4Var.b).c(new ke6(a));
                                    }
                                } finally {
                                }
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        mw6Var = ((tc3) this.c).k.p((e84) sc3Var.d);
                    }
                } catch (nw6 e) {
                    boolean a2 = a(message, e);
                    mw6Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    amd.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    mw6Var = e2;
                }
                qdf qdfVar = ((tc3) this.c).i;
                long j = sc3Var.a;
                qdfVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((tc3) this.c).n.obtainMessage(message.what, Pair.create(sc3Var.d, mw6Var)).sendToTarget();
                    }
                }
                return;
            default:
                vy6 vy6Var = (vy6) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            p17.E(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            vy6Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            vy6Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            zs6 zs6Var = (zs6) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            p17.E((Bundle) message.obj);
                            return;
                        case 8:
                            vy6Var.d();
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

    public rc3(tc3 tc3Var, Looper looper) {
        super(looper);
        this.c = tc3Var;
    }
}
