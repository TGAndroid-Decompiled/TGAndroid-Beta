package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ppg implements fe9 {
    public final byte a = 0;
    public final psg b;
    public final String c;
    public final ie9 d;

    public ppg(psg psgVar, ie9 ie9Var, String str) {
        this.b = psgVar;
        this.d = ie9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        ie9 ie9Var = this.d;
        String str = this.c;
        psg psgVar = this.b;
        qui quiVar = (qui) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (psgVar.G != 1) {
                    z = true;
                }
                z6i.j("Not active connection", z);
                if (ie9Var != null) {
                    pkg pkgVar = (pkg) quiVar.k();
                    Parcel R = pkgVar.R();
                    R.writeString(str);
                    pkgVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (psgVar.G != 1) {
                    z = true;
                }
                z6i.j("Not active connection", z);
                pkg pkgVar2 = (pkg) quiVar.k();
                Parcel R2 = pkgVar2.R();
                R2.writeString(str);
                pkgVar2.W(R2, 12);
                if (ie9Var != null) {
                    pkg pkgVar3 = (pkg) quiVar.k();
                    Parcel R3 = pkgVar3.R();
                    R3.writeString(str);
                    pkgVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public ppg(psg psgVar, String str, ie9 ie9Var) {
        this.b = psgVar;
        this.c = str;
        this.d = ie9Var;
    }
}
