package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class toa extends p7 {
    public final oqa a;

    public toa(oqa oqaVar) {
        this.a = oqaVar;
    }

    @Override
    public final void g() {
        t7 t7Var = this.a.q0;
        t7Var.setTranslationX(((View) t7Var.getParent()).getMeasuredWidth() - t7Var.getRight());
    }

    @Override
    public final void h() {
        oqa oqaVar = this.a;
        ioa ioaVar = oqaVar.M0;
        ImageView imageView = oqaVar.u0;
        oqaVar.Y0 = false;
        oqaVar.Z0 = null;
        t7 t7Var = oqaVar.p0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        if (imageView != null && oqaVar.W(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (ioaVar != null) {
            ioaVar.d.N(new i62((byte) 2));
            ioaVar.h = 0L;
            ioaVar.g(false);
        }
        woa woaVar = oqaVar.W;
        if (woaVar != null) {
            nw1 nw1Var = woaVar.a;
            xv1 xv1Var = nw1Var.sd;
            if (xv1Var != null) {
                xv1Var.h();
            }
            nw1Var.H3 = false;
            nw1Var.r0 = false;
            nw1Var.Qc(false);
            nw1Var.sd();
        }
        oqaVar.X0 = false;
        oqaVar.setSearchItemVisibility(0);
        oqaVar.j0.G(null, true);
        oqaVar.l0.G(null, true);
        oqaVar.k0.G(null, true);
        oqaVar.m0.F(null, true);
        aqa aqaVar = oqaVar.V;
        if (aqaVar != null) {
            aqaVar.E(null, null);
        }
        oqaVar.V0(false);
        g99 g99Var = oqaVar.v0;
        if (g99Var != null) {
            g99Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(n63.h).start();
        }
        if (oqaVar.C0) {
            oqaVar.C0 = false;
        } else {
            oqaVar.E1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        oqa oqaVar = this.a;
        oqaVar.Y0 = true;
        ioa ioaVar = oqaVar.M0;
        if (ioaVar != null) {
            if ((oqaVar.getSelectedTab() == 11 || oqaVar.getSelectedTab() == 12) && ioaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            ioaVar.g(z);
        }
        ImageView imageView = oqaVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        t7 t7Var = oqaVar.p0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        oqaVar.setSearchItemVisibility(8);
        oqaVar.V0(true);
        g99 g99Var = oqaVar.v0;
        if (g99Var != null) {
            g99Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(n63.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        woa woaVar = this.a.W;
        if (woaVar != null) {
            woaVar.a.L7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        aqa aqaVar;
        String obj = editTextBoldCursor.getText().toString();
        oqa oqaVar = this.a;
        woa woaVar = oqaVar.W;
        if (woaVar != null) {
            nw1 nw1Var = woaVar.a;
            t7 t7Var = nw1Var.k0;
            if (t7Var != null) {
                nw1Var.I3 = obj;
                t7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && oqaVar.Z0 == null) {
                nw1 nw1Var2 = woaVar.a;
                xv1 xv1Var = nw1Var2.sd;
                if (xv1Var != null) {
                    xv1Var.h();
                }
                nw1Var2.H3 = false;
                nw1Var2.r0 = false;
                nw1Var2.Qc(false);
                nw1Var2.sd();
            }
        }
        oqaVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && oqaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        oqaVar.X0 = z;
        oqaVar.post(new kna(this, (byte) 1));
        int i = oqaVar.n0[0].F;
        if (i == 1) {
            kpa kpaVar = oqaVar.j0;
            if (kpaVar != null) {
                kpaVar.G(obj, true);
            }
        } else if (i == 3) {
            kpa kpaVar2 = oqaVar.l0;
            if (kpaVar2 != null) {
                kpaVar2.G(obj, true);
            }
        } else if (i == 4) {
            kpa kpaVar3 = oqaVar.k0;
            if (kpaVar3 != null) {
                kpaVar3.G(obj, true);
            }
        } else if (i == 7) {
            hpa hpaVar = oqaVar.m0;
            if (hpaVar != null) {
                hpaVar.F(obj, true);
            }
        } else if (i == 11 && (aqaVar = oqaVar.V) != null) {
            aqaVar.E(oqaVar.Z0, obj);
        }
    }
}
