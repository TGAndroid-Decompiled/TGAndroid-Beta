package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class rvg implements ServiceConnection {
    public final int a;
    public final hi0 b;

    public rvg(hi0 hi0Var, int i) {
        this.b = hi0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        q7g q7gVar;
        hi0 hi0Var = this.b;
        if (iBinder == null) {
            hi0Var.z();
            return;
        }
        synchronized (hi0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof q7g)) {
                q7gVar = (q7g) queryLocalInterface;
            } else {
                q7gVar = new q7g(iBinder);
            }
            hi0Var.n = q7gVar;
        }
        hi0 hi0Var2 = this.b;
        int i = this.a;
        i8h i8hVar = new i8h(hi0Var2, 0, null);
        xdg xdgVar = hi0Var2.k;
        xdgVar.sendMessage(xdgVar.obtainMessage(7, i, -1, i8hVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        hi0 hi0Var = this.b;
        synchronized (hi0Var.m) {
            hi0Var.n = null;
        }
        hi0 hi0Var2 = this.b;
        int i = this.a;
        xdg xdgVar = hi0Var2.k;
        xdgVar.sendMessage(xdgVar.obtainMessage(6, i, 1));
    }
}
