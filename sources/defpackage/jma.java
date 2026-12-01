package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class jma extends n7 {
    public final foa a;

    public jma(foa foaVar) {
        this.a = foaVar;
    }

    @Override
    public final void g() {
        r7 r7Var = this.a.q0;
        r7Var.setTranslationX(((View) r7Var.getParent()).getMeasuredWidth() - r7Var.getRight());
    }

    @Override
    public final void h() {
        foa foaVar = this.a;
        yla ylaVar = foaVar.M0;
        ImageView imageView = foaVar.u0;
        foaVar.Y0 = false;
        foaVar.Z0 = null;
        r7 r7Var = foaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(0);
        }
        if (imageView != null && foaVar.U(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (ylaVar != null) {
            ylaVar.d.N(new q52((byte) 2));
            ylaVar.h = 0L;
            ylaVar.g(false);
        }
        mma mmaVar = foaVar.W;
        if (mmaVar != null) {
            vv1 vv1Var = mmaVar.a;
            fv1 fv1Var = vv1Var.nd;
            if (fv1Var != null) {
                fv1Var.h();
            }
            vv1Var.H3 = false;
            vv1Var.r0 = false;
            vv1Var.Oc(false);
            vv1Var.pd();
        }
        foaVar.X0 = false;
        foaVar.setSearchItemVisibility(0);
        foaVar.j0.G(null, true);
        foaVar.l0.G(null, true);
        foaVar.k0.G(null, true);
        foaVar.m0.F(null, true);
        rna rnaVar = foaVar.V;
        if (rnaVar != null) {
            rnaVar.E(null, null);
        }
        foaVar.R0(false);
        w69 w69Var = foaVar.v0;
        if (w69Var != null) {
            w69Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(q53.h).start();
        }
        if (foaVar.C0) {
            foaVar.C0 = false;
        } else {
            foaVar.z1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        foa foaVar = this.a;
        foaVar.Y0 = true;
        yla ylaVar = foaVar.M0;
        if (ylaVar != null) {
            if ((foaVar.getSelectedTab() == 11 || foaVar.getSelectedTab() == 12) && ylaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            ylaVar.g(z);
        }
        ImageView imageView = foaVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        r7 r7Var = foaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        foaVar.setSearchItemVisibility(8);
        foaVar.R0(true);
        w69 w69Var = foaVar.v0;
        if (w69Var != null) {
            w69Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(q53.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        mma mmaVar = this.a.W;
        if (mmaVar != null) {
            mmaVar.a.L7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        rna rnaVar;
        String obj = editTextBoldCursor.getText().toString();
        foa foaVar = this.a;
        mma mmaVar = foaVar.W;
        if (mmaVar != null) {
            vv1 vv1Var = mmaVar.a;
            r7 r7Var = vv1Var.k0;
            if (r7Var != null) {
                vv1Var.I3 = obj;
                r7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && foaVar.Z0 == null) {
                vv1 vv1Var2 = mmaVar.a;
                fv1 fv1Var = vv1Var2.nd;
                if (fv1Var != null) {
                    fv1Var.h();
                }
                vv1Var2.H3 = false;
                vv1Var2.r0 = false;
                vv1Var2.Oc(false);
                vv1Var2.pd();
            }
        }
        foaVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && foaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        foaVar.X0 = z;
        foaVar.post(new n0a(this, (byte) 27));
        int i = foaVar.n0[0].F;
        if (i == 1) {
            bna bnaVar = foaVar.j0;
            if (bnaVar != null) {
                bnaVar.G(obj, true);
            }
        } else if (i == 3) {
            bna bnaVar2 = foaVar.l0;
            if (bnaVar2 != null) {
                bnaVar2.G(obj, true);
            }
        } else if (i == 4) {
            bna bnaVar3 = foaVar.k0;
            if (bnaVar3 != null) {
                bnaVar3.G(obj, true);
            }
        } else if (i == 7) {
            xma xmaVar = foaVar.m0;
            if (xmaVar != null) {
                xmaVar.F(obj, true);
            }
        } else if (i == 11 && (rnaVar = foaVar.V) != null) {
            rnaVar.E(foaVar.Z0, obj);
        }
    }
}
