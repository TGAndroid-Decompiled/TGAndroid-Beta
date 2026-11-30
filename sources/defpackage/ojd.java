package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ojd implements ac9 {
    public final byte a = 0;
    public final omd b;
    public final String c;
    public final dc9 d;

    public ojd(omd omdVar, dc9 dc9Var, String str) {
        this.b = omdVar;
        this.d = dc9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        dc9 dc9Var = this.d;
        String str = this.c;
        omd omdVar = this.b;
        yof yofVar = (yof) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (omdVar.G != 1) {
                    z = true;
                }
                vye.j("Not active connection", z);
                if (dc9Var != null) {
                    ned nedVar = (ned) yofVar.k();
                    Parcel R = nedVar.R();
                    R.writeString(str);
                    nedVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (omdVar.G != 1) {
                    z = true;
                }
                vye.j("Not active connection", z);
                ned nedVar2 = (ned) yofVar.k();
                Parcel R2 = nedVar2.R();
                R2.writeString(str);
                nedVar2.W(R2, 12);
                if (dc9Var != null) {
                    ned nedVar3 = (ned) yofVar.k();
                    Parcel R3 = nedVar3.R();
                    R3.writeString(str);
                    nedVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public ojd(omd omdVar, String str, dc9 dc9Var) {
        this.b = omdVar;
        this.c = str;
        this.d = dc9Var;
    }
}
