package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
public final class v4e implements ServiceConnection {
    public final int a;
    public final fh0 b;

    public v4e(fh0 fh0Var, int i) {
        this.b = fh0Var;
        this.a = i;
    }

    @Override
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        pgd pgdVar;
        fh0 fh0Var = this.b;
        if (iBinder == null) {
            fh0Var.z();
            return;
        }
        synchronized (fh0Var.m) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            if (queryLocalInterface != null && (queryLocalInterface instanceof pgd)) {
                pgdVar = (pgd) queryLocalInterface;
            } else {
                pgdVar = new pgd(iBinder);
            }
            fh0Var.n = pgdVar;
        }
        fh0 fh0Var2 = this.b;
        int i = this.a;
        nhe nheVar = new nhe(fh0Var2, 0, null);
        and andVar = fh0Var2.k;
        andVar.sendMessage(andVar.obtainMessage(7, i, -1, nheVar));
    }

    @Override
    public final void onServiceDisconnected(ComponentName componentName) {
        fh0 fh0Var = this.b;
        synchronized (fh0Var.m) {
            fh0Var.n = null;
        }
        fh0 fh0Var2 = this.b;
        int i = this.a;
        and andVar = fh0Var2.k;
        andVar.sendMessage(andVar.obtainMessage(6, i, 1));
    }
}
