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
public final class cf3 extends Handler {
    public final byte a = 0;
    public boolean b;
    public final Object c;

    public cf3(x67 x67Var, Looper looper) {
        super(looper);
        this.c = x67Var;
        this.b = false;
    }

    public final boolean a(Message message, q47 q47Var) {
        Throwable iOException;
        long min;
        df3 df3Var = (df3) message.obj;
        if (df3Var.b) {
            int i = df3Var.e + 1;
            df3Var.e = i;
            ((ef3) this.c).i.getClass();
            if (i <= 3) {
                hm6 hm6Var = new hm6(df3Var.a, q47Var.a, SystemClock.elapsedRealtime());
                hm6Var.d = q47Var.b;
                hm6Var.e = q47Var.c;
                hm6Var.f = SystemClock.elapsedRealtime() - df3Var.c;
                hm6Var.g = q47Var.d;
                im6 im6Var = new im6(hm6Var);
                if (q47Var.getCause() instanceof IOException) {
                    iOException = (IOException) q47Var.getCause();
                } else {
                    iOException = new IOException(q47Var.getCause());
                }
                ewe eweVar = ((ef3) this.c).i;
                int i2 = df3Var.e;
                eweVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof md8) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof ot5) && !(iOException instanceof pm6) && (!(iOException instanceof lb3) || ((lb3) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((ef3) this.c).o) {
                        br4 br4Var = ((ef3) this.c).y;
                        if (br4Var != null) {
                            ((sz5) br4Var.b).c(im6Var);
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
        p47 p47Var;
        im6 im6Var;
        switch (this.a) {
            case 0:
                df3 df3Var = (df3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            ef3 ef3Var = (ef3) this.c;
                            p47 m = ef3Var.k.m(ef3Var.l, (ac4) df3Var.d);
                            synchronized (((ef3) this.c).o) {
                                try {
                                    br4 br4Var = ((ef3) this.c).y;
                                    if (br4Var != null && (im6Var = m.b) != null) {
                                        hm6 a = im6Var.a();
                                        a.a = df3Var.a;
                                        a.f = SystemClock.elapsedRealtime() - df3Var.c;
                                        ((sz5) br4Var.b).c(new im6(a));
                                    }
                                } finally {
                                }
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        p47Var = ((ef3) this.c).k.n((bc4) df3Var.d);
                    }
                } catch (q47 e) {
                    boolean a2 = a(message, e);
                    p47Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    v0e.h("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    p47Var = e2;
                }
                ewe eweVar = ((ef3) this.c).i;
                long j = df3Var.a;
                eweVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((ef3) this.c).n.obtainMessage(message.what, Pair.create(df3Var.d, p47Var)).sendToTarget();
                    }
                }
                return;
            default:
                x67 x67Var = (x67) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            p97.B(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            x67Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            x67Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            c17 c17Var = (c17) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            p97.B((Bundle) message.obj);
                            return;
                        case 8:
                            x67Var.d();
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

    public cf3(ef3 ef3Var, Looper looper) {
        super(looper);
        this.c = ef3Var;
    }
}
