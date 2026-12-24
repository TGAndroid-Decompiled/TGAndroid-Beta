package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class evd implements pk9 {
    public final byte a = 1;
    public final fyd b;
    public final String c;
    public final sk9 d;

    public evd(fyd fydVar, sk9 sk9Var, String str) {
        this.b = fydVar;
        this.d = sk9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        sk9 sk9Var = this.d;
        String str = this.c;
        fyd fydVar = this.b;
        n0g n0gVar = (n0g) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (fydVar.G != 1) {
                    z = true;
                }
                saf.j("Not active connection", z);
                if (sk9Var != null) {
                    cqd cqdVar = (cqd) n0gVar.k();
                    Parcel R = cqdVar.R();
                    R.writeString(str);
                    cqdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (fydVar.G != 1) {
                    z = true;
                }
                saf.j("Not active connection", z);
                cqd cqdVar2 = (cqd) n0gVar.k();
                Parcel R2 = cqdVar2.R();
                R2.writeString(str);
                cqdVar2.W(R2, 12);
                if (sk9Var != null) {
                    cqd cqdVar3 = (cqd) n0gVar.k();
                    Parcel R3 = cqdVar3.R();
                    R3.writeString(str);
                    cqdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public evd(fyd fydVar, String str, sk9 sk9Var) {
        this.b = fydVar;
        this.c = str;
        this.d = sk9Var;
    }
}
