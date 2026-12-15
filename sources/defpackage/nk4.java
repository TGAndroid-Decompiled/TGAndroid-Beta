package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class nk4 extends xg9 {
    public final zk4 a;

    public nk4(zk4 zk4Var) {
        this.a = zk4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            bm.w1(this.a.L.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        db7 db7Var;
        zk4 zk4Var = this.a;
        qk4 qk4Var = zk4Var.n0;
        qb6 qb6Var = zk4Var.k0;
        on0 on0Var = zk4Var.a;
        wy3 wy3Var = zk4Var.o0;
        if (recyclerView.getAdapter() != null && zk4Var.d != null) {
            int K0 = qb6Var.K0();
            int M0 = qb6Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!zk4Var.N && abs > 0 && M0 >= b - 10 && !zk4Var.O) {
                bm.f3(new wy3(this, (byte) 27));
            }
            if (zk4Var.d == zk4Var.V) {
                if (i2 != 0 && !zk4Var.f.isEmpty() && TextUtils.isEmpty(zk4Var.R)) {
                    bm.r(wy3Var);
                    bm.g3(wy3Var, 1650L);
                    on0Var.a(true, true);
                }
                hh9 M = recyclerView.M(K0);
                if (M != null && M.f == 0) {
                    View view = M.a;
                    if (view instanceof xsa) {
                        xsa xsaVar = (xsa) view;
                        if (xsaVar.e <= 0) {
                            db7Var = null;
                        } else {
                            db7Var = xsaVar.b[0];
                        }
                        if (db7Var != null) {
                            int i3 = db7Var.k.date;
                            qk4Var.getClass();
                            String u = ki6.u(i3, false);
                            if (!TextUtils.equals(qk4Var.c, u)) {
                                qk4Var.c = u;
                                qk4Var.a.t(u, true, true);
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
            View pinnedHeader = zk4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof yb5) {
                yb5 yb5Var = (yb5) pinnedHeader;
                CharSequence text = yb5Var.getText();
                if (!TextUtils.isEmpty(text) && yb5Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(qk4Var.c, charSequence)) {
                        qk4Var.c = charSequence;
                        qk4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        bm.r(wy3Var);
                        bm.g3(wy3Var, 1650L);
                        on0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            bm.r(wy3Var);
            on0Var.a(false, true);
        }
    }
}
