package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class opa extends p7 {
    public final kra a;

    public opa(kra kraVar) {
        this.a = kraVar;
    }

    @Override
    public final void g() {
        t7 t7Var = this.a.q0;
        t7Var.setTranslationX(((View) t7Var.getParent()).getMeasuredWidth() - t7Var.getRight());
    }

    @Override
    public final void h() {
        kra kraVar = this.a;
        dpa dpaVar = kraVar.M0;
        ImageView imageView = kraVar.u0;
        kraVar.Y0 = false;
        kraVar.Z0 = null;
        t7 t7Var = kraVar.p0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        if (imageView != null && kraVar.W(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (dpaVar != null) {
            dpaVar.d.N(new m62((byte) 2));
            dpaVar.h = 0L;
            dpaVar.g(false);
        }
        rpa rpaVar = kraVar.W;
        if (rpaVar != null) {
            rw1 rw1Var = rpaVar.a;
            bw1 bw1Var = rw1Var.sd;
            if (bw1Var != null) {
                bw1Var.h();
            }
            rw1Var.H3 = false;
            rw1Var.r0 = false;
            rw1Var.Qc(false);
            rw1Var.sd();
        }
        kraVar.X0 = false;
        kraVar.setSearchItemVisibility(0);
        kraVar.j0.G(null, true);
        kraVar.l0.G(null, true);
        kraVar.k0.G(null, true);
        kraVar.m0.F(null, true);
        wqa wqaVar = kraVar.V;
        if (wqaVar != null) {
            wqaVar.E(null, null);
        }
        kraVar.V0(false);
        la9 la9Var = kraVar.v0;
        if (la9Var != null) {
            la9Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(t63.h).start();
        }
        if (kraVar.C0) {
            kraVar.C0 = false;
        } else {
            kraVar.E1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        kra kraVar = this.a;
        kraVar.Y0 = true;
        dpa dpaVar = kraVar.M0;
        if (dpaVar != null) {
            if ((kraVar.getSelectedTab() == 11 || kraVar.getSelectedTab() == 12) && dpaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            dpaVar.g(z);
        }
        ImageView imageView = kraVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        t7 t7Var = kraVar.p0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        kraVar.setSearchItemVisibility(8);
        kraVar.V0(true);
        la9 la9Var = kraVar.v0;
        if (la9Var != null) {
            la9Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(t63.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        rpa rpaVar = this.a.W;
        if (rpaVar != null) {
            rpaVar.a.L7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        wqa wqaVar;
        String obj = editTextBoldCursor.getText().toString();
        kra kraVar = this.a;
        rpa rpaVar = kraVar.W;
        if (rpaVar != null) {
            rw1 rw1Var = rpaVar.a;
            t7 t7Var = rw1Var.k0;
            if (t7Var != null) {
                rw1Var.I3 = obj;
                t7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && kraVar.Z0 == null) {
                rw1 rw1Var2 = rpaVar.a;
                bw1 bw1Var = rw1Var2.sd;
                if (bw1Var != null) {
                    bw1Var.h();
                }
                rw1Var2.H3 = false;
                rw1Var2.r0 = false;
                rw1Var2.Qc(false);
                rw1Var2.sd();
            }
        }
        kraVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && kraVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        kraVar.X0 = z;
        kraVar.post(new jea(this, (byte) 7));
        int i = kraVar.n0[0].F;
        if (i == 1) {
            gqa gqaVar = kraVar.j0;
            if (gqaVar != null) {
                gqaVar.G(obj, true);
            }
        } else if (i == 3) {
            gqa gqaVar2 = kraVar.l0;
            if (gqaVar2 != null) {
                gqaVar2.G(obj, true);
            }
        } else if (i == 4) {
            gqa gqaVar3 = kraVar.k0;
            if (gqaVar3 != null) {
                gqaVar3.G(obj, true);
            }
        } else if (i == 7) {
            cqa cqaVar = kraVar.m0;
            if (cqaVar != null) {
                cqaVar.F(obj, true);
            }
        } else if (i == 11 && (wqaVar = kraVar.V) != null) {
            wqaVar.E(kraVar.Z0, obj);
        }
    }
}
