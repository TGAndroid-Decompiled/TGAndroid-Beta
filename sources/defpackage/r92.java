package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class r92 extends jgb {
    public final byte S;
    public final View T;

    public r92(s92 s92Var) {
        super(null, true);
        this.S = (byte) 0;
        this.T = s92Var;
    }

    @Override
    public final boolean c(bxb bxbVar, k2d k2dVar) {
        switch (this.S) {
            case 1:
                if (((bxbVar != null && bxbVar.linked_community_id != 0) || (k2dVar != null && k2dVar.linked_community_id != 0)) && !((yi3) this.T).R0) {
                    return true;
                }
                return false;
            default:
                return super.c(bxbVar, k2dVar);
        }
    }

    @Override
    public final boolean d(long j) {
        switch (this.S) {
            case 1:
                yi3 yi3Var = (yi3) this.T;
                an3 an3Var = yi3Var.H4;
                if (an3Var != null && !yi3Var.R0) {
                    int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i2 = yi3Var.I0;
                    if (i > 0) {
                        k2d b2 = mk7.w1(i2).b2(Long.valueOf(j));
                        if (b2 != null && b2.linked_community_id != 0) {
                            an3Var.showDialog(new uq2(an3Var, b2.linked_community_id));
                            return true;
                        }
                    } else {
                        bxb O0 = mk7.w1(i2).O0(Long.valueOf(-j));
                        if (O0 != null && O0.linked_community_id != 0) {
                            an3Var.showDialog(new uq2(an3Var, O0.linked_community_id));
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
                yi3 yi3Var = (yi3) this.T;
                ui3 ui3Var = yi3Var.g0;
                if (ui3Var != null) {
                    ui3Var.u(yi3Var);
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
                s92 s92Var = (s92) view;
                s92Var.L.getOrCreateStoryViewer().H(s92Var.getContext(), j, new md1(this, (byte) 23));
                return;
            case 1:
                yi3 yi3Var = (yi3) view;
                ui3 ui3Var = yi3Var.g0;
                if (ui3Var != null) {
                    if (yi3Var.M0 != 0) {
                        ui3Var.r();
                        return;
                    } else {
                        ui3Var.k(yi3Var);
                        return;
                    }
                }
                return;
            case 2:
                ((ld9) view).b(j);
                return;
            default:
                q9f q9fVar = (q9f) view;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.getOrCreateStoryViewer().getClass();
                    R.getOrCreateStoryViewer().H(q9fVar.getContext(), j, fgb.a((ch9) q9fVar.getParent()));
                    return;
                }
                return;
        }
    }

    public r92(ld9 ld9Var, ule uleVar) {
        super(uleVar, false);
        this.S = (byte) 2;
        this.T = ld9Var;
    }

    public r92(ViewGroup viewGroup, byte b) {
        super(null, false);
        this.S = b;
        this.T = viewGroup;
    }
}
