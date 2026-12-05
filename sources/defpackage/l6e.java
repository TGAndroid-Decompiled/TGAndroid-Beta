package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class l6e implements ServiceConnection {
    public final int a;
    public final gh0 b;

    public l6e(gh0 gh0Var, int i) {
        this.b = gh0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        eid eidVar;
        gh0 gh0Var = this.b;
        if (iBinder == null) {
            gh0Var.z();
            return;
        }
        synchronized (gh0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof eid)) {
                eidVar = (eid) queryLocalInterface;
            } else {
                eidVar = new eid(iBinder);
            }
            gh0Var.n = eidVar;
        }
        gh0 gh0Var2 = this.b;
        int i = this.a;
        cje cjeVar = new cje(gh0Var2, 0, null);
        qod qodVar = gh0Var2.k;
        qodVar.sendMessage(qodVar.obtainMessage(7, i, -1, cjeVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        gh0 gh0Var = this.b;
        synchronized (gh0Var.m) {
            gh0Var.n = null;
        }
        gh0 gh0Var2 = this.b;
        int i = this.a;
        qod qodVar = gh0Var2.k;
        qodVar.sendMessage(qodVar.obtainMessage(6, i, 1));
    }
}
