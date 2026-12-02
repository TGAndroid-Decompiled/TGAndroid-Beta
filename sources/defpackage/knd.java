package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class knd implements cf9 {
    public final byte a = 0;
    public final lqd b;
    public final String c;
    public final ff9 d;

    public knd(lqd lqdVar, ff9 ff9Var, String str) {
        this.b = lqdVar;
        this.d = ff9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        ff9 ff9Var = this.d;
        String str = this.c;
        lqd lqdVar = this.b;
        tsf tsfVar = (tsf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (lqdVar.G != 1) {
                    z = true;
                }
                v2f.j("Not active connection", z);
                if (ff9Var != null) {
                    iid iidVar = (iid) tsfVar.k();
                    Parcel R = iidVar.R();
                    R.writeString(str);
                    iidVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (lqdVar.G != 1) {
                    z = true;
                }
                v2f.j("Not active connection", z);
                iid iidVar2 = (iid) tsfVar.k();
                Parcel R2 = iidVar2.R();
                R2.writeString(str);
                iidVar2.W(R2, 12);
                if (ff9Var != null) {
                    iid iidVar3 = (iid) tsfVar.k();
                    Parcel R3 = iidVar3.R();
                    R3.writeString(str);
                    iidVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public knd(lqd lqdVar, String str, ff9 ff9Var) {
        this.b = lqdVar;
        this.c = str;
        this.d = ff9Var;
    }
}
