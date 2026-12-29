package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class kl4 extends sh9 {
    public final vl4 a;

    public kl4(vl4 vl4Var) {
        this.a = vl4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            nm.x1(this.a.O.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dc7 dc7Var;
        vl4 vl4Var = this.a;
        nl4 nl4Var = vl4Var.q0;
        xb6 xb6Var = vl4Var.n0;
        fo0 fo0Var = vl4Var.a;
        al4 al4Var = vl4Var.r0;
        if (recyclerView.getAdapter() != null && vl4Var.d != null) {
            int K0 = xb6Var.K0();
            int M0 = xb6Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!vl4Var.Q && abs > 0 && M0 >= b - 10 && !vl4Var.R) {
                nm.h3(new al4(this, (byte) 2));
            }
            if (vl4Var.d == vl4Var.b0) {
                if (i2 != 0 && !vl4Var.f.isEmpty() && TextUtils.isEmpty(vl4Var.U)) {
                    nm.r(al4Var);
                    nm.i3(al4Var, 1650L);
                    fo0Var.a(true, true);
                }
                ci9 N = recyclerView.N(K0);
                if (N != null && N.f == 0) {
                    View view = N.a;
                    if (view instanceof rsa) {
                        rsa rsaVar = (rsa) view;
                        if (rsaVar.e <= 0) {
                            dc7Var = null;
                        } else {
                            dc7Var = rsaVar.b[0];
                        }
                        if (dc7Var != null) {
                            int i3 = dc7Var.k.date;
                            nl4Var.getClass();
                            String u = fj6.u(i3, false);
                            if (!TextUtils.equals(nl4Var.c, u)) {
                                nl4Var.c = u;
                                nl4Var.a.t(u, true, true);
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
            View pinnedHeader = vl4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof kd5) {
                kd5 kd5Var = (kd5) pinnedHeader;
                CharSequence text = kd5Var.getText();
                if (!TextUtils.isEmpty(text) && kd5Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(nl4Var.c, charSequence)) {
                        nl4Var.c = charSequence;
                        nl4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        nm.r(al4Var);
                        nm.i3(al4Var, 1650L);
                        fo0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            nm.r(al4Var);
            fo0Var.a(false, true);
        }
    }
}
