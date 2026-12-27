package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class k5g implements ServiceConnection {
    public final int a;
    public final aj0 b;

    public k5g(aj0 aj0Var, int i) {
        this.b = aj0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        khf khfVar;
        aj0 aj0Var = this.b;
        if (iBinder == null) {
            aj0Var.z();
            return;
        }
        synchronized (aj0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof khf)) {
                khfVar = (khf) queryLocalInterface;
            } else {
                khfVar = new khf(iBinder);
            }
            aj0Var.n = khfVar;
        }
        aj0 aj0Var2 = this.b;
        int i = this.a;
        aig aigVar = new aig(aj0Var2, 0, null);
        pnf pnfVar = aj0Var2.k;
        pnfVar.sendMessage(pnfVar.obtainMessage(7, i, -1, aigVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        aj0 aj0Var = this.b;
        synchronized (aj0Var.m) {
            aj0Var.n = null;
        }
        aj0 aj0Var2 = this.b;
        int i = this.a;
        pnf pnfVar = aj0Var2.k;
        pnfVar.sendMessage(pnfVar.obtainMessage(6, i, 1));
    }
}
