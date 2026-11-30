package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ph4 extends kb9 {
    public final ci4 a;

    public ph4(ci4 ci4Var) {
        this.a = ci4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            hl.u1(this.a.L.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a77 a77Var;
        ci4 ci4Var = this.a;
        sh4 sh4Var = ci4Var.n0;
        e76 e76Var = ci4Var.k0;
        fm0 fm0Var = ci4Var.a;
        xw3 xw3Var = ci4Var.o0;
        if (recyclerView.getAdapter() != null && ci4Var.d != null) {
            int K0 = e76Var.K0();
            int M0 = e76Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!ci4Var.N && abs > 0 && M0 >= b - 10 && !ci4Var.O) {
                hl.d3(new xw3(this, (byte) 24));
            }
            if (ci4Var.d == ci4Var.V) {
                if (i2 != 0 && !ci4Var.f.isEmpty() && TextUtils.isEmpty(ci4Var.R)) {
                    hl.r(xw3Var);
                    hl.e3(xw3Var, 1650L);
                    fm0Var.a(true, true);
                }
                ub9 L = recyclerView.L(K0);
                if (L != null && L.f == 0) {
                    View view = L.a;
                    if (view instanceof dna) {
                        dna dnaVar = (dna) view;
                        if (dnaVar.e <= 0) {
                            a77Var = null;
                        } else {
                            a77Var = dnaVar.b[0];
                        }
                        if (a77Var != null) {
                            int i3 = a77Var.k.date;
                            sh4Var.getClass();
                            String u = xd6.u(i3, false);
                            if (!TextUtils.equals(sh4Var.c, u)) {
                                sh4Var.c = u;
                                sh4Var.a.t(u, true, true);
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
            View pinnedHeader = ci4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof p75) {
                p75 p75Var = (p75) pinnedHeader;
                CharSequence text = p75Var.getText();
                if (!TextUtils.isEmpty(text) && p75Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(sh4Var.c, charSequence)) {
                        sh4Var.c = charSequence;
                        sh4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        hl.r(xw3Var);
                        hl.e3(xw3Var, 1650L);
                        fm0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            hl.r(xw3Var);
            fm0Var.a(false, true);
        }
    }
}
