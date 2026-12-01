package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ni4 extends pc9 {
    public final zi4 a;

    public ni4(zi4 zi4Var) {
        this.a = zi4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            gl.u1(this.a.L.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        z77 z77Var;
        zi4 zi4Var = this.a;
        qi4 qi4Var = zi4Var.n0;
        a86 a86Var = zi4Var.k0;
        qm0 qm0Var = zi4Var.a;
        zw3 zw3Var = zi4Var.o0;
        if (recyclerView.getAdapter() != null && zi4Var.d != null) {
            int K0 = a86Var.K0();
            int M0 = a86Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!zi4Var.N && abs > 0 && M0 >= b - 10 && !zi4Var.O) {
                gl.d3(new zw3(this, (byte) 27));
            }
            if (zi4Var.d == zi4Var.V) {
                if (i2 != 0 && !zi4Var.f.isEmpty() && TextUtils.isEmpty(zi4Var.R)) {
                    gl.r(zw3Var);
                    gl.e3(zw3Var, 1650L);
                    qm0Var.a(true, true);
                }
                zc9 L = recyclerView.L(K0);
                if (L != null && L.f == 0) {
                    View view = L.a;
                    if (view instanceof koa) {
                        koa koaVar = (koa) view;
                        if (koaVar.e <= 0) {
                            z77Var = null;
                        } else {
                            z77Var = koaVar.b[0];
                        }
                        if (z77Var != null) {
                            int i3 = z77Var.k.date;
                            qi4Var.getClass();
                            String u = ue6.u(i3, false);
                            if (!TextUtils.equals(qi4Var.c, u)) {
                                qi4Var.c = u;
                                qi4Var.a.t(u, true, true);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            View pinnedHeader = zi4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof m85) {
                m85 m85Var = (m85) pinnedHeader;
                CharSequence text = m85Var.getText();
                if (!TextUtils.isEmpty(text) && m85Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(qi4Var.c, charSequence)) {
                        qi4Var.c = charSequence;
                        qi4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        gl.r(zw3Var);
                        gl.e3(zw3Var, 1650L);
                        qm0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            gl.r(zw3Var);
            qm0Var.a(false, true);
        }
    }
}
