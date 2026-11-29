package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class sh4 extends na9 {
    public final fi4 a;

    public sh4(fi4 fi4Var) {
        this.a = fi4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            hm.t1(this.a.L.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        s67 s67Var;
        fi4 fi4Var = this.a;
        vh4 vh4Var = fi4Var.n0;
        v66 v66Var = fi4Var.k0;
        fn0 fn0Var = fi4Var.a;
        zw3 zw3Var = fi4Var.o0;
        if (recyclerView.getAdapter() != null && fi4Var.d != null) {
            int K0 = v66Var.K0();
            int M0 = v66Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!fi4Var.N && abs > 0 && M0 >= b - 10 && !fi4Var.O) {
                hm.c3(new zw3(this, (byte) 27));
            }
            if (fi4Var.d == fi4Var.V) {
                if (i2 != 0 && !fi4Var.f.isEmpty() && TextUtils.isEmpty(fi4Var.R)) {
                    hm.r(zw3Var);
                    hm.d3(zw3Var, 1650L);
                    fn0Var.a(true, true);
                }
                xa9 L = recyclerView.L(K0);
                if (L != null && L.f == 0) {
                    View view = L.a;
                    if (view instanceof ema) {
                        ema emaVar = (ema) view;
                        if (emaVar.e <= 0) {
                            s67Var = null;
                        } else {
                            s67Var = emaVar.b[0];
                        }
                        if (s67Var != null) {
                            int i3 = s67Var.k.date;
                            vh4Var.getClass();
                            String u = nd6.u(i3, false);
                            if (!TextUtils.equals(vh4Var.c, u)) {
                                vh4Var.c = u;
                                vh4Var.a.t(u, true, true);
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
            View pinnedHeader = fi4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof h75) {
                h75 h75Var = (h75) pinnedHeader;
                CharSequence text = h75Var.getText();
                if (!TextUtils.isEmpty(text) && h75Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(vh4Var.c, charSequence)) {
                        vh4Var.c = charSequence;
                        vh4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        hm.r(zw3Var);
                        hm.d3(zw3Var, 1650L);
                        fn0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            hm.r(zw3Var);
            fn0Var.a(false, true);
        }
    }
}
