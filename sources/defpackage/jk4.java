package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class jk4 extends si9 {
    public final vk4 a;

    public jk4(vk4 vk4Var) {
        this.a = vk4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            bm.x1(this.a.L.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        fc7 fc7Var;
        vk4 vk4Var = this.a;
        mk4 mk4Var = vk4Var.n0;
        cc6 cc6Var = vk4Var.k0;
        mn0 mn0Var = vk4Var.a;
        nz3 nz3Var = vk4Var.o0;
        if (recyclerView.getAdapter() != null && vk4Var.d != null) {
            int K0 = cc6Var.K0();
            int M0 = cc6Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!vk4Var.N && abs > 0 && M0 >= b - 10 && !vk4Var.O) {
                bm.g3(new nz3(this, (byte) 25));
            }
            if (vk4Var.d == vk4Var.V) {
                if (i2 != 0 && !vk4Var.f.isEmpty() && TextUtils.isEmpty(vk4Var.R)) {
                    bm.r(nz3Var);
                    bm.h3(nz3Var, 1650L);
                    mn0Var.a(true, true);
                }
                cj9 N = recyclerView.N(K0);
                if (N != null && N.f == 0) {
                    View view = N.a;
                    if (view instanceof oua) {
                        oua ouaVar = (oua) view;
                        if (ouaVar.e <= 0) {
                            fc7Var = null;
                        } else {
                            fc7Var = ouaVar.b[0];
                        }
                        if (fc7Var != null) {
                            int i3 = fc7Var.k.date;
                            mk4Var.getClass();
                            String u = wi6.u(i3, false);
                            if (!TextUtils.equals(mk4Var.c, u)) {
                                mk4Var.c = u;
                                mk4Var.a.t(u, true, true);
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
            View pinnedHeader = vk4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof ec5) {
                ec5 ec5Var = (ec5) pinnedHeader;
                CharSequence text = ec5Var.getText();
                if (!TextUtils.isEmpty(text) && ec5Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(mk4Var.c, charSequence)) {
                        mk4Var.c = charSequence;
                        mk4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        bm.r(nz3Var);
                        bm.h3(nz3Var, 1650L);
                        mn0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            bm.r(nz3Var);
            mn0Var.a(false, true);
        }
    }
}
