package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
public final class v6e extends ocd {
    public final IBinder g;
    public final ih0 h;

    public v6e(ih0 ih0Var, int i, IBinder iBinder, Bundle bundle) {
        super(ih0Var, i, bundle);
        this.h = ih0Var;
        this.g = iBinder;
    }

    @Override
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            hze.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            ih0 ih0Var = this.h;
            String l = ih0Var.l();
            ha9 ha9Var = ih0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = ih0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = ih0Var.b(iBinder);
            if (b == null || (!ih0Var.y(2, 4, b) && !ih0Var.y(3, 4, b))) {
                return false;
            }
            ih0Var.z = null;
            Bundle g = ih0Var.g();
            if (ha9Var != null) {
                ((c25) ha9Var.b).onConnected(g);
                return true;
            }
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override
    public final void b(cu2 cu2Var) {
        ih0 ih0Var = this.h;
        e29 e29Var = ih0Var.u;
        if (e29Var != null) {
            ((d25) e29Var.b).onConnectionFailed(cu2Var);
        }
        ih0Var.s(cu2Var);
    }
}
