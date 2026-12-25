package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class vke implements ServiceConnection {
    public final int a;
    public final dj0 b;

    public vke(dj0 dj0Var, int i) {
        this.b = dj0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        uwd uwdVar;
        dj0 dj0Var = this.b;
        if (iBinder == null) {
            dj0Var.z();
            return;
        }
        synchronized (dj0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof uwd)) {
                uwdVar = (uwd) queryLocalInterface;
            } else {
                uwdVar = new uwd(iBinder);
            }
            dj0Var.n = uwdVar;
        }
        dj0 dj0Var2 = this.b;
        int i = this.a;
        lxe lxeVar = new lxe(dj0Var2, 0, null);
        z2e z2eVar = dj0Var2.k;
        z2eVar.sendMessage(z2eVar.obtainMessage(7, i, -1, lxeVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        dj0 dj0Var = this.b;
        synchronized (dj0Var.m) {
            dj0Var.n = null;
        }
        dj0 dj0Var2 = this.b;
        int i = this.a;
        z2e z2eVar = dj0Var2.k;
        z2eVar.sendMessage(z2eVar.obtainMessage(6, i, 1));
    }
}
