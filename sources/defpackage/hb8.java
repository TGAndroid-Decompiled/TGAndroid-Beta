package defpackage;

import android.view.ViewGroup;
public final class hb8 extends no9 {
    public ue7 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.b() == 0) {
            return false;
        }
        return this.c.D(pp9Var);
    }

    @Override
    public final int b() {
        ue7 ue7Var = this.c;
        int K = ue7Var.K();
        ue7Var.Q0 = K;
        return K + 1;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        if (i > 0) {
            this.c.t(pp9Var, i - 1);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
            this.e = wbVar;
            return new pp9(wbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
