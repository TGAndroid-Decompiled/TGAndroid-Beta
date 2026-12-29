package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class aig implements pj9 {
    public final byte a = 1;
    public final alg b;
    public final String c;
    public final sj9 d;

    public aig(alg algVar, sj9 sj9Var, String str) {
        this.b = algVar;
        this.d = sj9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        sj9 sj9Var = this.d;
        String str = this.c;
        alg algVar = this.b;
        fni fniVar = (fni) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (algVar.G != 1) {
                    z = true;
                }
                ryh.j("Not active connection", z);
                if (sj9Var != null) {
                    adg adgVar = (adg) fniVar.k();
                    Parcel R = adgVar.R();
                    R.writeString(str);
                    adgVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (algVar.G != 1) {
                    z = true;
                }
                ryh.j("Not active connection", z);
                adg adgVar2 = (adg) fniVar.k();
                Parcel R2 = adgVar2.R();
                R2.writeString(str);
                adgVar2.W(R2, 12);
                if (sj9Var != null) {
                    adg adgVar3 = (adg) fniVar.k();
                    Parcel R3 = adgVar3.R();
                    R3.writeString(str);
                    adgVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public aig(alg algVar, String str, sj9 sj9Var) {
        this.b = algVar;
        this.c = str;
        this.d = sj9Var;
    }
}
