package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qsa extends p7 {
    public final kua a;

    public qsa(kua kuaVar) {
        this.a = kuaVar;
    }

    @Override
    public final void g() {
        t7 t7Var = this.a.b0;
        t7Var.setTranslationX(((View) t7Var.getParent()).getMeasuredWidth() - t7Var.getRight());
    }

    @Override
    public final void h() {
        kua kuaVar = this.a;
        fsa fsaVar = kuaVar.x0;
        ImageView imageView = kuaVar.f0;
        kuaVar.J0 = false;
        kuaVar.K0 = null;
        t7 t7Var = kuaVar.a0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        if (imageView != null && kuaVar.V(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (fsaVar != null) {
            fsaVar.d.P(new d62((byte) 2));
            fsaVar.h = 0L;
            fsaVar.g(false);
        }
        rsa rsaVar = kuaVar.J;
        if (rsaVar != null) {
            hw1 hw1Var = rsaVar.a;
            qv1 qv1Var = hw1Var.yd;
            if (qv1Var != null) {
                qv1Var.h();
            }
            hw1Var.I3 = false;
            hw1Var.s0 = false;
            hw1Var.Sc(false);
            hw1Var.vd();
        }
        kuaVar.I0 = false;
        kuaVar.setSearchItemVisibility(0);
        kuaVar.R.G(null, true);
        kuaVar.T.G(null, true);
        kuaVar.S.G(null, true);
        kuaVar.U.F(null, true);
        wta wtaVar = kuaVar.I;
        if (wtaVar != null) {
            wtaVar.E(null, null);
        }
        kuaVar.X0(false);
        fd9 fd9Var = kuaVar.g0;
        if (fd9Var != null) {
            fd9Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(a73.h).start();
        }
        if (kuaVar.n0) {
            kuaVar.n0 = false;
        } else {
            kuaVar.D1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        kua kuaVar = this.a;
        kuaVar.J0 = true;
        fsa fsaVar = kuaVar.x0;
        if (fsaVar != null) {
            if ((kuaVar.getSelectedTab() == 11 || kuaVar.getSelectedTab() == 12) && fsaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            fsaVar.g(z);
        }
        ImageView imageView = kuaVar.f0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        t7 t7Var = kuaVar.a0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        kuaVar.setSearchItemVisibility(8);
        kuaVar.X0(true);
        fd9 fd9Var = kuaVar.g0;
        if (fd9Var != null) {
            fd9Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(a73.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        rsa rsaVar = this.a.J;
        if (rsaVar != null) {
            rsaVar.a.J7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        wta wtaVar;
        String obj = editTextBoldCursor.getText().toString();
        kua kuaVar = this.a;
        rsa rsaVar = kuaVar.J;
        if (rsaVar != null) {
            hw1 hw1Var = rsaVar.a;
            t7 t7Var = hw1Var.l0;
            if (t7Var != null) {
                hw1Var.J3 = obj;
                t7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && kuaVar.K0 == null) {
                hw1 hw1Var2 = rsaVar.a;
                qv1 qv1Var = hw1Var2.yd;
                if (qv1Var != null) {
                    qv1Var.h();
                }
                hw1Var2.I3 = false;
                hw1Var2.s0 = false;
                hw1Var2.Sc(false);
                hw1Var2.vd();
            }
        }
        kuaVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && kuaVar.K0 == null) {
            z = false;
        } else {
            z = true;
        }
        kuaVar.I0 = z;
        kuaVar.post(new jha(this, (byte) 7));
        int i = kuaVar.V[0].y;
        if (i == 1) {
            hta htaVar = kuaVar.R;
            if (htaVar != null) {
                htaVar.G(obj, true);
            }
        } else if (i == 3) {
            hta htaVar2 = kuaVar.T;
            if (htaVar2 != null) {
                htaVar2.G(obj, true);
            }
        } else if (i == 4) {
            hta htaVar3 = kuaVar.S;
            if (htaVar3 != null) {
                htaVar3.G(obj, true);
            }
        } else if (i == 7) {
            eta etaVar = kuaVar.U;
            if (etaVar != null) {
                etaVar.F(obj, true);
            }
        } else if (i == 11 && (wtaVar = kuaVar.I) != null) {
            wtaVar.E(kuaVar.K0, obj);
        }
    }
}
