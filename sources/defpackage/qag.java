package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
public final class qag extends rgf {
    public final IBinder g;
    public final aj0 h;

    public qag(aj0 aj0Var, int i, IBinder iBinder, Bundle bundle) {
        super(aj0Var, i, bundle);
        this.h = aj0Var;
        this.g = iBinder;
    }

    @Override
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            g4h.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            aj0 aj0Var = this.h;
            String l = aj0Var.l();
            g9a g9aVar = aj0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = aj0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = aj0Var.b(iBinder);
            if (b == null || (!aj0Var.y(2, 4, b) && !aj0Var.y(3, 4, b))) {
                return false;
            }
            aj0Var.z = null;
            Bundle g = aj0Var.g();
            if (g9aVar != null) {
                ((yb5) g9aVar.b).onConnected(g);
                return true;
            }
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override
    public final void b(nx2 nx2Var) {
        aj0 aj0Var = this.h;
        tee teeVar = aj0Var.u;
        if (teeVar != null) {
            ((zb5) teeVar.b).onConnectionFailed(nx2Var);
        }
        aj0Var.s(nx2Var);
    }
}
