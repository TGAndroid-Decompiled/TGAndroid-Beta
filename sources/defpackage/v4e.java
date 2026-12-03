package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class v4e implements ServiceConnection {
    public final int a;
    public final gh0 b;

    public v4e(gh0 gh0Var, int i) {
        this.b = gh0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        pgd pgdVar;
        gh0 gh0Var = this.b;
        if (iBinder == null) {
            gh0Var.z();
            return;
        }
        synchronized (gh0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof pgd)) {
                pgdVar = (pgd) queryLocalInterface;
            } else {
                pgdVar = new pgd(iBinder);
            }
            gh0Var.n = pgdVar;
        }
        gh0 gh0Var2 = this.b;
        int i = this.a;
        nhe nheVar = new nhe(gh0Var2, 0, null);
        and andVar = gh0Var2.k;
        andVar.sendMessage(andVar.obtainMessage(7, i, -1, nheVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        gh0 gh0Var = this.b;
        synchronized (gh0Var.m) {
            gh0Var.n = null;
        }
        gh0 gh0Var2 = this.b;
        int i = this.a;
        and andVar = gh0Var2.k;
        andVar.sendMessage(andVar.obtainMessage(6, i, 1));
    }
}
