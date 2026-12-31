package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class k82 extends f9b {
    public final byte S;
    public final View T;

    public k82(l82 l82Var) {
        super(null, true);
        this.S = (byte) 0;
        this.T = l82Var;
    }

    @Override
    public final boolean c(iqb iqbVar, s8d s8dVar) {
        switch (this.S) {
            case 1:
                if (((iqbVar != null && iqbVar.linked_community_id != 0) || (s8dVar != null && s8dVar.linked_community_id != 0)) && !((hh3) this.T).R0) {
                    return true;
                }
                return false;
            default:
                return super.c(iqbVar, s8dVar);
        }
    }

    @Override
    public final boolean d(long j) {
        switch (this.S) {
            case 1:
                hh3 hh3Var = (hh3) this.T;
                jl3 jl3Var = hh3Var.H4;
                if (jl3Var != null && !hh3Var.R0) {
                    int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i2 = hh3Var.I0;
                    if (i > 0) {
                        s8d b2 = gg7.w1(i2).b2(Long.valueOf(j));
                        if (b2 != null && b2.linked_community_id != 0) {
                            jl3Var.showDialog(new fp2(jl3Var, b2.linked_community_id));
                            return true;
                        }
                    } else {
                        iqb O0 = gg7.w1(i2).O0(Long.valueOf(-j));
                        if (O0 != null && O0.linked_community_id != 0) {
                            jl3Var.showDialog(new fp2(jl3Var, O0.linked_community_id));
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
                hh3 hh3Var = (hh3) this.T;
                dh3 dh3Var = hh3Var.g0;
                if (dh3Var != null) {
                    dh3Var.u(hh3Var);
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
                l82 l82Var = (l82) view;
                l82Var.L.getOrCreateStoryViewer().H(l82Var.getContext(), j, new xc1(this, (byte) 23));
                return;
            case 1:
                hh3 hh3Var = (hh3) view;
                dh3 dh3Var = hh3Var.g0;
                if (dh3Var != null) {
                    if (hh3Var.M0 != 0) {
                        dh3Var.r();
                        return;
                    } else {
                        dh3Var.k(hh3Var);
                        return;
                    }
                }
                return;
            case 2:
                ((d89) view).b(j);
                return;
            default:
                whf whfVar = (whf) view;
                e R = LaunchActivity.R();
                if (R != null) {
                    R.getOrCreateStoryViewer().getClass();
                    R.getOrCreateStoryViewer().H(whfVar.getContext(), j, b9b.a((rb9) whfVar.getParent()));
                    return;
                }
                return;
        }
    }

    public k82(d89 d89Var, wue wueVar) {
        super(wueVar, false);
        this.S = (byte) 2;
        this.T = d89Var;
    }

    public k82(ViewGroup viewGroup, byte b) {
        super(null, false);
        this.S = b;
        this.T = viewGroup;
    }
}
