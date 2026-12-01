package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class gmd implements ie9 {
    public final byte a = 1;
    public final hpd b;
    public final String c;
    public final le9 d;

    public gmd(hpd hpdVar, le9 le9Var, String str) {
        this.b = hpdVar;
        this.d = le9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        le9 le9Var = this.d;
        String str = this.c;
        hpd hpdVar = this.b;
        prf prfVar = (prf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (hpdVar.G != 1) {
                    z = true;
                }
                t1f.j("Not active connection", z);
                if (le9Var != null) {
                    fhd fhdVar = (fhd) prfVar.k();
                    Parcel R = fhdVar.R();
                    R.writeString(str);
                    fhdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (hpdVar.G != 1) {
                    z = true;
                }
                t1f.j("Not active connection", z);
                fhd fhdVar2 = (fhd) prfVar.k();
                Parcel R2 = fhdVar2.R();
                R2.writeString(str);
                fhdVar2.W(R2, 12);
                if (le9Var != null) {
                    fhd fhdVar3 = (fhd) prfVar.k();
                    Parcel R3 = fhdVar3.R();
                    R3.writeString(str);
                    fhdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public gmd(hpd hpdVar, String str, le9 le9Var) {
        this.b = hpdVar;
        this.c = str;
        this.d = le9Var;
    }
}
