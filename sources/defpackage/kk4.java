package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class kk4 extends rg9 {
    public final wk4 a;

    public kk4(wk4 wk4Var) {
        this.a = wk4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            bm.w1(this.a.L.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xa7 xa7Var;
        wk4 wk4Var = this.a;
        nk4 nk4Var = wk4Var.n0;
        lb6 lb6Var = wk4Var.k0;
        on0 on0Var = wk4Var.a;
        ty3 ty3Var = wk4Var.o0;
        if (recyclerView.getAdapter() != null && wk4Var.d != null) {
            int K0 = lb6Var.K0();
            int M0 = lb6Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!wk4Var.N && abs > 0 && M0 >= b - 10 && !wk4Var.O) {
                bm.f3(new ty3(this, (byte) 27));
            }
            if (wk4Var.d == wk4Var.V) {
                if (i2 != 0 && !wk4Var.f.isEmpty() && TextUtils.isEmpty(wk4Var.R)) {
                    bm.r(ty3Var);
                    bm.g3(ty3Var, 1650L);
                    on0Var.a(true, true);
                }
                bh9 M = recyclerView.M(K0);
                if (M != null && M.f == 0) {
                    View view = M.a;
                    if (view instanceof rsa) {
                        rsa rsaVar = (rsa) view;
                        if (rsaVar.e <= 0) {
                            xa7Var = null;
                        } else {
                            xa7Var = rsaVar.b[0];
                        }
                        if (xa7Var != null) {
                            int i3 = xa7Var.k.date;
                            nk4Var.getClass();
                            String u = fi6.u(i3, false);
                            if (!TextUtils.equals(nk4Var.c, u)) {
                                nk4Var.c = u;
                                nk4Var.a.t(u, true, true);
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
            View pinnedHeader = wk4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof sb5) {
                sb5 sb5Var = (sb5) pinnedHeader;
                CharSequence text = sb5Var.getText();
                if (!TextUtils.isEmpty(text) && sb5Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(nk4Var.c, charSequence)) {
                        nk4Var.c = charSequence;
                        nk4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        bm.r(ty3Var);
                        bm.g3(ty3Var, 1650L);
                        on0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            bm.r(ty3Var);
            on0Var.a(false, true);
        }
    }
}
