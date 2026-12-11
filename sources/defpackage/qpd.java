package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class qpd implements mh9 {
    public final byte a = 1;
    public final rsd b;
    public final String c;
    public final ph9 d;

    public qpd(rsd rsdVar, ph9 ph9Var, String str) {
        this.b = rsdVar;
        this.d = ph9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        ph9 ph9Var = this.d;
        String str = this.c;
        rsd rsdVar = this.b;
        zuf zufVar = (zuf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (rsdVar.G != 1) {
                    z = true;
                }
                f5f.j("Not active connection", z);
                if (ph9Var != null) {
                    nkd nkdVar = (nkd) zufVar.k();
                    Parcel R = nkdVar.R();
                    R.writeString(str);
                    nkdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (rsdVar.G != 1) {
                    z = true;
                }
                f5f.j("Not active connection", z);
                nkd nkdVar2 = (nkd) zufVar.k();
                Parcel R2 = nkdVar2.R();
                R2.writeString(str);
                nkdVar2.W(R2, 12);
                if (ph9Var != null) {
                    nkd nkdVar3 = (nkd) zufVar.k();
                    Parcel R3 = nkdVar3.R();
                    R3.writeString(str);
                    nkdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public qpd(rsd rsdVar, String str, ph9 ph9Var) {
        this.b = rsdVar;
        this.c = str;
        this.d = ph9Var;
    }
}
