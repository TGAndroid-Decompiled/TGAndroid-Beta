package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class q92 extends qeb {
    public final byte S;
    public final View T;

    public q92(r92 r92Var) {
        super(null, true);
        this.S = (byte) 0;
        this.T = r92Var;
    }

    @Override
    public final boolean c(tub tubVar, qzc qzcVar) {
        switch (this.S) {
            case 1:
                if (((tubVar != null && tubVar.linked_community_id != 0) || (qzcVar != null && qzcVar.linked_community_id != 0)) && !((xi3) this.T).R0) {
                    return true;
                }
                return false;
            default:
                return super.c(tubVar, qzcVar);
        }
    }

    @Override
    public final boolean d(long j) {
        switch (this.S) {
            case 1:
                xi3 xi3Var = (xi3) this.T;
                zm3 zm3Var = xi3Var.H4;
                if (zm3Var != null && !xi3Var.R0) {
                    int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i2 = xi3Var.I0;
                    if (i > 0) {
                        qzc b2 = gj7.w1(i2).b2(Long.valueOf(j));
                        if (b2 != null && b2.linked_community_id != 0) {
                            zm3Var.showDialog(new tq2(zm3Var, b2.linked_community_id));
                            return true;
                        }
                    } else {
                        tub O0 = gj7.w1(i2).O0(Long.valueOf(-j));
                        if (O0 != null && O0.linked_community_id != 0) {
                            zm3Var.showDialog(new tq2(zm3Var, O0.linked_community_id));
                            return true;
                        }
                    }
                }
                return false;
            default:
                return super.d(j);
        }
    }

    @Override
    public final void e() {
        switch (this.S) {
            case 1:
                xi3 xi3Var = (xi3) this.T;
                ti3 ti3Var = xi3Var.g0;
                if (ti3Var != null) {
                    ti3Var.u(xi3Var);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                r92 r92Var = (r92) view;
                r92Var.L.getOrCreateStoryViewer().H(r92Var.getContext(), j, new ld1(this, (byte) 23));
                return;
            case 1:
                xi3 xi3Var = (xi3) view;
                ti3 ti3Var = xi3Var.g0;
                if (ti3Var != null) {
                    if (xi3Var.M0 != 0) {
                        ti3Var.r();
                        return;
                    } else {
                        ti3Var.k(xi3Var);
                        return;
                    }
                }
                return;
            case 2:
                ((sb9) view).b(j);
                return;
            default:
                y5f y5fVar = (y5f) view;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.getOrCreateStoryViewer().getClass();
                    R.getOrCreateStoryViewer().H(y5fVar.getContext(), j, leb.a((kf9) y5fVar.getParent()));
                    return;
                }
                return;
        }
    }

    public q92(sb9 sb9Var, wie wieVar) {
        super(wieVar, false);
        this.S = (byte) 2;
        this.T = sb9Var;
    }

    public q92(ViewGroup viewGroup, byte b) {
        super(null, false);
        this.S = b;
        this.T = viewGroup;
    }
}
