package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class epd implements rg9 {
    public final byte a = 1;
    public final fsd b;
    public final String c;
    public final vg9 d;

    public epd(fsd fsdVar, vg9 vg9Var, String str) {
        this.b = fsdVar;
        this.d = vg9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        vg9 vg9Var = this.d;
        String str = this.c;
        fsd fsdVar = this.b;
        ouf oufVar = (ouf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (fsdVar.G != 1) {
                    z = true;
                }
                r4f.j("Not active connection", z);
                if (vg9Var != null) {
                    ckd ckdVar = (ckd) oufVar.k();
                    Parcel R = ckdVar.R();
                    R.writeString(str);
                    ckdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (fsdVar.G != 1) {
                    z = true;
                }
                r4f.j("Not active connection", z);
                ckd ckdVar2 = (ckd) oufVar.k();
                Parcel R2 = ckdVar2.R();
                R2.writeString(str);
                ckdVar2.W(R2, 12);
                if (vg9Var != null) {
                    ckd ckdVar3 = (ckd) oufVar.k();
                    Parcel R3 = ckdVar3.R();
                    R3.writeString(str);
                    ckdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public epd(fsd fsdVar, String str, vg9 vg9Var) {
        this.b = fsdVar;
        this.c = str;
        this.d = vg9Var;
    }
}
