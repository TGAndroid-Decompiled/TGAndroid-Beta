package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class sj4 extends ke9 {
    public final ek4 a;

    public sj4(ek4 ek4Var) {
        this.a = ek4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            pl.v1(this.a.L.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        e97 e97Var;
        ek4 ek4Var = this.a;
        vj4 vj4Var = ek4Var.n0;
        g96 g96Var = ek4Var.k0;
        dn0 dn0Var = ek4Var.a;
        zx3 zx3Var = ek4Var.o0;
        if (recyclerView.getAdapter() != null && ek4Var.d != null) {
            int K0 = g96Var.K0();
            int M0 = g96Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!ek4Var.N && abs > 0 && M0 >= b - 10 && !ek4Var.O) {
                pl.e3(new zx3(this, (byte) 27));
            }
            if (ek4Var.d == ek4Var.V) {
                if (i2 != 0 && !ek4Var.f.isEmpty() && TextUtils.isEmpty(ek4Var.R)) {
                    pl.r(zx3Var);
                    pl.f3(zx3Var, 1650L);
                    dn0Var.a(true, true);
                }
                ue9 L = recyclerView.L(K0);
                if (L != null && L.f == 0) {
                    View view = L.a;
                    if (view instanceof gqa) {
                        gqa gqaVar = (gqa) view;
                        if (gqaVar.e <= 0) {
                            e97Var = null;
                        } else {
                            e97Var = gqaVar.b[0];
                        }
                        if (e97Var != null) {
                            int i3 = e97Var.k.date;
                            vj4Var.getClass();
                            String u = ag6.u(i3, false);
                            if (!TextUtils.equals(vj4Var.c, u)) {
                                vj4Var.c = u;
                                vj4Var.a.t(u, true, true);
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
            View pinnedHeader = ek4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof q95) {
                q95 q95Var = (q95) pinnedHeader;
                CharSequence text = q95Var.getText();
                if (!TextUtils.isEmpty(text) && q95Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(vj4Var.c, charSequence)) {
                        vj4Var.c = charSequence;
                        vj4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        pl.r(zx3Var);
                        pl.f3(zx3Var, 1650L);
                        dn0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            pl.r(zx3Var);
            dn0Var.a(false, true);
        }
    }
}
