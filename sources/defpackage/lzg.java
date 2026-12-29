package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class lzg implements ServiceConnection {
    public final int a;
    public final hi0 b;

    public lzg(hi0 hi0Var, int i) {
        this.b = hi0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        kbg kbgVar;
        hi0 hi0Var = this.b;
        if (iBinder == null) {
            hi0Var.z();
            return;
        }
        synchronized (hi0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof kbg)) {
                kbgVar = (kbg) queryLocalInterface;
            } else {
                kbgVar = new kbg(iBinder);
            }
            hi0Var.n = kbgVar;
        }
        hi0 hi0Var2 = this.b;
        int i = this.a;
        cch cchVar = new cch(hi0Var2, 0, null);
        rhg rhgVar = hi0Var2.k;
        rhgVar.sendMessage(rhgVar.obtainMessage(7, i, -1, cchVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        hi0 hi0Var = this.b;
        synchronized (hi0Var.m) {
            hi0Var.n = null;
        }
        hi0 hi0Var2 = this.b;
        int i = this.a;
        rhg rhgVar = hi0Var2.k;
        rhgVar.sendMessage(rhgVar.obtainMessage(6, i, 1));
    }
}
