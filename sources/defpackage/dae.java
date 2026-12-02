package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
public final class dae extends xfd {
    public final IBinder g;
    public final fh0 h;

    public dae(fh0 fh0Var, int i, IBinder iBinder, Bundle bundle) {
        super(fh0Var, i, bundle);
        this.h = fh0Var;
        this.g = iBinder;
    }

    @Override
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            v2f.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            fh0 fh0Var = this.h;
            String l = fh0Var.l();
            gw8 gw8Var = fh0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = fh0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = fh0Var.b(iBinder);
            if (b == null || (!fh0Var.y(2, 4, b) && !fh0Var.y(3, 4, b))) {
                return false;
            }
            fh0Var.z = null;
            Bundle g = fh0Var.g();
            if (gw8Var != null) {
                ((u35) gw8Var.b).onConnected(g);
                return true;
            }
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override
    public final void b(ru2 ru2Var) {
        fh0 fh0Var = this.h;
        v59 v59Var = fh0Var.u;
        if (v59Var != null) {
            ((v35) v59Var.b).onConnectionFailed(ru2Var);
        }
        fh0Var.s(ru2Var);
    }
}
