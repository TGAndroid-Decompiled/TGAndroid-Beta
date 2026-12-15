package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class tqa extends p7 {
    public final qsa a;

    public tqa(qsa qsaVar) {
        this.a = qsaVar;
    }

    @Override
    public final void g() {
        t7 t7Var = this.a.q0;
        t7Var.setTranslationX(((View) t7Var.getParent()).getMeasuredWidth() - t7Var.getRight());
    }

    @Override
    public final void h() {
        qsa qsaVar = this.a;
        iqa iqaVar = qsaVar.M0;
        ImageView imageView = qsaVar.u0;
        qsaVar.Y0 = false;
        qsaVar.Z0 = null;
        t7 t7Var = qsaVar.p0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        if (imageView != null && qsaVar.W(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (iqaVar != null) {
            iqaVar.d.O(new j62((byte) 2));
            iqaVar.h = 0L;
            iqaVar.g(false);
        }
        wqa wqaVar = qsaVar.W;
        if (wqaVar != null) {
            ow1 ow1Var = wqaVar.a;
            xv1 xv1Var = ow1Var.vd;
            if (xv1Var != null) {
                xv1Var.h();
            }
            ow1Var.H3 = false;
            ow1Var.r0 = false;
            ow1Var.Oc(false);
            ow1Var.rd();
        }
        qsaVar.X0 = false;
        qsaVar.setSearchItemVisibility(0);
        qsaVar.j0.G(null, true);
        qsaVar.l0.G(null, true);
        qsaVar.k0.G(null, true);
        qsaVar.m0.F(null, true);
        csa csaVar = qsaVar.V;
        if (csaVar != null) {
            csaVar.E(null, null);
        }
        qsaVar.V0(false);
        gb9 gb9Var = qsaVar.v0;
        if (gb9Var != null) {
            gb9Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(f73.h).start();
        }
        if (qsaVar.C0) {
            qsaVar.C0 = false;
        } else {
            qsaVar.E1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        qsa qsaVar = this.a;
        qsaVar.Y0 = true;
        iqa iqaVar = qsaVar.M0;
        if (iqaVar != null) {
            if ((qsaVar.getSelectedTab() == 11 || qsaVar.getSelectedTab() == 12) && iqaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            iqaVar.g(z);
        }
        ImageView imageView = qsaVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        t7 t7Var = qsaVar.p0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        qsaVar.setSearchItemVisibility(8);
        qsaVar.V0(true);
        gb9 gb9Var = qsaVar.v0;
        if (gb9Var != null) {
            gb9Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(f73.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        wqa wqaVar = this.a.W;
        if (wqaVar != null) {
            wqaVar.a.I7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        csa csaVar;
        String obj = editTextBoldCursor.getText().toString();
        qsa qsaVar = this.a;
        wqa wqaVar = qsaVar.W;
        if (wqaVar != null) {
            ow1 ow1Var = wqaVar.a;
            t7 t7Var = ow1Var.k0;
            if (t7Var != null) {
                ow1Var.I3 = obj;
                t7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && qsaVar.Z0 == null) {
                ow1 ow1Var2 = wqaVar.a;
                xv1 xv1Var = ow1Var2.vd;
                if (xv1Var != null) {
                    xv1Var.h();
                }
                ow1Var2.H3 = false;
                ow1Var2.r0 = false;
                ow1Var2.Oc(false);
                ow1Var2.rd();
            }
        }
        qsaVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && qsaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        qsaVar.X0 = z;
        qsaVar.post(new zea(this, (byte) 8));
        int i = qsaVar.n0[0].F;
        if (i == 1) {
            lra lraVar = qsaVar.j0;
            if (lraVar != null) {
                lraVar.G(obj, true);
            }
        } else if (i == 3) {
            lra lraVar2 = qsaVar.l0;
            if (lraVar2 != null) {
                lraVar2.G(obj, true);
            }
        } else if (i == 4) {
            lra lraVar3 = qsaVar.k0;
            if (lraVar3 != null) {
                lraVar3.G(obj, true);
            }
        } else if (i == 7) {
            ira iraVar = qsaVar.m0;
            if (iraVar != null) {
                iraVar.F(obj, true);
            }
        } else if (i == 11 && (csaVar = qsaVar.V) != null) {
            csaVar.E(qsaVar.Z0, obj);
        }
    }
}
