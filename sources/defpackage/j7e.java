package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class j7e implements ServiceConnection {
    public final int a;
    public final qh0 b;

    public j7e(qh0 qh0Var, int i) {
        this.b = qh0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        djd djdVar;
        qh0 qh0Var = this.b;
        if (iBinder == null) {
            qh0Var.z();
            return;
        }
        synchronized (qh0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof djd)) {
                djdVar = (djd) queryLocalInterface;
            } else {
                djdVar = new djd(iBinder);
            }
            qh0Var.n = djdVar;
        }
        qh0 qh0Var2 = this.b;
        int i = this.a;
        ake akeVar = new ake(qh0Var2, 0, null);
        opd opdVar = qh0Var2.k;
        opdVar.sendMessage(opdVar.obtainMessage(7, i, -1, akeVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        qh0 qh0Var = this.b;
        synchronized (qh0Var.m) {
            qh0Var.n = null;
        }
        qh0 qh0Var2 = this.b;
        int i = this.a;
        opd opdVar = qh0Var2.k;
        opdVar.sendMessage(opdVar.obtainMessage(6, i, 1));
    }
}
