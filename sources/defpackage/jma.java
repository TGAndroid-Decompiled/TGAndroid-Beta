package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class jma extends n7 {
    public final eoa a;

    public jma(eoa eoaVar) {
        this.a = eoaVar;
    }

    @Override
    public final void g() {
        r7 r7Var = this.a.q0;
        r7Var.setTranslationX(((View) r7Var.getParent()).getMeasuredWidth() - r7Var.getRight());
    }

    @Override
    public final void h() {
        eoa eoaVar = this.a;
        yla ylaVar = eoaVar.M0;
        ImageView imageView = eoaVar.u0;
        eoaVar.Y0 = false;
        eoaVar.Z0 = null;
        r7 r7Var = eoaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(0);
        }
        if (imageView != null && eoaVar.U(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (ylaVar != null) {
            ylaVar.d.N(new q52((byte) 2));
            ylaVar.h = 0L;
            ylaVar.g(false);
        }
        mma mmaVar = eoaVar.W;
        if (mmaVar != null) {
            vv1 vv1Var = mmaVar.a;
            fv1 fv1Var = vv1Var.nd;
            if (fv1Var != null) {
                fv1Var.h();
            }
            vv1Var.H3 = false;
            vv1Var.r0 = false;
            vv1Var.Nc(false);
            vv1Var.od();
        }
        eoaVar.X0 = false;
        eoaVar.setSearchItemVisibility(0);
        eoaVar.j0.G(null, true);
        eoaVar.l0.G(null, true);
        eoaVar.k0.G(null, true);
        eoaVar.m0.F(null, true);
        qna qnaVar = eoaVar.V;
        if (qnaVar != null) {
            qnaVar.E(null, null);
        }
        eoaVar.R0(false);
        u69 u69Var = eoaVar.v0;
        if (u69Var != null) {
            u69Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(q53.h).start();
        }
        if (eoaVar.C0) {
            eoaVar.C0 = false;
        } else {
            eoaVar.z1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        eoa eoaVar = this.a;
        eoaVar.Y0 = true;
        yla ylaVar = eoaVar.M0;
        if (ylaVar != null) {
            if ((eoaVar.getSelectedTab() == 11 || eoaVar.getSelectedTab() == 12) && ylaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            ylaVar.g(z);
        }
        ImageView imageView = eoaVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        r7 r7Var = eoaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        eoaVar.setSearchItemVisibility(8);
        eoaVar.R0(true);
        u69 u69Var = eoaVar.v0;
        if (u69Var != null) {
            u69Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(q53.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        mma mmaVar = this.a.W;
        if (mmaVar != null) {
            mmaVar.a.K7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        qna qnaVar;
        String obj = editTextBoldCursor.getText().toString();
        eoa eoaVar = this.a;
        mma mmaVar = eoaVar.W;
        if (mmaVar != null) {
            vv1 vv1Var = mmaVar.a;
            r7 r7Var = vv1Var.k0;
            if (r7Var != null) {
                vv1Var.I3 = obj;
                r7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && eoaVar.Z0 == null) {
                vv1 vv1Var2 = mmaVar.a;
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
        eoaVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && eoaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        eoaVar.X0 = z;
        eoaVar.post(new w0a(this, (byte) 25));
        int i = eoaVar.n0[0].F;
        if (i == 1) {
            bna bnaVar = eoaVar.j0;
            if (bnaVar != null) {
                bnaVar.G(obj, true);
            }
        } else if (i == 3) {
            bna bnaVar2 = eoaVar.l0;
            if (bnaVar2 != null) {
                bnaVar2.G(obj, true);
            }
        } else if (i == 4) {
            bna bnaVar3 = eoaVar.k0;
            if (bnaVar3 != null) {
                bnaVar3.G(obj, true);
            }
        } else if (i == 7) {
            xma xmaVar = eoaVar.m0;
            if (xmaVar != null) {
                xmaVar.F(obj, true);
            }
        } else if (i == 11 && (qnaVar = eoaVar.V) != null) {
            qnaVar.E(eoaVar.Z0, obj);
        }
    }
}
