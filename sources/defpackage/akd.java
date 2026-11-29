package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class akd implements kc9 {
    public final byte a = 1;
    public final and b;
    public final String c;
    public final nc9 d;

    public akd(and andVar, nc9 nc9Var, String str) {
        this.b = andVar;
        this.d = nc9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        nc9 nc9Var = this.d;
        String str = this.c;
        and andVar = this.b;
        kpf kpfVar = (kpf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (andVar.G != 1) {
                    z = true;
                }
                hze.j("Not active connection", z);
                if (nc9Var != null) {
                    zed zedVar = (zed) kpfVar.k();
                    Parcel R = zedVar.R();
                    R.writeString(str);
                    zedVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (andVar.G != 1) {
                    z = true;
                }
                hze.j("Not active connection", z);
                zed zedVar2 = (zed) kpfVar.k();
                Parcel R2 = zedVar2.R();
                R2.writeString(str);
                zedVar2.W(R2, 12);
                if (nc9Var != null) {
                    zed zedVar3 = (zed) kpfVar.k();
                    Parcel R3 = zedVar3.R();
                    R3.writeString(str);
                    zedVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public akd(and andVar, String str, nc9 nc9Var) {
        this.b = andVar;
        this.c = str;
        this.d = nc9Var;
    }
}
