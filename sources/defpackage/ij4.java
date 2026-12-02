package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ij4 extends fd9 {
    public final uj4 a;

    public ij4(uj4 uj4Var) {
        this.a = uj4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            ol.u1(this.a.L.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        t87 t87Var;
        uj4 uj4Var = this.a;
        lj4 lj4Var = uj4Var.n0;
        v86 v86Var = uj4Var.k0;
        cn0 cn0Var = uj4Var.a;
        xx3 xx3Var = uj4Var.o0;
        if (recyclerView.getAdapter() != null && uj4Var.d != null) {
            int K0 = v86Var.K0();
            int M0 = v86Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!uj4Var.N && abs > 0 && M0 >= b - 10 && !uj4Var.O) {
                ol.d3(new xx3(this, (byte) 26));
            }
            if (uj4Var.d == uj4Var.V) {
                if (i2 != 0 && !uj4Var.f.isEmpty() && TextUtils.isEmpty(uj4Var.R)) {
                    ol.r(xx3Var);
                    ol.e3(xx3Var, 1650L);
                    cn0Var.a(true, true);
                }
                pd9 L = recyclerView.L(K0);
                if (L != null && L.f == 0) {
                    View view = L.a;
                    if (view instanceof zoa) {
                        zoa zoaVar = (zoa) view;
                        if (zoaVar.e <= 0) {
                            t87Var = null;
                        } else {
                            t87Var = zoaVar.b[0];
                        }
                        if (t87Var != null) {
                            int i3 = t87Var.k.date;
                            lj4Var.getClass();
                            String u = pf6.u(i3, false);
                            if (!TextUtils.equals(lj4Var.c, u)) {
                                lj4Var.c = u;
                                lj4Var.a.t(u, true, true);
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
            View pinnedHeader = uj4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof h95) {
                h95 h95Var = (h95) pinnedHeader;
                CharSequence text = h95Var.getText();
                if (!TextUtils.isEmpty(text) && h95Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(lj4Var.c, charSequence)) {
                        lj4Var.c = charSequence;
                        lj4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        ol.r(xx3Var);
                        ol.e3(xx3Var, 1650L);
                        cn0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            ol.r(xx3Var);
            cn0Var.a(false, true);
        }
    }
}
