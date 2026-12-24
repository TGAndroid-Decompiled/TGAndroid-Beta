package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import org.telegram.utils.twidget.n;
import org.telegram.utils.twidget.o;
import org.telegram.utils.twidget.x;
public final class cfd implements ServiceConnection, IBinder.DeathRecipient {
    public final x E;
    public final int a;
    public final boolean b;
    public final boolean c;
    public volatile hs5 d;
    public int e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public long s;
    public volatile int w;
    public final long x = SystemClock.uptimeMillis();
    public final j6d y = new j6d(this, (byte) 15);

    public cfd(x xVar, int i, boolean z, boolean z2) {
        this.E = xVar;
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void binderDied() {
        this.E.r(this, "died");
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        this.E.r(this, "died");
    }

    @Override
    public final void onNullBinding(ComponentName componentName) {
        this.E.r(this, "no binding");
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        hs5 hs5Var;
        String str;
        synchronized (this.E.a) {
            if (this.n) {
                return;
            }
            try {
                iBinder.linkToDeath(this, 0);
                int i = n.b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("org.telegram.utils.twidget.IWidgetEngine");
                if (queryLocalInterface != null && (queryLocalInterface instanceof hs5)) {
                    hs5Var = (hs5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = iBinder;
                    hs5Var = obj;
                }
                try {
                    try {
                        hs5Var.v(o.b());
                        this.d = hs5Var;
                        if (l21.a) {
                            StringBuilder sb = new StringBuilder("process ");
                            sb.append(this.a);
                            sb.append(" up in ");
                            sb.append(SystemClock.uptimeMillis() - this.x);
                            sb.append(" ms");
                            if (this.b) {
                                str = " (app zygote)";
                            } else {
                                str = "";
                            }
                            sb.append(str);
                            Log.d("WidgetEngine", sb.toString());
                        }
                        if (this.r) {
                            try {
                                hs5Var.L();
                            } catch (RemoteException unused) {
                            }
                        }
                        this.E.a.notifyAll();
                    } catch (RuntimeException e) {
                        String message = e.getMessage();
                        if (message != null && message.startsWith("Widget engine: libtwidget did not load")) {
                            this.E.t("Widget engine: libtwidget did not load", message);
                        }
                        this.E.p(this);
                    }
                } catch (RemoteException unused2) {
                }
            } catch (RemoteException unused3) {
            }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        this.E.r(this, "died");
    }
}
