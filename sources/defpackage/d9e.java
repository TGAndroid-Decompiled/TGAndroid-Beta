package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
public final class d9e extends wed {
    public final IBinder g;
    public final sg0 h;

    public d9e(sg0 sg0Var, int i, IBinder iBinder, Bundle bundle) {
        super(sg0Var, i, bundle);
        this.h = sg0Var;
        this.g = iBinder;
    }

    @Override
    public final boolean a() {
        IBinder iBinder = this.g;
        try {
            w1f.h(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            sg0 sg0Var = this.h;
            String l = sg0Var.l();
            ac9 ac9Var = sg0Var.t;
            if (!l.equals(interfaceDescriptor)) {
                String l2 = sg0Var.l();
                StringBuilder sb = new StringBuilder(l2.length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(l2);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface b = sg0Var.b(iBinder);
            if (b == null || (!sg0Var.y(2, 4, b) && !sg0Var.y(3, 4, b))) {
                return false;
            }
            sg0Var.z = null;
            Bundle g = sg0Var.g();
            if (ac9Var != null) {
                ((a35) ac9Var.b).onConnected(g);
                return true;
            }
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override
    public final void b(zt2 zt2Var) {
        sg0 sg0Var = this.h;
        qu8 qu8Var = sg0Var.u;
        if (qu8Var != null) {
            ((b35) qu8Var.b).onConnectionFailed(zt2Var);
        }
        sg0Var.s(zt2Var);
    }
}
