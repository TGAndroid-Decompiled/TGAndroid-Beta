package defpackage;

import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class do4 extends sn9 {
    public final po4 a;

    public do4(po4 po4Var) {
        this.a = po4Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            cm.w1(this.a.O.getCurrentFocus());
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ug7 ug7Var;
        po4 po4Var = this.a;
        go4 go4Var = po4Var.q0;
        ug6 ug6Var = po4Var.n0;
        fo0 fo0Var = po4Var.a;
        b24 b24Var = po4Var.r0;
        if (recyclerView.getAdapter() != null && po4Var.d != null) {
            int K0 = ug6Var.K0();
            int M0 = ug6Var.M0();
            int abs = Math.abs(M0 - K0) + 1;
            int b = recyclerView.getAdapter().b();
            if (!po4Var.Q && abs > 0 && M0 >= b - 10 && !po4Var.R) {
                cm.f3(new b24(this, (byte) 27));
            }
            if (po4Var.d == po4Var.b0) {
                if (i2 != 0 && !po4Var.f.isEmpty() && TextUtils.isEmpty(po4Var.U)) {
                    cm.r(b24Var);
                    cm.g3(b24Var, 1650L);
                    fo0Var.a(true, true);
                }
                co9 N = recyclerView.N(K0);
                if (N != null && N.f == 0) {
                    View view = N.a;
                    if (view instanceof q0b) {
                        q0b q0bVar = (q0b) view;
                        if (q0bVar.e <= 0) {
                            ug7Var = null;
                        } else {
                            ug7Var = q0bVar.b[0];
                        }
                        if (ug7Var != null) {
                            int i3 = ug7Var.k.date;
                            go4Var.getClass();
                            String u = on6.u(i3, false);
                            if (!TextUtils.equals(go4Var.c, u)) {
                                go4Var.c = u;
                                go4Var.a.t(u, true, true);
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
            View pinnedHeader = po4Var.b.getPinnedHeader();
            if (pinnedHeader instanceof og5) {
                og5 og5Var = (og5) pinnedHeader;
                CharSequence text = og5Var.getText();
                if (!TextUtils.isEmpty(text) && og5Var.getAlpha() > 0.0f) {
                    String charSequence = text.toString();
                    if (!TextUtils.equals(go4Var.c, charSequence)) {
                        go4Var.c = charSequence;
                        go4Var.a.t(charSequence, true, true);
                    }
                    if (i2 != 0) {
                        cm.r(b24Var);
                        cm.g3(b24Var, 1650L);
                        fo0Var.a(true, true);
                        return;
                    }
                    return;
                }
            }
            cm.r(b24Var);
            fo0Var.a(false, true);
        }
    }
}
