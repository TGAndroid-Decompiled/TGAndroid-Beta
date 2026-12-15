package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class g9e implements ServiceConnection {
    public final int a;
    public final rh0 b;

    public g9e(rh0 rh0Var, int i) {
        this.b = rh0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ald aldVar;
        rh0 rh0Var = this.b;
        if (iBinder == null) {
            rh0Var.z();
            return;
        }
        synchronized (rh0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof ald)) {
                aldVar = (ald) queryLocalInterface;
            } else {
                aldVar = new ald(iBinder);
            }
            rh0Var.n = aldVar;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        yle yleVar = new yle(rh0Var2, 0, null);
        lrd lrdVar = rh0Var2.k;
        lrdVar.sendMessage(lrdVar.obtainMessage(7, i, -1, yleVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        rh0 rh0Var = this.b;
        synchronized (rh0Var.m) {
            rh0Var.n = null;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        lrd lrdVar = rh0Var2.k;
        lrdVar.sendMessage(lrdVar.obtainMessage(6, i, 1));
    }
}
