package defpackage;

import android.content.Context;
import android.view.View;
public final class e35 extends t4b {
    public final wz0 A3;
    public final byte z3 = 0;

    public e35(q35 q35Var, Context context, int i, long j, ayb aybVar) {
        super(context, i, j, aybVar, null);
        this.A3 = q35Var;
    }

    @Override
    public final int K() {
        switch (this.z3) {
            case 1:
                return ((t4b) this.A3).K();
            default:
                return super.K();
        }
    }

    @Override
    public final m41 j() {
        switch (this.z3) {
            case 0:
                q35 q35Var = (q35) this.A3;
                return new m41(q35Var.c, q35Var.H0);
            default:
                return super.j();
        }
    }

    public e35(t4b t4bVar, Context context, int i, long j, ayb aybVar, View view) {
        super(context, i, j, aybVar, view);
        this.A3 = t4bVar;
    }
}
