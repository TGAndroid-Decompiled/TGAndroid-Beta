package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class oje implements ServiceConnection {
    public final int a;
    public final di0 b;

    public oje(di0 di0Var, int i) {
        this.b = di0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        pvd pvdVar;
        di0 di0Var = this.b;
        if (iBinder == null) {
            di0Var.z();
            return;
        }
        synchronized (di0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof pvd)) {
                pvdVar = (pvd) queryLocalInterface;
            } else {
                pvdVar = new pvd(iBinder);
            }
            di0Var.n = pvdVar;
        }
        di0 di0Var2 = this.b;
        int i = this.a;
        gwe gweVar = new gwe(di0Var2, 0, null);
        u1e u1eVar = di0Var2.k;
        u1eVar.sendMessage(u1eVar.obtainMessage(7, i, -1, gweVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        di0 di0Var = this.b;
        synchronized (di0Var.m) {
            di0Var.n = null;
        }
        di0 di0Var2 = this.b;
        int i = this.a;
        u1e u1eVar = di0Var2.k;
        u1eVar.sendMessage(u1eVar.obtainMessage(6, i, 1));
    }
}
