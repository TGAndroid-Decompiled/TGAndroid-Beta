package defpackage;

import android.content.Context;
import android.view.View;
public final class j45 extends c3b {
    public final byte F3 = 1;
    public final d01 G3;

    public j45(w45 w45Var, Context context, int i, long j, wie wieVar) {
        super(context, i, j, wieVar, null);
        this.G3 = w45Var;
    }

    @Override
    public final int J() {
        switch (this.F3) {
            case 1:
                return ((c3b) this.G3).J();
            default:
                return super.J();
        }
    }

    @Override
    public final u41 i() {
        switch (this.F3) {
            case 0:
                w45 w45Var = (w45) this.G3;
                return new u41(w45Var.c, w45Var.K0);
            default:
                return super.i();
        }
    }

    public j45(c3b c3bVar, Context context, int i, long j, wie wieVar, View view) {
        super(context, i, j, wieVar, view);
        this.G3 = c3bVar;
    }
}
