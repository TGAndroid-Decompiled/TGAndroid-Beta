package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class dla extends n7 {
    public final yma a;

    public dla(yma ymaVar) {
        this.a = ymaVar;
    }

    @Override
    public final void g() {
        r7 r7Var = this.a.q0;
        r7Var.setTranslationX(((View) r7Var.getParent()).getMeasuredWidth() - r7Var.getRight());
    }

    @Override
    public final void h() {
        yma ymaVar = this.a;
        ska skaVar = ymaVar.M0;
        ImageView imageView = ymaVar.u0;
        ymaVar.Y0 = false;
        ymaVar.Z0 = null;
        r7 r7Var = ymaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(0);
        }
        if (imageView != null && ymaVar.U(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (skaVar != null) {
            skaVar.d.N(new y42((byte) 2));
            skaVar.h = 0L;
            skaVar.g(false);
        }
        gla glaVar = ymaVar.W;
        if (glaVar != null) {
            jv1 jv1Var = glaVar.a;
            tu1 tu1Var = jv1Var.nd;
            if (tu1Var != null) {
                tu1Var.h();
            }
            jv1Var.H3 = false;
            jv1Var.r0 = false;
            jv1Var.Oc(false);
            jv1Var.pd();
        }
        ymaVar.X0 = false;
        ymaVar.setSearchItemVisibility(0);
        ymaVar.j0.G(null, true);
        ymaVar.l0.G(null, true);
        ymaVar.k0.G(null, true);
        ymaVar.m0.F(null, true);
        kma kmaVar = ymaVar.V;
        if (kmaVar != null) {
            kmaVar.E(null, null);
        }
        ymaVar.R0(false);
        s59 s59Var = ymaVar.v0;
        if (s59Var != null) {
            s59Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(v43.h).start();
        }
        if (ymaVar.C0) {
            ymaVar.C0 = false;
        } else {
            ymaVar.z1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        yma ymaVar = this.a;
        ymaVar.Y0 = true;
        ska skaVar = ymaVar.M0;
        if (skaVar != null) {
            if ((ymaVar.getSelectedTab() == 11 || ymaVar.getSelectedTab() == 12) && skaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            skaVar.g(z);
        }
        ImageView imageView = ymaVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        r7 r7Var = ymaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        ymaVar.setSearchItemVisibility(8);
        ymaVar.R0(true);
        s59 s59Var = ymaVar.v0;
        if (s59Var != null) {
            s59Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(v43.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        gla glaVar = this.a.W;
        if (glaVar != null) {
            glaVar.a.K7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        kma kmaVar;
        String obj = editTextBoldCursor.getText().toString();
        yma ymaVar = this.a;
        gla glaVar = ymaVar.W;
        if (glaVar != null) {
            jv1 jv1Var = glaVar.a;
            r7 r7Var = jv1Var.k0;
            if (r7Var != null) {
                jv1Var.I3 = obj;
                r7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && ymaVar.Z0 == null) {
                jv1 jv1Var2 = glaVar.a;
                tu1 tu1Var = jv1Var2.nd;
                if (tu1Var != null) {
                    tu1Var.h();
                }
                jv1Var2.H3 = false;
                jv1Var2.r0 = false;
                jv1Var2.Oc(false);
                jv1Var2.pd();
            }
        }
        ymaVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && ymaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        ymaVar.X0 = z;
        ymaVar.post(new q0a(this, (byte) 23));
        int i = ymaVar.n0[0].F;
        if (i == 1) {
            vla vlaVar = ymaVar.j0;
            if (vlaVar != null) {
                vlaVar.G(obj, true);
            }
        } else if (i == 3) {
            vla vlaVar2 = ymaVar.l0;
            if (vlaVar2 != null) {
                vlaVar2.G(obj, true);
            }
        } else if (i == 4) {
            vla vlaVar3 = ymaVar.k0;
            if (vlaVar3 != null) {
                vlaVar3.G(obj, true);
            }
        } else if (i == 7) {
            rla rlaVar = ymaVar.m0;
            if (rlaVar != null) {
                rlaVar.F(obj, true);
            }
        } else if (i == 11 && (kmaVar = ymaVar.V) != null) {
            kmaVar.E(ymaVar.Z0, obj);
        }
    }
}
