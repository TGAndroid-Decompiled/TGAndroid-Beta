package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Handler;
import java.util.ArrayList;
public final class s74 implements ff9 {
    public final hh2 a = new hh2((byte) 11);
    public final tw3 b;
    public final f17 c;
    public final int d;
    public final ry e;
    public final LogSessionId f;

    public s74(tw3 tw3Var, f17 f17Var, int i, ry ryVar, LogSessionId logSessionId) {
        this.b = tw3Var;
        this.c = f17Var;
        this.d = i;
        this.e = ryVar;
        this.f = logSessionId;
    }

    @Override
    public final oi0[] b(Handler handler, y74 y74Var, y74 y74Var2, y74 y74Var3, y74 y74Var4) {
        ArrayList arrayList = new ArrayList();
        tw3 tw3Var = this.b;
        boolean z = tw3Var.b;
        ry ryVar = this.e;
        hh2 hh2Var = this.a;
        f17 f17Var = this.c;
        if (!z) {
            arrayList.add(new h74(f17Var, hh2Var, ryVar, this.f));
        }
        if (!tw3Var.c) {
            arrayList.add(new j74(f17Var, this.d, hh2Var, ryVar, this.f, tw3Var.e));
        }
        return (oi0[]) arrayList.toArray(new oi0[0]);
    }

    @Override
    public final void a(oi0 oi0Var) {
    }
}
