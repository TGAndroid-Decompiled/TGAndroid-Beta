package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class qce implements ServiceConnection {
    public final int a;
    public final rh0 b;

    public qce(rh0 rh0Var, int i) {
        this.b = rh0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        kod kodVar;
        rh0 rh0Var = this.b;
        if (iBinder == null) {
            rh0Var.z();
            return;
        }
        synchronized (rh0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof kod)) {
                kodVar = (kod) queryLocalInterface;
            } else {
                kodVar = new kod(iBinder);
            }
            rh0Var.n = kodVar;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        ipe ipeVar = new ipe(rh0Var2, 0, null);
        vud vudVar = rh0Var2.k;
        vudVar.sendMessage(vudVar.obtainMessage(7, i, -1, ipeVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        rh0 rh0Var = this.b;
        synchronized (rh0Var.m) {
            rh0Var.n = null;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        vud vudVar = rh0Var2.k;
        vudVar.sendMessage(vudVar.obtainMessage(6, i, 1));
    }
}
