package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class cp4 extends fp9 {
    public final op4 a;

    public cp4(op4 op4Var) {
        this.a = op4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            an.x1(this.a.O.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vh7 vh7Var;
        op4 op4Var = this.a;
        fp4 fp4Var = op4Var.q0;
        xh6 xh6Var = op4Var.n0;
        bp0 bp0Var = op4Var.a;
        g24 g24Var = op4Var.r0;
        if (recyclerView.getAdapter() != null && op4Var.d != null) {
            int K0 = xh6Var.K0();
            int M0 = xh6Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!op4Var.Q && abs > 0 && M0 >= b - 10 && !op4Var.R) {
                an.h3(new bp4(this, (byte) 0));
            }
            if (op4Var.d == op4Var.b0) {
                if (i2 != 0 && !op4Var.f.isEmpty() && TextUtils.isEmpty(op4Var.U)) {
                    an.r(g24Var);
                    an.i3(g24Var, 1650L);
                    bp0Var.a(true, true);
                }
                pp9 N = recyclerView.N(K0);
                if (N != null && N.f == 0) {
                    View view = N.a;
                    if (view instanceof w1b) {
                        w1b w1bVar = (w1b) view;
                        if (w1bVar.e <= 0) {
                            vh7Var = null;
                        } else {
                            vh7Var = w1bVar.b[0];
                        }
                        if (vh7Var != null) {
                            int i3 = vh7Var.k.date;
                            fp4Var.getClass();
                            String u = qo6.u(i3, false);
                            if (!TextUtils.equals(fp4Var.c, u)) {
                                fp4Var.c = u;
                                fp4Var.a.t(u, true, true);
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
            View pinnedHeader = op4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof mh5) {
                mh5 mh5Var = (mh5) pinnedHeader;
                CharSequence text = mh5Var.getText();
                if (!TextUtils.isEmpty(text) && mh5Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(fp4Var.c, charSequence)) {
                        fp4Var.c = charSequence;
                        fp4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        an.r(g24Var);
                        an.i3(g24Var, 1650L);
                        bp0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            an.r(g24Var);
            bp0Var.a(false, true);
        }
    }
}
