package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class jnd implements bf9 {
    public final byte a = 0;
    public final kqd b;
    public final String c;
    public final ef9 d;

    public jnd(kqd kqdVar, ef9 ef9Var, String str) {
        this.b = kqdVar;
        this.d = ef9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        ef9 ef9Var = this.d;
        String str = this.c;
        kqd kqdVar = this.b;
        ssf ssfVar = (ssf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (kqdVar.G != 1) {
                    z = true;
                }
                u2f.j("Not active connection", z);
                if (ef9Var != null) {
                    hid hidVar = (hid) ssfVar.k();
                    Parcel R = hidVar.R();
                    R.writeString(str);
                    hidVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (kqdVar.G != 1) {
                    z = true;
                }
                u2f.j("Not active connection", z);
                hid hidVar2 = (hid) ssfVar.k();
                Parcel R2 = hidVar2.R();
                R2.writeString(str);
                hidVar2.W(R2, 12);
                if (ef9Var != null) {
                    hid hidVar3 = (hid) ssfVar.k();
                    Parcel R3 = hidVar3.R();
                    R3.writeString(str);
                    hidVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public jnd(kqd kqdVar, String str, ef9 ef9Var) {
        this.b = kqdVar;
        this.c = str;
        this.d = ef9Var;
    }
}
