package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class uj4 extends ue9 {
    public final gk4 a;

    public uj4(gk4 gk4Var) {
        this.a = gk4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            ul.v1(this.a.L.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        k97 k97Var;
        gk4 gk4Var = this.a;
        xj4 xj4Var = gk4Var.n0;
        l96 l96Var = gk4Var.k0;
        in0 in0Var = gk4Var.a;
        dy3 dy3Var = gk4Var.o0;
        if (recyclerView.getAdapter() != null && gk4Var.d != null) {
            int K0 = l96Var.K0();
            int M0 = l96Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!gk4Var.N && abs > 0 && M0 >= b - 10 && !gk4Var.O) {
                ul.e3(new dy3(this, (byte) 27));
            }
            if (gk4Var.d == gk4Var.V) {
                if (i2 != 0 && !gk4Var.f.isEmpty() && TextUtils.isEmpty(gk4Var.R)) {
                    ul.r(dy3Var);
                    ul.f3(dy3Var, 1650L);
                    in0Var.a(true, true);
                }
                ef9 L = recyclerView.L(K0);
                if (L != null && L.f == 0) {
                    View view = L.a;
                    if (view instanceof tqa) {
                        tqa tqaVar = (tqa) view;
                        if (tqaVar.e <= 0) {
                            k97Var = null;
                        } else {
                            k97Var = tqaVar.b[0];
                        }
                        if (k97Var != null) {
                            int i3 = k97Var.k.date;
                            xj4Var.getClass();
                            String u = fg6.u(i3, false);
                            if (!TextUtils.equals(xj4Var.c, u)) {
                                xj4Var.c = u;
                                xj4Var.a.t(u, true, true);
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
            View pinnedHeader = gk4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof w95) {
                w95 w95Var = (w95) pinnedHeader;
                CharSequence text = w95Var.getText();
                if (!TextUtils.isEmpty(text) && w95Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(xj4Var.c, charSequence)) {
                        xj4Var.c = charSequence;
                        xj4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        ul.r(dy3Var);
                        ul.f3(dy3Var, 1650L);
                        in0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            ul.r(dy3Var);
            in0Var.a(false, true);
        }
    }
}
