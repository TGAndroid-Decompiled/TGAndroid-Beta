package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class tvd {
    public final rf1 a;

    public tvd(rf1 rf1Var) {
        this.a = rf1Var;
    }

    public final void a() {
        rf1 rf1Var = this.a;
        myd mydVar = rf1Var.e;
        if (mydVar != null) {
            try {
                tp9 tp9Var = rf1Var.j;
                if (tp9Var != null) {
                    tp9Var.u();
                }
                byd bydVar = (byd) mydVar;
                Parcel R = bydVar.R();
                int i = l6e.a;
                R.writeInt(0);
                bydVar.V(R, 1);
            } catch (RemoteException e) {
                rf1.m.a(e, "Unable to call %s on %s.", "onConnected", myd.class.getSimpleName());
            }
            zzb zzbVar = rf1Var.l;
            if (zzbVar != null) {
                pp2.M((pp2) zzbVar.b, new x7g(new cu8(3)));
            }
        }
    }
}
