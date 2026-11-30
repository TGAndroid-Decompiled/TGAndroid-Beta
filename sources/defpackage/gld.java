package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class gld implements hd9 {
    public final byte a = 1;
    public final god b;
    public final String c;
    public final kd9 d;

    public gld(god godVar, kd9 kd9Var, String str) {
        this.b = godVar;
        this.d = kd9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        kd9 kd9Var = this.d;
        String str = this.c;
        god godVar = this.b;
        qqf qqfVar = (qqf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (godVar.G != 1) {
                    z = true;
                }
                r0f.j("Not active connection", z);
                if (kd9Var != null) {
                    fgd fgdVar = (fgd) qqfVar.k();
                    Parcel R = fgdVar.R();
                    R.writeString(str);
                    fgdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (godVar.G != 1) {
                    z = true;
                }
                r0f.j("Not active connection", z);
                fgd fgdVar2 = (fgd) qqfVar.k();
                Parcel R2 = fgdVar2.R();
                R2.writeString(str);
                fgdVar2.W(R2, 12);
                if (kd9Var != null) {
                    fgd fgdVar3 = (fgd) qqfVar.k();
                    Parcel R3 = fgdVar3.R();
                    R3.writeString(str);
                    fgdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public gld(god godVar, String str, kd9 kd9Var) {
        this.b = godVar;
        this.c = str;
        this.d = kd9Var;
    }
}
