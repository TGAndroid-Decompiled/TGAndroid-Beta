package defpackage;

import android.content.Context;
import android.view.View;
public final class d35 extends s4b {
    public final wz0 A3;
    public final byte z3 = 0;

    public d35(p35 p35Var, Context context, int i, long j, yxb yxbVar) {
        super(context, i, j, yxbVar, null);
        this.A3 = p35Var;
    }

    @Override
    public final int K() {
        switch (this.z3) {
            case 1:
                return ((s4b) this.A3).K();
            default:
                return super.K();
        }
    }

    @Override
    public final m41 j() {
        switch (this.z3) {
            case 0:
                p35 p35Var = (p35) this.A3;
                return new m41(p35Var.c, p35Var.H0);
            default:
                return super.j();
        }
    }

    public d35(s4b s4bVar, Context context, int i, long j, yxb yxbVar, View view) {
        super(context, i, j, yxbVar, view);
        this.A3 = s4bVar;
    }
}
