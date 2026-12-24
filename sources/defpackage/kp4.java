package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class kp4 extends lp9 {
    public final xp4 a;

    public kp4(xp4 xp4Var) {
        this.a = xp4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            cn.x1(this.a.O.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        fi7 fi7Var;
        xp4 xp4Var = this.a;
        np4 np4Var = xp4Var.q0;
        di6 di6Var = xp4Var.n0;
        fp0 fp0Var = xp4Var.a;
        dp4 dp4Var = xp4Var.r0;
        if (recyclerView.getAdapter() != null && xp4Var.d != null) {
            int K0 = di6Var.K0();
            int M0 = di6Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!xp4Var.Q && abs > 0 && M0 >= b - 10 && !xp4Var.R) {
                cn.g3(new dp4(this, (byte) 1));
            }
            if (xp4Var.d == xp4Var.b0) {
                if (i2 != 0 && !xp4Var.f.isEmpty() && TextUtils.isEmpty(xp4Var.U)) {
                    cn.r(dp4Var);
                    cn.h3(dp4Var, 1650L);
                    fp0Var.a(true, true);
                }
                vp9 N = recyclerView.N(K0);
                if (N != null && N.f == 0) {
                    View view = N.a;
                    if (view instanceof e2b) {
                        e2b e2bVar = (e2b) view;
                        if (e2bVar.e <= 0) {
                            fi7Var = null;
                        } else {
                            fi7Var = e2bVar.b[0];
                        }
                        if (fi7Var != null) {
                            int i3 = fi7Var.k.date;
                            np4Var.getClass();
                            String u = xo6.u(i3, false);
                            if (!TextUtils.equals(np4Var.c, u)) {
                                np4Var.c = u;
                                np4Var.a.t(u, true, true);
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
            View pinnedHeader = xp4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof vh5) {
                vh5 vh5Var = (vh5) pinnedHeader;
                CharSequence text = vh5Var.getText();
                if (!TextUtils.isEmpty(text) && vh5Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(np4Var.c, charSequence)) {
                        np4Var.c = charSequence;
                        np4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        cn.r(dp4Var);
                        cn.h3(dp4Var, 1650L);
                        fp0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            cn.r(dp4Var);
            fp0Var.a(false, true);
        }
    }
}
