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
public final class dmd implements ServiceConnection, IBinder.DeathRecipient {
    public final x H;
    public final int a;
    public final boolean b;
    public final boolean c;
    public volatile ow5 d;
    public int e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public long s;
    public volatile int w;
    public final long x = SystemClock.uptimeMillis();
    public final m6d y = new m6d(this, (byte) 27);

    public dmd(x xVar, int i, boolean z, boolean z2) {
        this.H = xVar;
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void binderDied() {
        this.H.r(this, "died");
    }

    @Override
    public final void onBindingDied(ComponentName componentName) {
        this.H.r(this, "died");
    }

    @Override
    public final void onNullBinding(ComponentName componentName) {
        this.H.r(this, "no binding");
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ow5 ow5Var;
        String str;
        synchronized (this.H.a) {
            if (this.n) {
                return;
            }
            try {
                iBinder.linkToDeath(this, 0);
                int i = n.b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("org.telegram.utils.twidget.IWidgetEngine");
                if (queryLocalInterface != null && (queryLocalInterface instanceof ow5)) {
                    ow5Var = (ow5) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = iBinder;
                    ow5Var = obj;
                }
                try {
                    try {
                        ow5Var.v(o.b());
                        this.d = ow5Var;
                        if (g31.a) {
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
                                ow5Var.L();
                            } catch (RemoteException unused) {
                            }
                        }
                        this.H.a.notifyAll();
                    } catch (RuntimeException e) {
                        String message = e.getMessage();
                        if (message != null && message.startsWith("Widget engine: libtwidget did not load")) {
                            this.H.t("Widget engine: libtwidget did not load", message);
                        }
                        this.H.p(this);
                    }
                } catch (RemoteException unused2) {
                }
            } catch (RemoteException unused3) {
            }
        }
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        this.H.r(this, "died");
    }
}
