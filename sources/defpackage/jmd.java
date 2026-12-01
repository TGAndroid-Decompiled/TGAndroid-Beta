package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class jmd implements le9 {
    public final byte a = 1;
    public final kpd b;
    public final String c;
    public final oe9 d;

    public jmd(kpd kpdVar, oe9 oe9Var, String str) {
        this.b = kpdVar;
        this.d = oe9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        oe9 oe9Var = this.d;
        String str = this.c;
        kpd kpdVar = this.b;
        srf srfVar = (srf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (kpdVar.G != 1) {
                    z = true;
                }
                w1f.j("Not active connection", z);
                if (oe9Var != null) {
                    ihd ihdVar = (ihd) srfVar.k();
                    Parcel R = ihdVar.R();
                    R.writeString(str);
                    ihdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (kpdVar.G != 1) {
                    z = true;
                }
                w1f.j("Not active connection", z);
                ihd ihdVar2 = (ihd) srfVar.k();
                Parcel R2 = ihdVar2.R();
                R2.writeString(str);
                ihdVar2.W(R2, 12);
                if (oe9Var != null) {
                    ihd ihdVar3 = (ihd) srfVar.k();
                    Parcel R3 = ihdVar3.R();
                    R3.writeString(str);
                    ihdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public jmd(kpd kpdVar, String str, oe9 oe9Var) {
        this.b = kpdVar;
        this.c = str;
        this.d = oe9Var;
    }
}
