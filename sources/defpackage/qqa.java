package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qqa extends p7 {
    public final nsa a;

    public qqa(nsa nsaVar) {
        this.a = nsaVar;
    }

    @Override
    public final void g() {
        t7 t7Var = this.a.q0;
        t7Var.setTranslationX(((View) t7Var.getParent()).getMeasuredWidth() - t7Var.getRight());
    }

    @Override
    public final void h() {
        nsa nsaVar = this.a;
        fqa fqaVar = nsaVar.M0;
        ImageView imageView = nsaVar.u0;
        nsaVar.Y0 = false;
        nsaVar.Z0 = null;
        t7 t7Var = nsaVar.p0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        if (imageView != null && nsaVar.W(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (fqaVar != null) {
            fqaVar.d.O(new j62((byte) 2));
            fqaVar.h = 0L;
            fqaVar.g(false);
        }
        tqa tqaVar = nsaVar.W;
        if (tqaVar != null) {
            ow1 ow1Var = tqaVar.a;
            xv1 xv1Var = ow1Var.vd;
            if (xv1Var != null) {
                xv1Var.h();
            }
            ow1Var.H3 = false;
            ow1Var.r0 = false;
            ow1Var.Oc(false);
            ow1Var.rd();
        }
        nsaVar.X0 = false;
        nsaVar.setSearchItemVisibility(0);
        nsaVar.j0.G(null, true);
        nsaVar.l0.G(null, true);
        nsaVar.k0.G(null, true);
        nsaVar.m0.F(null, true);
        zra zraVar = nsaVar.V;
        if (zraVar != null) {
            zraVar.E(null, null);
        }
        nsaVar.V0(false);
        db9 db9Var = nsaVar.v0;
        if (db9Var != null) {
            db9Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(f73.h).start();
        }
        if (nsaVar.C0) {
            nsaVar.C0 = false;
        } else {
            nsaVar.E1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        nsa nsaVar = this.a;
        nsaVar.Y0 = true;
        fqa fqaVar = nsaVar.M0;
        if (fqaVar != null) {
            if ((nsaVar.getSelectedTab() == 11 || nsaVar.getSelectedTab() == 12) && fqaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            fqaVar.g(z);
        }
        ImageView imageView = nsaVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        t7 t7Var = nsaVar.p0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        nsaVar.setSearchItemVisibility(8);
        nsaVar.V0(true);
        db9 db9Var = nsaVar.v0;
        if (db9Var != null) {
            db9Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(f73.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        tqa tqaVar = this.a.W;
        if (tqaVar != null) {
            tqaVar.a.I7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        zra zraVar;
        String obj = editTextBoldCursor.getText().toString();
        nsa nsaVar = this.a;
        tqa tqaVar = nsaVar.W;
        if (tqaVar != null) {
            ow1 ow1Var = tqaVar.a;
            t7 t7Var = ow1Var.k0;
            if (t7Var != null) {
                ow1Var.I3 = obj;
                t7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && nsaVar.Z0 == null) {
                ow1 ow1Var2 = tqaVar.a;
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
        nsaVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && nsaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        nsaVar.X0 = z;
        nsaVar.post(new wea(this, (byte) 8));
        int i = nsaVar.n0[0].F;
        if (i == 1) {
            ira iraVar = nsaVar.j0;
            if (iraVar != null) {
                iraVar.G(obj, true);
            }
        } else if (i == 3) {
            ira iraVar2 = nsaVar.l0;
            if (iraVar2 != null) {
                iraVar2.G(obj, true);
            }
        } else if (i == 4) {
            ira iraVar3 = nsaVar.k0;
            if (iraVar3 != null) {
                iraVar3.G(obj, true);
            }
        } else if (i == 7) {
            era eraVar = nsaVar.m0;
            if (eraVar != null) {
                eraVar.F(obj, true);
            }
        } else if (i == 11 && (zraVar = nsaVar.V) != null) {
            zraVar.E(nsaVar.Z0, obj);
        }
    }
}
