package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class u8e implements ServiceConnection {
    public final int a;
    public final rh0 b;

    public u8e(rh0 rh0Var, int i) {
        this.b = rh0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        pkd pkdVar;
        rh0 rh0Var = this.b;
        if (iBinder == null) {
            rh0Var.z();
            return;
        }
        synchronized (rh0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof pkd)) {
                pkdVar = (pkd) queryLocalInterface;
            } else {
                pkdVar = new pkd(iBinder);
            }
            rh0Var.n = pkdVar;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        mle mleVar = new mle(rh0Var2, 0, null);
        zqd zqdVar = rh0Var2.k;
        zqdVar.sendMessage(zqdVar.obtainMessage(7, i, -1, mleVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        rh0 rh0Var = this.b;
        synchronized (rh0Var.m) {
            rh0Var.n = null;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        zqd zqdVar = rh0Var2.k;
        zqdVar.sendMessage(zqdVar.obtainMessage(6, i, 1));
    }
}
