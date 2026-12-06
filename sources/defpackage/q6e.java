package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class q6e implements ServiceConnection {
    public final int a;
    public final kh0 b;

    public q6e(kh0 kh0Var, int i) {
        this.b = kh0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        kid kidVar;
        kh0 kh0Var = this.b;
        if (iBinder == null) {
            kh0Var.z();
            return;
        }
        synchronized (kh0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof kid)) {
                kidVar = (kid) queryLocalInterface;
            } else {
                kidVar = new kid(iBinder);
            }
            kh0Var.n = kidVar;
        }
        kh0 kh0Var2 = this.b;
        int i = this.a;
        ije ijeVar = new ije(kh0Var2, 0, null);
        vod vodVar = kh0Var2.k;
        vodVar.sendMessage(vodVar.obtainMessage(7, i, -1, ijeVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        kh0 kh0Var = this.b;
        synchronized (kh0Var.m) {
            kh0Var.n = null;
        }
        kh0 kh0Var2 = this.b;
        int i = this.a;
        vod vodVar = kh0Var2.k;
        vodVar.sendMessage(vodVar.obtainMessage(6, i, 1));
    }
}
