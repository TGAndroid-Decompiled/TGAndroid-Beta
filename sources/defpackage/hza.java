package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hza extends p7 {
    public final a1b a;

    public hza(a1b a1bVar) {
        this.a = a1bVar;
    }

    @Override
    public final void g() {
        t7 t7Var = this.a.e0;
        t7Var.setTranslationX(((View) t7Var.getParent()).getMeasuredWidth() - t7Var.getRight());
    }

    @Override
    public final void h() {
        a1b a1bVar = this.a;
        wya wyaVar = a1bVar.A0;
        ImageView imageView = a1bVar.i0;
        a1bVar.M0 = false;
        a1bVar.N0 = null;
        t7 t7Var = a1bVar.d0;
        if (t7Var != null) {
            t7Var.setVisibility(0);
        }
        if (imageView != null && a1bVar.V(0.0f) > 0.5f) {
            imageView.setVisibility(0);
        }
        if (wyaVar != null) {
            wyaVar.d.P(new g82((byte) 2));
            wyaVar.h = 0L;
            wyaVar.g(false);
        }
        iza izaVar = a1bVar.M;
        if (izaVar != null) {
            ey1 ey1Var = izaVar.a;
            nx1 nx1Var = ey1Var.Dd;
            if (nx1Var != null) {
                nx1Var.h();
            }
            ey1Var.L3 = false;
            ey1Var.v0 = false;
            ey1Var.cd(false);
            ey1Var.Fd();
        }
        a1bVar.L0 = false;
        a1bVar.setSearchItemVisibility(0);
        a1bVar.U.G(null, true);
        a1bVar.W.G(null, true);
        a1bVar.V.G(null, true);
        a1bVar.a0.F(null, true);
        m0b m0bVar = a1bVar.L;
        if (m0bVar != null) {
            m0bVar.E(null, null);
        }
        a1bVar.X0(false);
        yi9 yi9Var = a1bVar.j0;
        if (yi9Var != null) {
            yi9Var.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(320L).setInterpolator(k93.h).start();
        }
        if (a1bVar.q0) {
            a1bVar.q0 = false;
        } else {
            a1bVar.D1(false);
        }
    }

    @Override
    public final void i() {
        boolean z;
        a1b a1bVar = this.a;
        a1bVar.M0 = true;
        wya wyaVar = a1bVar.A0;
        if (wyaVar != null) {
            if ((a1bVar.getSelectedTab() == 11 || a1bVar.getSelectedTab() == 12) && wyaVar.a()) {
                z = true;
            } else {
                z = false;
            }
            wyaVar.g(z);
        }
        ImageView imageView = a1bVar.i0;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        t7 t7Var = a1bVar.d0;
        if (t7Var != null) {
            t7Var.setVisibility(8);
        }
        a1bVar.setSearchItemVisibility(8);
        a1bVar.X0(true);
        yi9 yi9Var = a1bVar.j0;
        if (yi9Var != null) {
            yi9Var.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(320L).setInterpolator(k93.h).start();
        }
    }

    @Override
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        iza izaVar = this.a.M;
        if (izaVar != null) {
            izaVar.a.R7();
        }
    }

    @Override
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        boolean z;
        m0b m0bVar;
        String obj = editTextBoldCursor.getText().toString();
        a1b a1bVar = this.a;
        iza izaVar = a1bVar.M;
        if (izaVar != null) {
            ey1 ey1Var = izaVar.a;
            t7 t7Var = ey1Var.o0;
            if (t7Var != null) {
                ey1Var.M3 = obj;
                t7Var.P(obj, false);
            }
            if (TextUtils.isEmpty(obj) && a1bVar.N0 == null) {
                ey1 ey1Var2 = izaVar.a;
                nx1 nx1Var = ey1Var2.Dd;
                if (nx1Var != null) {
                    nx1Var.h();
                }
                ey1Var2.L3 = false;
                ey1Var2.v0 = false;
                ey1Var2.cd(false);
                ey1Var2.Fd();
            }
        }
        a1bVar.setSearchItemVisibility(8);
        if (obj.length() == 0 && a1bVar.N0 == null) {
            z = false;
        } else {
            z = true;
        }
        a1bVar.L0 = z;
        a1bVar.post(new kia(this, (byte) 19));
        int i = a1bVar.b0[0].y;
        if (i == 1) {
            xza xzaVar = a1bVar.U;
            if (xzaVar != null) {
                xzaVar.G(obj, true);
            }
        } else if (i == 3) {
            xza xzaVar2 = a1bVar.W;
            if (xzaVar2 != null) {
                xzaVar2.G(obj, true);
            }
        } else if (i == 4) {
            xza xzaVar3 = a1bVar.V;
            if (xzaVar3 != null) {
                xzaVar3.G(obj, true);
            }
        } else if (i == 7) {
            uza uzaVar = a1bVar.a0;
            if (uzaVar != null) {
                uzaVar.F(obj, true);
            }
        } else if (i == 11 && (m0bVar = a1bVar.L) != null) {
            m0bVar.E(a1bVar.N0, obj);
        }
    }
}
