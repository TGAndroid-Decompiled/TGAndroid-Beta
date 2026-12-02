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

    public qc3(vy6 vy6Var, Looper looper) {
        super(looper);
        this.c = vy6Var;
        this.b = false;
    }

    public final boolean a(Message message, mw6 mw6Var) {
        Throwable iOException;
        long min;
        rc3 rc3Var = (rc3) message.obj;
        if (rc3Var.b) {
            int i = rc3Var.e + 1;
            rc3Var.e = i;
            ((sc3) this.c).i.getClass();
            if (i <= 3) {
                ie6 ie6Var = new ie6(rc3Var.a, mw6Var.a, SystemClock.elapsedRealtime());
                ie6Var.d = mw6Var.b;
                ie6Var.e = mw6Var.c;
                ie6Var.f = SystemClock.elapsedRealtime() - rc3Var.c;
                ie6Var.g = mw6Var.d;
                je6 je6Var = new je6(ie6Var);
                if (mw6Var.getCause() instanceof IOException) {
                    iOException = (IOException) mw6Var.getCause();
                } else {
                    iOException = new IOException(mw6Var.getCause());
                }
                rdf rdfVar = ((sc3) this.c).i;
                int i2 = rc3Var.e;
                rdfVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof g38) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof fm5) && !(iOException instanceof qe6) && (!(iOException instanceof j93) || ((j93) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((sc3) this.c).o) {
                        gj4 gj4Var = ((sc3) this.c).y;
                        if (gj4Var != null) {
                            ((gs5) gj4Var.b).c(je6Var);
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
        lw6 lw6Var;
        je6 je6Var;
        switch (this.a) {
            case 0:
                rc3 rc3Var = (rc3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            sc3 sc3Var = (sc3) this.c;
                            lw6 o = sc3Var.k.o(sc3Var.l, (c84) rc3Var.d);
                            synchronized (((sc3) this.c).o) {
                                gj4 gj4Var = ((sc3) this.c).y;
                                if (gj4Var != null && (je6Var = o.b) != null) {
                                    ie6 a = je6Var.a();
                                    a.a = rc3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - rc3Var.c;
                                    ((gs5) gj4Var.b).c(new je6(a));
                                }
                            }
                            lw6Var = o;
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        lw6Var = ((sc3) this.c).k.p((d84) rc3Var.d);
                    }
                } catch (mw6 e) {
                    boolean a2 = a(message, e);
                    lw6Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    bmd.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    lw6Var = e2;
                }
                rdf rdfVar = ((sc3) this.c).i;
                long j = rc3Var.a;
                rdfVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((sc3) this.c).n.obtainMessage(message.what, Pair.create(rc3Var.d, lw6Var)).sendToTarget();
                    }
                }
                return;
            default:
                vy6 vy6Var = (vy6) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            o17.E(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            vy6Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            vy6Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            ys6 ys6Var = (ys6) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            o17.E((Bundle) message.obj);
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

    public qc3(sc3 sc3Var, Looper looper) {
        super(looper);
        this.c = sc3Var;
    }
}
