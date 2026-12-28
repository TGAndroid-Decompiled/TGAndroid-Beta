package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Handler;
import java.util.ArrayList;
public final class s94 implements xi9 {
    public final ti2 a = new ti2((byte) 11);
    public final jy3 b;
    public final w37 c;
    public final int d;
    public final vy e;
    public final LogSessionId f;

    public s94(jy3 jy3Var, w37 w37Var, int i, vy vyVar, LogSessionId logSessionId) {
        this.b = jy3Var;
        this.c = w37Var;
        this.d = i;
        this.e = vyVar;
        this.f = logSessionId;
    }

    @Override
    public final ui0[] b(Handler handler, y94 y94Var, y94 y94Var2, y94 y94Var3, y94 y94Var4) {
        ArrayList arrayList = new ArrayList();
        jy3 jy3Var = this.b;
        boolean z = jy3Var.b;
        vy vyVar = this.e;
        ti2 ti2Var = this.a;
        w37 w37Var = this.c;
        if (!z) {
            arrayList.add(new h94(w37Var, ti2Var, vyVar, this.f));
        }
        if (!jy3Var.c) {
            arrayList.add(new j94(w37Var, this.d, ti2Var, vyVar, this.f, jy3Var.e));
        }
        return (ui0[]) arrayList.toArray(new ui0[0]);
    }

    @Override
    public final void a(ui0 ui0Var) {
    }
}
