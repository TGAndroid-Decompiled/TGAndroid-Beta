package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
public final class jce extends cid {
    public final IBinder g;
    public final rh0 h;

    public jce(rh0 rh0Var, int i, IBinder iBinder, Bundle bundle) {
        super(rh0Var, i, bundle);
        this.h = rh0Var;
        this.g = iBinder;
    }

    @Override
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            f5f.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            rh0 rh0Var = this.h;
            String l = rh0Var.l();
            r6d r6dVar = rh0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = rh0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = rh0Var.b(iBinder);
            if (b == null || (!rh0Var.y(2, 4, b) && !rh0Var.y(3, 4, b))) {
                return false;
            }
            rh0Var.z = null;
            Bundle g = rh0Var.g();
            if (r6dVar != null) {
                ((n55) r6dVar.b).onConnected(g);
                return true;
            }
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override
    public final void b(av2 av2Var) {
        rh0 rh0Var = this.h;
        fu8 fu8Var = rh0Var.u;
        if (fu8Var != null) {
            ((o55) fu8Var.b).onConnectionFailed(av2Var);
        }
        rh0Var.s(av2Var);
    }
}
