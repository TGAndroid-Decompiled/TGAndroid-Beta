package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class e9e implements ServiceConnection {
    public final int a;
    public final rh0 b;

    public e9e(rh0 rh0Var, int i) {
        this.b = rh0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ykd ykdVar;
        rh0 rh0Var = this.b;
        if (iBinder == null) {
            rh0Var.z();
            return;
        }
        synchronized (rh0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof ykd)) {
                ykdVar = (ykd) queryLocalInterface;
            } else {
                ykdVar = new ykd(iBinder);
            }
            rh0Var.n = ykdVar;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        wle wleVar = new wle(rh0Var2, 0, null);
        jrd jrdVar = rh0Var2.k;
        jrdVar.sendMessage(jrdVar.obtainMessage(7, i, -1, wleVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        rh0 rh0Var = this.b;
        synchronized (rh0Var.m) {
            rh0Var.n = null;
        }
        rh0 rh0Var2 = this.b;
        int i = this.a;
        jrd jrdVar = rh0Var2.k;
        jrdVar.sendMessage(jrdVar.obtainMessage(6, i, 1));
    }
}
