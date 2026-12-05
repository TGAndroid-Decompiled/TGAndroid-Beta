package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
public final class sbe extends lhd {
    public final IBinder g;
    public final gh0 h;

    public sbe(gh0 gh0Var, int i, IBinder iBinder, Bundle bundle) {
        super(gh0Var, i, bundle);
        this.h = gh0Var;
        this.g = iBinder;
    }

    @Override
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            n4f.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            gh0 gh0Var = this.h;
            String l = gh0Var.l();
            e59 e59Var = gh0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = gh0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = gh0Var.b(iBinder);
            if (b == null || (!gh0Var.y(2, 4, b) && !gh0Var.y(3, 4, b))) {
                return false;
            }
            gh0Var.z = null;
            Bundle g = gh0Var.g();
            if (e59Var != null) {
                ((d45) e59Var.b).onConnected(g);
                return true;
            }
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override
    public final void b(su2 su2Var) {
        gh0 gh0Var = this.h;
        ct8 ct8Var = gh0Var.u;
        if (ct8Var != null) {
            ((e45) ct8Var.b).onConnectionFailed(su2Var);
        }
        gh0Var.s(su2Var);
    }
}
