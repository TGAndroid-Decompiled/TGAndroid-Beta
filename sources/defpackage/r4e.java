package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class r4e implements ir9 {
    public final byte a = 1;
    public final r7e b;
    public final String c;
    public final lr9 d;

    public r4e(r7e r7eVar, lr9 lr9Var, String str) {
        this.b = r7eVar;
        this.d = lr9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        lr9 lr9Var = this.d;
        String str = this.c;
        r7e r7eVar = this.b;
        x9g x9gVar = (x9g) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (r7eVar.G != 1) {
                    z = true;
                }
                zkf.j("Not active connection", z);
                if (lr9Var != null) {
                    szd szdVar = (szd) x9gVar.k();
                    Parcel R = szdVar.R();
                    R.writeString(str);
                    szdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (r7eVar.G != 1) {
                    z = true;
                }
                zkf.j("Not active connection", z);
                szd szdVar2 = (szd) x9gVar.k();
                Parcel R2 = szdVar2.R();
                R2.writeString(str);
                szdVar2.W(R2, 12);
                if (lr9Var != null) {
                    szd szdVar3 = (szd) x9gVar.k();
                    Parcel R3 = szdVar3.R();
                    R3.writeString(str);
                    szdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public r4e(r7e r7eVar, String str, lr9 lr9Var) {
        this.b = r7eVar;
        this.c = str;
        this.d = lr9Var;
    }
}
