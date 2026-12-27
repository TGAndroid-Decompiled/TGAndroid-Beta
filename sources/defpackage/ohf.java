package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class ohf {
    public final lg1 a;

    public ohf(lg1 lg1Var) {
        this.a = lg1Var;
    }

    public final void a() {
        lg1 lg1Var = this.a;
        hkf hkfVar = lg1Var.e;
        if (hkfVar != null) {
            try {
                fr9 fr9Var = lg1Var.j;
                if (fr9Var != null) {
                    fr9Var.u();
                }
                wjf wjfVar = (wjf) hkfVar;
                Parcel R = wjfVar.R();
                int i = hsf.a;
                R.writeInt(0);
                wjfVar.V(R, 1);
            } catch (RemoteException e) {
                lg1.m.a(e, "Unable to call %s on %s.", "onConnected", hkf.class.getSimpleName());
            }
            tee teeVar = lg1Var.l;
            if (teeVar != null) {
                jq2.K((jq2) teeVar.b, new qth(new kv8(3)));
            }
        }
    }
}
