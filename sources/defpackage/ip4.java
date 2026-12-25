package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ip4 extends lo9 {
    public final vp4 a;

    public ip4(vp4 vp4Var) {
        this.a = vp4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            cn.x1(this.a.O.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qh7 qh7Var;
        vp4 vp4Var = this.a;
        lp4 lp4Var = vp4Var.q0;
        bi6 bi6Var = vp4Var.n0;
        ep0 ep0Var = vp4Var.a;
        yo4 yo4Var = vp4Var.r0;
        if (recyclerView.getAdapter() != null && vp4Var.d != null) {
            int K0 = bi6Var.K0();
            int M0 = bi6Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!vp4Var.Q && abs > 0 && M0 >= b - 10 && !vp4Var.R) {
                cn.g3(new yo4(this, (byte) 2));
            }
            if (vp4Var.d == vp4Var.b0) {
                if (i2 != 0 && !vp4Var.f.isEmpty() && TextUtils.isEmpty(vp4Var.U)) {
                    cn.r(yo4Var);
                    cn.h3(yo4Var, 1650L);
                    ep0Var.a(true, true);
                }
                vo9 N = recyclerView.N(K0);
                if (N != null && N.f == 0) {
                    View view = N.a;
                    if (view instanceof e1b) {
                        e1b e1bVar = (e1b) view;
                        if (e1bVar.e <= 0) {
                            qh7Var = null;
                        } else {
                            qh7Var = e1bVar.b[0];
                        }
                        if (qh7Var != null) {
                            int i3 = qh7Var.k.date;
                            lp4Var.getClass();
                            String u = uo6.u(i3, false);
                            if (!TextUtils.equals(lp4Var.c, u)) {
                                lp4Var.c = u;
                                lp4Var.a.t(u, true, true);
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
            View pinnedHeader = vp4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof rh5) {
                rh5 rh5Var = (rh5) pinnedHeader;
                CharSequence text = rh5Var.getText();
                if (!TextUtils.isEmpty(text) && rh5Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(lp4Var.c, charSequence)) {
                        lp4Var.c = charSequence;
                        lp4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        cn.r(yo4Var);
                        cn.h3(yo4Var, 1650L);
                        ep0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            cn.r(yo4Var);
            ep0Var.a(false, true);
        }
    }
}
