package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class urd implements si9 {
    public final byte a = 1;
    public final uud b;
    public final String c;
    public final vi9 d;

    public urd(uud uudVar, vi9 vi9Var, String str) {
        this.b = uudVar;
        this.d = vi9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        vi9 vi9Var = this.d;
        String str = this.c;
        uud uudVar = this.b;
        dxf dxfVar = (dxf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (uudVar.G != 1) {
                    z = true;
                }
                l7f.j("Not active connection", z);
                if (vi9Var != null) {
                    smd smdVar = (smd) dxfVar.k();
                    Parcel R = smdVar.R();
                    R.writeString(str);
                    smdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (uudVar.G != 1) {
                    z = true;
                }
                l7f.j("Not active connection", z);
                smd smdVar2 = (smd) dxfVar.k();
                Parcel R2 = smdVar2.R();
                R2.writeString(str);
                smdVar2.W(R2, 12);
                if (vi9Var != null) {
                    smd smdVar3 = (smd) dxfVar.k();
                    Parcel R3 = smdVar3.R();
                    R3.writeString(str);
                    smdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public urd(uud uudVar, String str, vi9 vi9Var) {
        this.b = uudVar;
        this.c = str;
        this.d = vi9Var;
    }
}
