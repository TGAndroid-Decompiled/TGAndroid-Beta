package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ird implements oi9 {
    public final byte a = 1;
    public final iud b;
    public final String c;
    public final ri9 d;

    public ird(iud iudVar, ri9 ri9Var, String str) {
        this.b = iudVar;
        this.d = ri9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        ri9 ri9Var = this.d;
        String str = this.c;
        iud iudVar = this.b;
        rwf rwfVar = (rwf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (iudVar.G != 1) {
                    z = true;
                }
                z6f.j("Not active connection", z);
                if (ri9Var != null) {
                    hmd hmdVar = (hmd) rwfVar.k();
                    Parcel R = hmdVar.R();
                    R.writeString(str);
                    hmdVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (iudVar.G != 1) {
                    z = true;
                }
                z6f.j("Not active connection", z);
                hmd hmdVar2 = (hmd) rwfVar.k();
                Parcel R2 = hmdVar2.R();
                R2.writeString(str);
                hmdVar2.W(R2, 12);
                if (ri9Var != null) {
                    hmd hmdVar3 = (hmd) rwfVar.k();
                    Parcel R3 = hmdVar3.R();
                    R3.writeString(str);
                    hmdVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public ird(iud iudVar, String str, ri9 ri9Var) {
        this.b = iudVar;
        this.c = str;
        this.d = ri9Var;
    }
}
