package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hpa extends p7 {
    public final era a;

    public hpa(era eraVar) {
        this.a = eraVar;
    }

    @Override
    public final void g() {
        t7 t7Var = this.a.q0;
        t7Var.setTranslationX(((View) t7Var.getParent()).getMeasuredWidth() - t7Var.getRight());
    }

    @Override
    public final void h() {
        era eraVar = this.a;
        woa woaVar = eraVar.M0;
        ImageView imageView = eraVar.u0;
        eraVar.Y0 = false;
        eraVar.Z0 = null;
        t7 t7Var = eraVar.p0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        if (imageView != null && eraVar.W(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (woaVar != null) {
            woaVar.d.N(new j62((byte) 2));
            woaVar.h = 0L;
            woaVar.g(false);
        }
        kpa kpaVar = eraVar.W;
        if (kpaVar != null) {
            ow1 ow1Var = kpaVar.a;
            yv1 yv1Var = ow1Var.wd;
            if (yv1Var != null) {
                yv1Var.h();
            }
            ow1Var.H3 = false;
            ow1Var.r0 = false;
            ow1Var.Rc(false);
            ow1Var.td();
        }
        eraVar.X0 = false;
        eraVar.setSearchItemVisibility(0);
        eraVar.j0.G(null, true);
        eraVar.l0.G(null, true);
        eraVar.k0.G(null, true);
        eraVar.m0.F(null, true);
        qqa qqaVar = eraVar.V;
        if (qqaVar != null) {
            qqaVar.E(null, null);
        }
        eraVar.V0(false);
        ca9 ca9Var = eraVar.v0;
        if (ca9Var != null) {
            ca9Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(r63.h).start();
        }
        if (eraVar.C0) {
            eraVar.C0 = false;
        } else {
            eraVar.E1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        era eraVar = this.a;
        eraVar.Y0 = true;
        woa woaVar = eraVar.M0;
        if (woaVar != null) {
            if ((eraVar.getSelectedTab() == 11 || eraVar.getSelectedTab() == 12) && woaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            woaVar.g(z);
        }
        ImageView imageView = eraVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        t7 t7Var = eraVar.p0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        eraVar.setSearchItemVisibility(8);
        eraVar.V0(true);
        ca9 ca9Var = eraVar.v0;
        if (ca9Var != null) {
            ca9Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(r63.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        kpa kpaVar = this.a.W;
        if (kpaVar != null) {
            kpaVar.a.M7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        qqa qqaVar;
        String obj = editTextBoldCursor.getText().toString();
        era eraVar = this.a;
        kpa kpaVar = eraVar.W;
        if (kpaVar != null) {
            ow1 ow1Var = kpaVar.a;
            t7 t7Var = ow1Var.k0;
            if (t7Var != null) {
                ow1Var.I3 = obj;
                t7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && eraVar.Z0 == null) {
                ow1 ow1Var2 = kpaVar.a;
                yv1 yv1Var = ow1Var2.wd;
                if (yv1Var != null) {
                    yv1Var.h();
                }
                ow1Var2.H3 = false;
                ow1Var2.r0 = false;
                ow1Var2.Rc(false);
                ow1Var2.td();
            }
        }
        eraVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && eraVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        eraVar.X0 = z;
        eraVar.post(new jia(this, (byte) 5));
        int i = eraVar.n0[0].F;
        if (i == 1) {
            aqa aqaVar = eraVar.j0;
            if (aqaVar != null) {
                aqaVar.G(obj, true);
            }
        } else if (i == 3) {
            aqa aqaVar2 = eraVar.l0;
            if (aqaVar2 != null) {
                aqaVar2.G(obj, true);
            }
        } else if (i == 4) {
            aqa aqaVar3 = eraVar.k0;
            if (aqaVar3 != null) {
                aqaVar3.G(obj, true);
            }
        } else if (i == 7) {
            wpa wpaVar = eraVar.m0;
            if (wpaVar != null) {
                wpaVar.F(obj, true);
            }
        } else if (i == 11 && (qqaVar = eraVar.V) != null) {
            qqaVar.E(eraVar.Z0, obj);
        }
    }
}
