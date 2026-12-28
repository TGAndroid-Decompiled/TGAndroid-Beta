package defpackage;

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class geg implements xh9 {
    public final byte a = 0;
    public final ghg b;
    public final String c;
    public final ai9 d;

    public geg(ghg ghgVar, ai9 ai9Var, String str) {
        this.b = ghgVar;
        this.d = ai9Var;
        this.c = str;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        ai9 ai9Var = this.d;
        String str = this.c;
        ghg ghgVar = this.b;
        lji ljiVar = (lji) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        switch (b) {
            case 0:
                if (ghgVar.G != 1) {
                    z = true;
                }
                dvh.j("Not active connection", z);
                if (ai9Var != null) {
                    g9g g9gVar = (g9g) ljiVar.k();
                    Parcel R = g9gVar.R();
                    R.writeString(str);
                    g9gVar.W(R, 12);
                }
                taskCompletionSource.setResult(null);
                return;
            default:
                if (ghgVar.G != 1) {
                    z = true;
                }
                dvh.j("Not active connection", z);
                g9g g9gVar2 = (g9g) ljiVar.k();
                Parcel R2 = g9gVar2.R();
                R2.writeString(str);
                g9gVar2.W(R2, 12);
                if (ai9Var != null) {
                    g9g g9gVar3 = (g9g) ljiVar.k();
                    Parcel R3 = g9gVar3.R();
                    R3.writeString(str);
                    g9gVar3.W(R3, 11);
                }
                taskCompletionSource.setResult(null);
                return;
        }
    }

    public geg(ghg ghgVar, String str, ai9 ai9Var) {
        this.b = ghgVar;
        this.c = str;
        this.d = ai9Var;
    }
}
