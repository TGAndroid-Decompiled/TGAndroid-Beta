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
public final class qc3 extends Handler {
    public final byte a = 0;
    public boolean b;
    public final Object c;

    public qc3(uy6 uy6Var, Looper looper) {
        super(looper);
        this.c = uy6Var;
        this.b = false;
    }

    public final boolean a(Message message, lw6 lw6Var) {
        Throwable iOException;
        long min;
        rc3 rc3Var = (rc3) message.obj;
        if (rc3Var.b) {
            int i = rc3Var.e + 1;
            rc3Var.e = i;
            ((sc3) this.c).i.getClass();
            if (i <= 3) {
                he6 he6Var = new he6(rc3Var.a, lw6Var.a, SystemClock.elapsedRealtime());
                he6Var.d = lw6Var.b;
                he6Var.e = lw6Var.c;
                he6Var.f = SystemClock.elapsedRealtime() - rc3Var.c;
                he6Var.g = lw6Var.d;
                ie6 ie6Var = new ie6(he6Var);
                if (lw6Var.getCause() instanceof IOException) {
                    iOException = (IOException) lw6Var.getCause();
                } else {
                    iOException = new IOException(lw6Var.getCause());
                }
                qdf qdfVar = ((sc3) this.c).i;
                int i2 = rc3Var.e;
                qdfVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof f38) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof em5) && !(iOException instanceof pe6) && (!(iOException instanceof j93) || ((j93) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((sc3) this.c).o) {
                        fj4 fj4Var = ((sc3) this.c).y;
                        if (fj4Var != null) {
                            ((fs5) fj4Var.b).c(ie6Var);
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
        kw6 kw6Var;
        ie6 ie6Var;
        switch (this.a) {
            case 0:
                rc3 rc3Var = (rc3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            sc3 sc3Var = (sc3) this.c;
                            kw6 o = sc3Var.k.o(sc3Var.l, (c84) rc3Var.d);
                            synchronized (((sc3) this.c).o) {
                                fj4 fj4Var = ((sc3) this.c).y;
                                if (fj4Var != null && (ie6Var = o.b) != null) {
                                    he6 a = ie6Var.a();
                                    a.a = rc3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - rc3Var.c;
                                    ((fs5) fj4Var.b).c(new ie6(a));
                                }
                            }
                            kw6Var = o;
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        kw6Var = ((sc3) this.c).k.p((d84) rc3Var.d);
                    }
                } catch (lw6 e) {
                    boolean a2 = a(message, e);
                    kw6Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    amd.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    kw6Var = e2;
                }
                qdf qdfVar = ((sc3) this.c).i;
                long j = rc3Var.a;
                qdfVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((sc3) this.c).n.obtainMessage(message.what, Pair.create(rc3Var.d, kw6Var)).sendToTarget();
                    }
                }
                return;
            default:
                uy6 uy6Var = (uy6) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            n17.E(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            uy6Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            uy6Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            xs6 xs6Var = (xs6) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            n17.E((Bundle) message.obj);
                            return;
                        case 8:
                            uy6Var.d();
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

    public qc3(sc3 sc3Var, Looper looper) {
        super(looper);
        this.c = sc3Var;
    }
}
