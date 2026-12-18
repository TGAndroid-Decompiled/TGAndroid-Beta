package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qya extends p7 {
    public final m0b a;

    public qya(m0b m0bVar) {
        this.a = m0bVar;
    }

    @Override
    public final void g() {
        t7 t7Var = this.a.e0;
        t7Var.setTranslationX(((View) t7Var.getParent()).getMeasuredWidth() - t7Var.getRight());
    }

    @Override
    public final void h() {
        m0b m0bVar = this.a;
        fya fyaVar = m0bVar.A0;
        ImageView imageView = m0bVar.i0;
        m0bVar.M0 = false;
        m0bVar.N0 = null;
        t7 t7Var = m0bVar.d0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        if (imageView != null && m0bVar.U(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (fyaVar != null) {
            fyaVar.d.P(new l72((byte) 2));
            fyaVar.h = 0L;
            fyaVar.g(false);
        }
        rya ryaVar = m0bVar.M;
        if (ryaVar != null) {
            hx1 hx1Var = ryaVar.a;
            qw1 qw1Var = hx1Var.zd;
            if (qw1Var != null) {
                qw1Var.h();
            }
            hx1Var.K3 = false;
            hx1Var.u0 = false;
            hx1Var.Vc(false);
            hx1Var.yd();
        }
        m0bVar.L0 = false;
        m0bVar.setSearchItemVisibility(0);
        m0bVar.U.G(null, true);
        m0bVar.W.G(null, true);
        m0bVar.V.G(null, true);
        m0bVar.a0.F(null, true);
        yza yzaVar = m0bVar.L;
        if (yzaVar != null) {
            yzaVar.E(null, null);
        }
        m0bVar.W0(false);
        ei9 ei9Var = m0bVar.j0;
        if (ei9Var != null) {
            ei9Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(i83.h).start();
        }
        if (m0bVar.q0) {
            m0bVar.q0 = false;
        } else {
            m0bVar.C1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        m0b m0bVar = this.a;
        m0bVar.M0 = true;
        fya fyaVar = m0bVar.A0;
        if (fyaVar != null) {
            if ((m0bVar.getSelectedTab() == 11 || m0bVar.getSelectedTab() == 12) && fyaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            fyaVar.g(z);
        }
        ImageView imageView = m0bVar.i0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        t7 t7Var = m0bVar.d0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        m0bVar.setSearchItemVisibility(8);
        m0bVar.W0(true);
        ei9 ei9Var = m0bVar.j0;
        if (ei9Var != null) {
            ei9Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(i83.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        rya ryaVar = this.a.M;
        if (ryaVar != null) {
            ryaVar.a.P7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        yza yzaVar;
        String obj = editTextBoldCursor.getText().toString();
        m0b m0bVar = this.a;
        rya ryaVar = m0bVar.M;
        if (ryaVar != null) {
            hx1 hx1Var = ryaVar.a;
            t7 t7Var = hx1Var.n0;
            if (t7Var != null) {
                hx1Var.L3 = obj;
                t7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && m0bVar.N0 == null) {
                hx1 hx1Var2 = ryaVar.a;
                qw1 qw1Var = hx1Var2.zd;
                if (qw1Var != null) {
                    qw1Var.h();
                }
                hx1Var2.K3 = false;
                hx1Var2.u0 = false;
                hx1Var2.Vc(false);
                hx1Var2.yd();
            }
        }
        m0bVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && m0bVar.N0 == null) {
            z = false;
        } else {
            z = true;
        }
        m0bVar.L0 = z;
        m0bVar.post(new cla(this, (byte) 13));
        int i = m0bVar.b0[0].y;
        if (i == 1) {
            iza izaVar = m0bVar.U;
            if (izaVar != null) {
                izaVar.G(obj, true);
            }
        } else if (i == 3) {
            iza izaVar2 = m0bVar.W;
            if (izaVar2 != null) {
                izaVar2.G(obj, true);
            }
        } else if (i == 4) {
            iza izaVar3 = m0bVar.V;
            if (izaVar3 != null) {
                izaVar3.G(obj, true);
            }
        } else if (i == 7) {
            fza fzaVar = m0bVar.a0;
            if (fzaVar != null) {
                fzaVar.F(obj, true);
            }
        } else if (i == 11 && (yzaVar = m0bVar.L) != null) {
            yzaVar.E(m0bVar.N0, obj);
        }
    }
}
