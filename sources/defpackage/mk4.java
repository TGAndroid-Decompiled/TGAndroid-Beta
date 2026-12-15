package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class mk4 extends ug9 {
    public final yk4 a;

    public mk4(yk4 yk4Var) {
        this.a = yk4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            bm.w1(this.a.L.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ab7 ab7Var;
        yk4 yk4Var = this.a;
        pk4 pk4Var = yk4Var.n0;
        nb6 nb6Var = yk4Var.k0;
        on0 on0Var = yk4Var.a;
        vy3 vy3Var = yk4Var.o0;
        if (recyclerView.getAdapter() != null && yk4Var.d != null) {
            int K0 = nb6Var.K0();
            int M0 = nb6Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!yk4Var.N && abs > 0 && M0 >= b - 10 && !yk4Var.O) {
                bm.f3(new vy3(this, (byte) 27));
            }
            if (yk4Var.d == yk4Var.V) {
                if (i2 != 0 && !yk4Var.f.isEmpty() && TextUtils.isEmpty(yk4Var.R)) {
                    bm.r(vy3Var);
                    bm.g3(vy3Var, 1650L);
                    on0Var.a(true, true);
                }
                eh9 M = recyclerView.M(K0);
                if (M != null && M.f == 0) {
                    View view = M.a;
                    if (view instanceof usa) {
                        usa usaVar = (usa) view;
                        if (usaVar.e <= 0) {
                            ab7Var = null;
                        } else {
                            ab7Var = usaVar.b[0];
                        }
                        if (ab7Var != null) {
                            int i3 = ab7Var.k.date;
                            pk4Var.getClass();
                            String u = hi6.u(i3, false);
                            if (!TextUtils.equals(pk4Var.c, u)) {
                                pk4Var.c = u;
                                pk4Var.a.t(u, true, true);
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
            View pinnedHeader = yk4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof ub5) {
                ub5 ub5Var = (ub5) pinnedHeader;
                CharSequence text = ub5Var.getText();
                if (!TextUtils.isEmpty(text) && ub5Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(pk4Var.c, charSequence)) {
                        pk4Var.c = charSequence;
                        pk4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        bm.r(vy3Var);
                        bm.g3(vy3Var, 1650L);
                        on0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            bm.r(vy3Var);
            on0Var.a(false, true);
        }
    }
}
