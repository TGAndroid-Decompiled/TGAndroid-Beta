package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Handler;
import java.util.ArrayList;
public final class t94 implements pk9 {
    public final ui2 a = new ui2((byte) 11);
    public final ky3 b;
    public final d57 c;
    public final int d;
    public final vy e;
    public final LogSessionId f;

    public t94(ky3 ky3Var, d57 d57Var, int i, vy vyVar, LogSessionId logSessionId) {
        this.b = ky3Var;
        this.c = d57Var;
        this.d = i;
        this.e = vyVar;
        this.f = logSessionId;
    }

    @Override
    public final ui0[] b(Handler handler, z94 z94Var, z94 z94Var2, z94 z94Var3, z94 z94Var4) {
        ArrayList arrayList = new ArrayList();
        ky3 ky3Var = this.b;
        boolean z = ky3Var.b;
        vy vyVar = this.e;
        ui2 ui2Var = this.a;
        d57 d57Var = this.c;
        if (!z) {
            arrayList.add(new i94(d57Var, ui2Var, vyVar, this.f));
        }
        if (!ky3Var.c) {
            arrayList.add(new k94(d57Var, this.d, ui2Var, vyVar, this.f, ky3Var.e));
        }
        return (ui0[]) arrayList.toArray(new ui0[0]);
    }

    @Override
    public final void a(ui0 ui0Var) {
    }
}
