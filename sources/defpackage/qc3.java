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
    public final byte a = 1;
    public boolean b;
    public final Object c;

    public qc3(gz6 gz6Var, Looper looper) {
        super(looper);
        this.c = gz6Var;
        this.b = false;
    }

    public final boolean a(Message message, xw6 xw6Var) {
        Throwable iOException;
        long min;
        rc3 rc3Var = (rc3) message.obj;
        if (rc3Var.b) {
            int i = rc3Var.e + 1;
            rc3Var.e = i;
            ((sc3) this.c).i.getClass();
            if (i <= 3) {
                te6 te6Var = new te6(rc3Var.a, xw6Var.a, SystemClock.elapsedRealtime());
                te6Var.d = xw6Var.b;
                te6Var.e = xw6Var.c;
                te6Var.f = SystemClock.elapsedRealtime() - rc3Var.c;
                te6Var.g = xw6Var.d;
                ue6 ue6Var = new ue6(te6Var);
                if (xw6Var.getCause() instanceof IOException) {
                    iOException = (IOException) xw6Var.getCause();
                } else {
                    iOException = new IOException(xw6Var.getCause());
                }
                fff fffVar = ((sc3) this.c).i;
                int i2 = rc3Var.e;
                fffVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof o48) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof nm5) && !(iOException instanceof bf6) && (!(iOException instanceof j93) || ((j93) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((sc3) this.c).o) {
                        qj4 qj4Var = ((sc3) this.c).y;
                        if (qj4Var != null) {
                            ((os5) qj4Var.b).c(ue6Var);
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
        ww6 ww6Var;
        ue6 ue6Var;
        switch (this.a) {
            case 0:
                rc3 rc3Var = (rc3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            sc3 sc3Var = (sc3) this.c;
                            ww6 o = sc3Var.k.o(sc3Var.l, (c84) rc3Var.d);
                            synchronized (((sc3) this.c).o) {
                                try {
                                    qj4 qj4Var = ((sc3) this.c).y;
                                    if (qj4Var != null && (ue6Var = o.b) != null) {
                                        te6 a = ue6Var.a();
                                        a.a = rc3Var.a;
                                        a.f = SystemClock.elapsedRealtime() - rc3Var.c;
                                        ((os5) qj4Var.b).c(new ue6(a));
                                    }
                                } finally {
                                }
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        ww6Var = ((sc3) this.c).k.q((d84) rc3Var.d);
                    }
                } catch (xw6 e) {
                    boolean a2 = a(message, e);
                    ww6Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    qnd.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    ww6Var = e2;
                }
                fff fffVar = ((sc3) this.c).i;
                long j = rc3Var.a;
                fffVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((sc3) this.c).n.obtainMessage(message.what, Pair.create(rc3Var.d, ww6Var)).sendToTarget();
                    }
                }
                return;
            default:
                gz6 gz6Var = (gz6) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            z17.E(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            gz6Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            gz6Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            jt6 jt6Var = (jt6) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            z17.E((Bundle) message.obj);
                            return;
                        case 8:
                            gz6Var.d();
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
