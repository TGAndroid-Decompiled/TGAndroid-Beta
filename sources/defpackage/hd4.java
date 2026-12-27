package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Handler;
import java.util.ArrayList;
public final class hd4 implements cs9 {
    public final gl2 a = new gl2((byte) 11);
    public final l14 b;
    public final ta7 c;
    public final int d;
    public final kz e;
    public final LogSessionId f;

    public hd4(l14 l14Var, ta7 ta7Var, int i, kz kzVar, LogSessionId logSessionId) {
        this.b = l14Var;
        this.c = ta7Var;
        this.d = i;
        this.e = kzVar;
        this.f = logSessionId;
    }

    @Override
    public final nj0[] b(Handler handler, nd4 nd4Var, nd4 nd4Var2, nd4 nd4Var3, nd4 nd4Var4) {
        ArrayList arrayList = new ArrayList();
        l14 l14Var = this.b;
        boolean z = l14Var.b;
        kz kzVar = this.e;
        gl2 gl2Var = this.a;
        ta7 ta7Var = this.c;
        if (!z) {
            arrayList.add(new wc4(ta7Var, gl2Var, kzVar, this.f));
        }
        if (!l14Var.c) {
            arrayList.add(new yc4(ta7Var, this.d, gl2Var, kzVar, this.f, l14Var.e));
        }
        return (nj0[]) arrayList.toArray(new nj0[0]);
    }

    @Override
    public final void a(nj0 nj0Var) {
    }
}
