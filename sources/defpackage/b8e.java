package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
public final class b8e extends udd {
    public final IBinder g;
    public final hg0 h;

    public b8e(hg0 hg0Var, int i, IBinder iBinder, Bundle bundle) {
        super(hg0Var, i, bundle);
        this.h = hg0Var;
        this.g = iBinder;
    }

    @Override
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            r0f.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            hg0 hg0Var = this.h;
            String l = hg0Var.l();
            eb9 eb9Var = hg0Var.t;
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
            if (eb9Var != null) {
                ((b25) eb9Var.b).onConnected(g);
                return true;
            }
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override
    public final void b(gt2 gt2Var) {
        hg0 hg0Var = this.h;
        d39 d39Var = hg0Var.u;
        if (d39Var != null) {
            ((c25) d39Var.b).onConnectionFailed(gt2Var);
        }
        hg0Var.s(gt2Var);
    }
}
