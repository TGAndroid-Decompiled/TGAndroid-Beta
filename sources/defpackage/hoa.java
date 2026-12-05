package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hoa extends o7 {
    public final bqa a;

    public hoa(bqa bqaVar) {
        this.a = bqaVar;
    }

    @Override
    public final void g() {
        s7 s7Var = this.a.q0;
        s7Var.setTranslationX(((View) s7Var.getParent()).getMeasuredWidth() - s7Var.getRight());
    }

    @Override
    public final void h() {
        bqa bqaVar = this.a;
        wna wnaVar = bqaVar.M0;
        ImageView imageView = bqaVar.u0;
        bqaVar.Y0 = false;
        bqaVar.Z0 = null;
        s7 s7Var = bqaVar.p0;
        if (s7Var != null) {
            s7Var.setVisibility(0);
        }
        if (imageView != null && bqaVar.W(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (wnaVar != null) {
            wnaVar.d.N(new d62((byte) 2));
            wnaVar.h = 0L;
            wnaVar.g(false);
        }
        koa koaVar = bqaVar.W;
        if (koaVar != null) {
            iw1 iw1Var = koaVar.a;
            sv1 sv1Var = iw1Var.sd;
            if (sv1Var != null) {
                sv1Var.h();
            }
            iw1Var.H3 = false;
            iw1Var.r0 = false;
            iw1Var.Pc(false);
            iw1Var.rd();
        }
        bqaVar.X0 = false;
        bqaVar.setSearchItemVisibility(0);
        bqaVar.j0.G(null, true);
        bqaVar.l0.G(null, true);
        bqaVar.k0.G(null, true);
        bqaVar.m0.F(null, true);
        npa npaVar = bqaVar.V;
        if (npaVar != null) {
            npaVar.E(null, null);
        }
        bqaVar.V0(false);
        x89 x89Var = bqaVar.v0;
        if (x89Var != null) {
            x89Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(j63.h).start();
        }
        if (bqaVar.C0) {
            bqaVar.C0 = false;
        } else {
            bqaVar.E1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        bqa bqaVar = this.a;
        bqaVar.Y0 = true;
        wna wnaVar = bqaVar.M0;
        if (wnaVar != null) {
            if ((bqaVar.getSelectedTab() == 11 || bqaVar.getSelectedTab() == 12) && wnaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            wnaVar.g(z);
        }
        ImageView imageView = bqaVar.u0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        s7 s7Var = bqaVar.p0;
        if (s7Var != null) {
            s7Var.setVisibility(8);
        }
        bqaVar.setSearchItemVisibility(8);
        bqaVar.V0(true);
        x89 x89Var = bqaVar.v0;
        if (x89Var != null) {
            x89Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(j63.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        koa koaVar = this.a.W;
        if (koaVar != null) {
            koaVar.a.L7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        npa npaVar;
        String obj = editTextBoldCursor.getText().toString();
        bqa bqaVar = this.a;
        koa koaVar = bqaVar.W;
        if (koaVar != null) {
            iw1 iw1Var = koaVar.a;
            s7 s7Var = iw1Var.k0;
            if (s7Var != null) {
                iw1Var.I3 = obj;
                s7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && bqaVar.Z0 == null) {
                iw1 iw1Var2 = koaVar.a;
                sv1 sv1Var = iw1Var2.sd;
                if (sv1Var != null) {
                    sv1Var.h();
                }
                iw1Var2.H3 = false;
                iw1Var2.r0 = false;
                iw1Var2.Pc(false);
                iw1Var2.rd();
            }
        }
        bqaVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && bqaVar.Z0 == null) {
            z = false;
        } else {
            z = true;
        }
        bqaVar.X0 = z;
        bqaVar.post(new yma(this, (byte) 1));
        int i = bqaVar.n0[0].F;
        if (i == 1) {
            yoa yoaVar = bqaVar.j0;
            if (yoaVar != null) {
                yoaVar.G(obj, true);
            }
        } else if (i == 3) {
            yoa yoaVar2 = bqaVar.l0;
            if (yoaVar2 != null) {
                yoaVar2.G(obj, true);
            }
        } else if (i == 4) {
            yoa yoaVar3 = bqaVar.k0;
            if (yoaVar3 != null) {
                yoaVar3.G(obj, true);
            }
        } else if (i == 7) {
            voa voaVar = bqaVar.m0;
            if (voaVar != null) {
                voaVar.F(obj, true);
            }
        } else if (i == 11 && (npaVar = bqaVar.V) != null) {
            npaVar.E(bqaVar.Z0, obj);
        }
    }
}
