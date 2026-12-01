package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class gma extends n7 {
    public final coa a;

    public gma(coa coaVar) {
        this.a = coaVar;
    }

    @Override
    public final void g() {
        r7 r7Var = this.a.q0;
        r7Var.setTranslationX(((View) r7Var.getParent()).getMeasuredWidth() - r7Var.getRight());
    }

    @Override
    public final void h() {
        coa coaVar = this.a;
        vla vlaVar = coaVar.M0;
        ImageView imageView = coaVar.u0;
        coaVar.Y0 = false;
        coaVar.Z0 = null;
        r7 r7Var = coaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(0);
        }
        if (imageView != null && coaVar.U(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (vlaVar != null) {
            vlaVar.d.N(new q52((byte) 2));
            vlaVar.h = 0L;
            vlaVar.g(false);
        }
        jma jmaVar = coaVar.W;
        if (jmaVar != null) {
            vv1 vv1Var = jmaVar.a;
            fv1 fv1Var = vv1Var.nd;
            if (fv1Var != null) {
                fv1Var.h();
            }
            vv1Var.H3 = false;
            vv1Var.r0 = false;
            vv1Var.Nc(false);
            vv1Var.od();
        }
        coaVar.X0 = false;
        coaVar.setSearchItemVisibility(0);
        coaVar.j0.G(null, true);
        coaVar.l0.G(null, true);
        coaVar.k0.G(null, true);
        coaVar.m0.F(null, true);
        ona onaVar = coaVar.V;
        if (onaVar != null) {
            onaVar.E(null, null);
        }
        coaVar.R0(false);
        r69 r69Var = coaVar.v0;
        if (r69Var != null) {
            r69Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(q53.h).start();
        }
        if (coaVar.C0) {
            coaVar.C0 = false;
        } else {
            coaVar.z1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        coa coaVar = this.a;
        coaVar.Y0 = true;
        vla vlaVar = coaVar.M0;
        if (vlaVar != null) {
            if ((coaVar.getSelectedTab() == 11 || coaVar.getSelectedTab() == 12) && vlaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            vlaVar.g(z);
        }
        ImageView imageView = coaVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        r7 r7Var = coaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        coaVar.setSearchItemVisibility(8);
        coaVar.R0(true);
        r69 r69Var = coaVar.v0;
        if (r69Var != null) {
            r69Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(q53.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        jma jmaVar = this.a.W;
        if (jmaVar != null) {
            jmaVar.a.K7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        ona onaVar;
        String obj = editTextBoldCursor.getText().toString();
        coa coaVar = this.a;
        jma jmaVar = coaVar.W;
        if (jmaVar != null) {
            vv1 vv1Var = jmaVar.a;
            r7 r7Var = vv1Var.k0;
            if (r7Var != null) {
                vv1Var.I3 = obj;
                r7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && coaVar.Z0 == null) {
                vv1 vv1Var2 = jmaVar.a;
                fv1 fv1Var = vv1Var2.nd;
                if (fv1Var != null) {
                    fv1Var.h();
                }
                vv1Var2.H3 = false;
                vv1Var2.r0 = false;
                vv1Var2.Nc(false);
                vv1Var2.od();
            }
        }
        coaVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && coaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        coaVar.X0 = z;
        coaVar.post(new j0a(this, (byte) 27));
        int i = coaVar.n0[0].F;
        if (i == 1) {
            yma ymaVar = coaVar.j0;
            if (ymaVar != null) {
                ymaVar.G(obj, true);
            }
        } else if (i == 3) {
            yma ymaVar2 = coaVar.l0;
            if (ymaVar2 != null) {
                ymaVar2.G(obj, true);
            }
        } else if (i == 4) {
            yma ymaVar3 = coaVar.k0;
            if (ymaVar3 != null) {
                ymaVar3.G(obj, true);
            }
        } else if (i == 7) {
            uma umaVar = coaVar.m0;
            if (umaVar != null) {
                umaVar.F(obj, true);
            }
        } else if (i == 11 && (onaVar = coaVar.V) != null) {
            onaVar.E(coaVar.Z0, obj);
        }
    }
}
