package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class t3e implements ServiceConnection {
    public final int a;
    public final sg0 b;

    public t3e(sg0 sg0Var, int i) {
        this.b = sg0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        nfd nfdVar;
        sg0 sg0Var = this.b;
        if (iBinder == null) {
            sg0Var.z();
            return;
        }
        synchronized (sg0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof nfd)) {
                nfdVar = (nfd) queryLocalInterface;
            } else {
                nfdVar = new nfd(iBinder);
            }
            sg0Var.n = nfdVar;
        }
        sg0 sg0Var2 = this.b;
        int i = this.a;
        lge lgeVar = new lge(sg0Var2, 0, null);
        xld xldVar = sg0Var2.k;
        xldVar.sendMessage(xldVar.obtainMessage(7, i, -1, lgeVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        sg0 sg0Var = this.b;
        synchronized (sg0Var.m) {
            sg0Var.n = null;
        }
        sg0 sg0Var2 = this.b;
        int i = this.a;
        xld xldVar = sg0Var2.k;
        xldVar.sendMessage(xldVar.obtainMessage(6, i, 1));
    }
}
