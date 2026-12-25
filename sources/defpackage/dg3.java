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
public final class dg3 extends Handler {
    public final byte a = 0;
    public boolean b;
    public final Object c;

    public dg3(t77 t77Var, Looper looper) {
        super(looper);
        this.c = t77Var;
        this.b = false;
    }

    public final boolean a(Message message, n57 n57Var) {
        Throwable iOException;
        long min;
        eg3 eg3Var = (eg3) message.obj;
        if (eg3Var.b) {
            int i = eg3Var.e + 1;
            eg3Var.e = i;
            ((fg3) this.c).i.getClass();
            if (i <= 3) {
                nn6 nn6Var = new nn6(eg3Var.a, n57Var.a, SystemClock.elapsedRealtime());
                nn6Var.d = n57Var.b;
                nn6Var.e = n57Var.c;
                nn6Var.f = SystemClock.elapsedRealtime() - eg3Var.c;
                nn6Var.g = n57Var.d;
                on6 on6Var = new on6(nn6Var);
                if (n57Var.getCause() instanceof IOException) {
                    iOException = (IOException) n57Var.getCause();
                } else {
                    iOException = new IOException(n57Var.getCause());
                }
                jxe jxeVar = ((fg3) this.c).i;
                int i2 = eg3Var.e;
                jxeVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof be8) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof ru5) && !(iOException instanceof vn6) && (!(iOException instanceof nc3) || ((nc3) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((fg3) this.c).o) {
                        sp4 sp4Var = ((fg3) this.c).y;
                        if (sp4Var != null) {
                            ((v06) sp4Var.b).c(on6Var);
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
        m57 m57Var;
        on6 on6Var;
        switch (this.a) {
            case 0:
                eg3 eg3Var = (eg3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            fg3 fg3Var = (fg3) this.c;
                            m57 m = fg3Var.k.m(fg3Var.l, (ed4) eg3Var.d);
                            synchronized (((fg3) this.c).o) {
                                try {
                                    sp4 sp4Var = ((fg3) this.c).y;
                                    if (sp4Var != null && (on6Var = m.b) != null) {
                                        nn6 a = on6Var.a();
                                        a.a = eg3Var.a;
                                        a.f = SystemClock.elapsedRealtime() - eg3Var.c;
                                        ((v06) sp4Var.b).c(new on6(a));
                                    }
                                } finally {
                                }
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        m57Var = ((fg3) this.c).k.o((fd4) eg3Var.d);
                    }
                } catch (n57 e) {
                    boolean a2 = a(message, e);
                    m57Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    b2e.h("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    m57Var = e2;
                }
                jxe jxeVar = ((fg3) this.c).i;
                long j = eg3Var.a;
                jxeVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((fg3) this.c).n.obtainMessage(message.what, Pair.create(eg3Var.d, m57Var)).sendToTarget();
                    }
                }
                return;
            default:
                t77 t77Var = (t77) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            ma7.C(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            t77Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            t77Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            z17 z17Var = (z17) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            ma7.C((Bundle) message.obj);
                            return;
                        case 8:
                            t77Var.d();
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

    public dg3(fg3 fg3Var, Looper looper) {
        super(looper);
        this.c = fg3Var;
    }
}
