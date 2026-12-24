package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
public final class kre extends lxd {
    public final IBinder g;
    public final dj0 h;

    public kre(dj0 dj0Var, int i, IBinder iBinder, Bundle bundle) {
        super(dj0Var, i, bundle);
        this.h = dj0Var;
        this.g = iBinder;
    }

    @Override
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            zkf.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            dj0 dj0Var = this.h;
            String l = dj0Var.l();
            vld vldVar = dj0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = dj0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = dj0Var.b(iBinder);
            if (b == null || (!dj0Var.y(2, 4, b) && !dj0Var.y(3, 4, b))) {
                return false;
            }
            dj0Var.z = null;
            Bundle g = dj0Var.g();
            if (vldVar != null) {
                ((ec5) vldVar.b).onConnected(g);
                return true;
            }
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override
    public final void b(vx2 vx2Var) {
        dj0 dj0Var = this.h;
        eg9 eg9Var = dj0Var.u;
        if (eg9Var != null) {
            ((fc5) eg9Var.b).onConnectionFailed(vx2Var);
        }
        dj0Var.s(vx2Var);
    }
}
