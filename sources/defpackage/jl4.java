package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class jl4 extends ag9 {
    public final ul4 a;

    public jl4(ul4 ul4Var) {
        this.a = ul4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            nm.x1(this.a.O.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xa7 xa7Var;
        ul4 ul4Var = this.a;
        ml4 ml4Var = ul4Var.q0;
        tb6 tb6Var = ul4Var.n0;
        fo0 fo0Var = ul4Var.a;
        zk4 zk4Var = ul4Var.r0;
        if (recyclerView.getAdapter() != null && ul4Var.d != null) {
            int K0 = tb6Var.K0();
            int M0 = tb6Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!ul4Var.Q && abs > 0 && M0 >= b - 10 && !ul4Var.R) {
                nm.h3(new zk4(this, (byte) 2));
            }
            if (ul4Var.d == ul4Var.b0) {
                if (i2 != 0 && !ul4Var.f.isEmpty() && TextUtils.isEmpty(ul4Var.U)) {
                    nm.r(zk4Var);
                    nm.i3(zk4Var, 1650L);
                    fo0Var.a(true, true);
                }
                kg9 N = recyclerView.N(K0);
                if (N != null && N.f == 0) {
                    View view = N.a;
                    if (view instanceof yqa) {
                        yqa yqaVar = (yqa) view;
                        if (yqaVar.e <= 0) {
                            xa7Var = null;
                        } else {
                            xa7Var = yqaVar.b[0];
                        }
                        if (xa7Var != null) {
                            int i3 = xa7Var.k.date;
                            ml4Var.getClass();
                            String u = ki6.u(i3, false);
                            if (!TextUtils.equals(ml4Var.c, u)) {
                                ml4Var.c = u;
                                ml4Var.a.t(u, true, true);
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
            View pinnedHeader = ul4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof id5) {
                id5 id5Var = (id5) pinnedHeader;
                CharSequence text = id5Var.getText();
                if (!TextUtils.isEmpty(text) && id5Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(ml4Var.c, charSequence)) {
                        ml4Var.c = charSequence;
                        ml4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        nm.r(zk4Var);
                        nm.i3(zk4Var, 1650L);
                        fo0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            nm.r(zk4Var);
            fo0Var.a(false, true);
        }
    }
}
