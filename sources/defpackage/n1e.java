package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class n1e implements ServiceConnection {
    public final int a;
    public final ih0 b;

    public n1e(ih0 ih0Var, int i) {
        this.b = ih0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        hdd hddVar;
        ih0 ih0Var = this.b;
        if (iBinder == null) {
            ih0Var.z();
            return;
        }
        synchronized (ih0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof hdd)) {
                hddVar = (hdd) queryLocalInterface;
            } else {
                hddVar = new hdd(iBinder);
            }
            ih0Var.n = hddVar;
        }
        ih0 ih0Var2 = this.b;
        int i = this.a;
        fee feeVar = new fee(ih0Var2, 0, null);
        rjd rjdVar = ih0Var2.k;
        rjdVar.sendMessage(rjdVar.obtainMessage(7, i, -1, feeVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        ih0 ih0Var = this.b;
        synchronized (ih0Var.m) {
            ih0Var.n = null;
        }
        ih0 ih0Var2 = this.b;
        int i = this.a;
        rjd rjdVar = ih0Var2.k;
        rjdVar.sendMessage(rjdVar.obtainMessage(6, i, 1));
    }
}
