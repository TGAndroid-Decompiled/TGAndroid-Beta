package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class eka extends n7 {
    public final zla a;

    public eka(zla zlaVar) {
        this.a = zlaVar;
    }

    @Override
    public final void g() {
        r7 r7Var = this.a.q0;
        r7Var.setTranslationX(((View) r7Var.getParent()).getMeasuredWidth() - r7Var.getRight());
    }

    @Override
    public final void h() {
        zla zlaVar = this.a;
        tja tjaVar = zlaVar.M0;
        ImageView imageView = zlaVar.u0;
        zlaVar.Y0 = false;
        zlaVar.Z0 = null;
        r7 r7Var = zlaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(0);
        }
        if (imageView != null && zlaVar.U(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (tjaVar != null) {
            tjaVar.d.N(new u52((byte) 2));
            tjaVar.h = 0L;
            tjaVar.g(false);
        }
        hka hkaVar = zlaVar.W;
        if (hkaVar != null) {
            gw1 gw1Var = hkaVar.a;
            qv1 qv1Var = gw1Var.md;
            if (qv1Var != null) {
                qv1Var.h();
            }
            gw1Var.H3 = false;
            gw1Var.r0 = false;
            gw1Var.Qc(false);
            gw1Var.rd();
        }
        zlaVar.X0 = false;
        zlaVar.setSearchItemVisibility(0);
        zlaVar.j0.G(null, true);
        zlaVar.l0.G(null, true);
        zlaVar.k0.G(null, true);
        zlaVar.m0.F(null, true);
        lla llaVar = zlaVar.V;
        if (llaVar != null) {
            llaVar.E(null, null);
        }
        zlaVar.R0(false);
        t49 t49Var = zlaVar.v0;
        if (t49Var != null) {
            t49Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(r53.h).start();
        }
        if (zlaVar.C0) {
            zlaVar.C0 = false;
        } else {
            zlaVar.z1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        zla zlaVar = this.a;
        zlaVar.Y0 = true;
        tja tjaVar = zlaVar.M0;
        if (tjaVar != null) {
            if ((zlaVar.getSelectedTab() == 11 || zlaVar.getSelectedTab() == 12) && tjaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            tjaVar.g(z);
        }
        ImageView imageView = zlaVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        r7 r7Var = zlaVar.p0;
        if (r7Var != null) {
            r7Var.setVisibility(8);
        }
        zlaVar.setSearchItemVisibility(8);
        zlaVar.R0(true);
        t49 t49Var = zlaVar.v0;
        if (t49Var != null) {
            t49Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(r53.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        hka hkaVar = this.a.W;
        if (hkaVar != null) {
            hkaVar.a.M7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        lla llaVar;
        String obj = editTextBoldCursor.getText().toString();
        zla zlaVar = this.a;
        hka hkaVar = zlaVar.W;
        if (hkaVar != null) {
            gw1 gw1Var = hkaVar.a;
            r7 r7Var = gw1Var.k0;
            if (r7Var != null) {
                gw1Var.I3 = obj;
                r7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && zlaVar.Z0 == null) {
                gw1 gw1Var2 = hkaVar.a;
                qv1 qv1Var = gw1Var2.md;
                if (qv1Var != null) {
                    qv1Var.h();
                }
                gw1Var2.H3 = false;
                gw1Var2.r0 = false;
                gw1Var2.Qc(false);
                gw1Var2.rd();
            }
        }
        zlaVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && zlaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        zlaVar.X0 = z;
        zlaVar.post(new xy9(this, (byte) 24));
        int i = zlaVar.n0[0].F;
        if (i == 1) {
            wka wkaVar = zlaVar.j0;
            if (wkaVar != null) {
                wkaVar.G(obj, true);
            }
        } else if (i == 3) {
            wka wkaVar2 = zlaVar.l0;
            if (wkaVar2 != null) {
                wkaVar2.G(obj, true);
            }
        } else if (i == 4) {
            wka wkaVar3 = zlaVar.k0;
            if (wkaVar3 != null) {
                wkaVar3.G(obj, true);
            }
        } else if (i == 7) {
            ska skaVar = zlaVar.m0;
            if (skaVar != null) {
                skaVar.F(obj, true);
            }
        } else if (i == 11 && (llaVar = zlaVar.V) != null) {
            llaVar.E(zlaVar.Z0, obj);
        }
    }
}
