package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class kmd implements me9 {
    public final byte a = 1;
    public final lpd b;
    public final String c;
    public final pe9 d;

    public kmd(lpd lpdVar, pe9 pe9Var, String str) {
        this.b = lpdVar;
        this.d = pe9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        pe9 pe9Var = this.d;
        String str = this.c;
        lpd lpdVar = this.b;
        trf trfVar = (trf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (lpdVar.G != 1) {
                    z = true;
                }
                x1f.j("Not active connection", z);
                if (pe9Var != null) {
                    jhd jhdVar = (jhd) trfVar.k();
                    Parcel R = jhdVar.R();
                    R.writeString(str);
                    jhdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (lpdVar.G != 1) {
                    z = true;
                }
                x1f.j("Not active connection", z);
                jhd jhdVar2 = (jhd) trfVar.k();
                Parcel R2 = jhdVar2.R();
                R2.writeString(str);
                jhdVar2.W(R2, 12);
                if (pe9Var != null) {
                    jhd jhdVar3 = (jhd) trfVar.k();
                    Parcel R3 = jhdVar3.R();
                    R3.writeString(str);
                    jhdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public kmd(lpd lpdVar, String str, pe9 pe9Var) {
        this.b = lpdVar;
        this.c = str;
        this.d = pe9Var;
    }
}
