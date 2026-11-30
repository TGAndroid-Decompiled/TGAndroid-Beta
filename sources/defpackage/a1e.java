package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class a1e implements ServiceConnection {
    public final int a;
    public final hg0 b;

    public a1e(hg0 hg0Var, int i) {
        this.b = hg0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        vcd vcdVar;
        hg0 hg0Var = this.b;
        if (iBinder == null) {
            hg0Var.z();
            return;
        }
        synchronized (hg0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof vcd)) {
                vcdVar = (vcd) queryLocalInterface;
            } else {
                vcdVar = new vcd(iBinder);
            }
            hg0Var.n = vcdVar;
        }
        hg0 hg0Var2 = this.b;
        int i = this.a;
        sde sdeVar = new sde(hg0Var2, 0, null);
        fjd fjdVar = hg0Var2.k;
        fjdVar.sendMessage(fjdVar.obtainMessage(7, i, -1, sdeVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        hg0 hg0Var = this.b;
        synchronized (hg0Var.m) {
            hg0Var.n = null;
        }
        hg0 hg0Var2 = this.b;
        int i = this.a;
        fjd fjdVar = hg0Var2.k;
        fjdVar.sendMessage(fjdVar.obtainMessage(6, i, 1));
    }
}
