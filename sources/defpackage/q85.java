package defpackage;

import android.content.Context;
import android.view.View;
public final class q85 extends meb {
    public final byte F3 = 0;
    public final k11 G3;

    public q85(c95 c95Var, Context context, int i, long j, h8c h8cVar) {
        super(context, i, j, h8cVar, null);
        this.G3 = c95Var;
    }

    @Override
    public final int J() {
        switch (this.F3) {
            case 1:
                return ((meb) this.G3).J();
            default:
                return super.J();
        }
    }

    @Override
    public final d61 j() {
        switch (this.F3) {
            case 0:
                c95 c95Var = (c95) this.G3;
                return new d61(c95Var.c, c95Var.K0);
            default:
                return super.j();
        }
    }

    public q85(meb mebVar, Context context, int i, long j, h8c h8cVar, View view) {
        super(context, i, j, h8cVar, view);
        this.G3 = mebVar;
    }
}
