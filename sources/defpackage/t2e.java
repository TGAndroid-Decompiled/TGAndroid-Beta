package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class t2e implements ServiceConnection {
    public final int a;
    public final hg0 b;

    public t2e(hg0 hg0Var, int i) {
        this.b = hg0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ned nedVar;
        hg0 hg0Var = this.b;
        if (iBinder == null) {
            hg0Var.z();
            return;
        }
        synchronized (hg0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof ned)) {
                nedVar = (ned) queryLocalInterface;
            } else {
                nedVar = new ned(iBinder);
            }
            hg0Var.n = nedVar;
        }
        hg0 hg0Var2 = this.b;
        int i = this.a;
        lfe lfeVar = new lfe(hg0Var2, 0, null);
        xkd xkdVar = hg0Var2.k;
        xkdVar.sendMessage(xkdVar.obtainMessage(7, i, -1, lfeVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        hg0 hg0Var = this.b;
        synchronized (hg0Var.m) {
            hg0Var.n = null;
        }
        hg0 hg0Var2 = this.b;
        int i = this.a;
        xkd xkdVar = hg0Var2.k;
        xkdVar.sendMessage(xkdVar.obtainMessage(6, i, 1));
    }
}
