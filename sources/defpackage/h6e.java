package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
public final class h6e extends bcd {
    public final IBinder g;
    public final hg0 h;

    public h6e(hg0 hg0Var, int i, IBinder iBinder, Bundle bundle) {
        super(hg0Var, i, bundle);
        this.h = hg0Var;
        this.g = iBinder;
    }

    @Override
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            vye.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            hg0 hg0Var = this.h;
            String l = hg0Var.l();
            r29 r29Var = hg0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = hg0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = hg0Var.b(iBinder);
            if (b == null || (!hg0Var.y(2, 4, b) && !hg0Var.y(3, 4, b))) {
                return false;
            }
            hg0Var.z = null;
            Bundle g = hg0Var.g();
            if (r29Var != null) {
                ((h15) r29Var.b).onConnected(g);
                return true;
            }
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override
    public final void b(ft2 ft2Var) {
        hg0 hg0Var = this.h;
        t29 t29Var = hg0Var.u;
        if (t29Var != null) {
            ((i15) t29Var.b).onConnectionFailed(ft2Var);
        }
        hg0Var.s(ft2Var);
    }
}
