package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class i3e implements iq9 {
    public final byte a = 1;
    public final i6e b;
    public final String c;
    public final lq9 d;

    public i3e(i6e i6eVar, lq9 lq9Var, String str) {
        this.b = i6eVar;
        this.d = lq9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        lq9 lq9Var = this.d;
        String str = this.c;
        i6e i6eVar = this.b;
        o8g o8gVar = (o8g) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (i6eVar.G != 1) {
                    z = true;
                }
                rjf.j("Not active connection", z);
                if (lq9Var != null) {
                    jyd jydVar = (jyd) o8gVar.k();
                    Parcel R = jydVar.R();
                    R.writeString(str);
                    jydVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (i6eVar.G != 1) {
                    z = true;
                }
                rjf.j("Not active connection", z);
                jyd jydVar2 = (jyd) o8gVar.k();
                Parcel R2 = jydVar2.R();
                R2.writeString(str);
                jydVar2.W(R2, 12);
                if (lq9Var != null) {
                    jyd jydVar3 = (jyd) o8gVar.k();
                    Parcel R3 = jydVar3.R();
                    R3.writeString(str);
                    jydVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public i3e(i6e i6eVar, String str, lq9 lq9Var) {
        this.b = i6eVar;
        this.c = str;
        this.d = lq9Var;
    }
}
