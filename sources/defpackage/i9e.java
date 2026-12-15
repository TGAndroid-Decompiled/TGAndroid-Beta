package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class i9e implements ServiceConnection {
    public final int a;
    public final rh0 b;

    public i9e(rh0 rh0Var, int i) {
        this.b = rh0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        cld cldVar;
        rh0 rh0Var = this.b;
        if (iBinder == null) {
            rh0Var.z();
            return;
        }
        synchronized (rh0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof cld)) {
                cldVar = (cld) queryLocalInterface;
            } else {
                cldVar = new cld(iBinder);
            }
            rh0Var.n = cldVar;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        ame ameVar = new ame(rh0Var2, 0, null);
        nrd nrdVar = rh0Var2.k;
        nrdVar.sendMessage(nrdVar.obtainMessage(7, i, -1, ameVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        rh0 rh0Var = this.b;
        synchronized (rh0Var.m) {
            rh0Var.n = null;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        nrd nrdVar = rh0Var2.k;
        nrdVar.sendMessage(nrdVar.obtainMessage(6, i, 1));
    }
}
