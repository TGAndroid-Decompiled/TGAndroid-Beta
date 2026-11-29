package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class d20 implements Runnable {
    public final byte a;
    public final i30 b;
    public final s67 c;
    public final bw5 d;

    public d20(i30 i30Var, bw5 bw5Var, s67 s67Var, byte b) {
        this.a = b;
        this.b = i30Var;
        this.d = bw5Var;
        this.c = s67Var;
    }

    @Override
    public final void run() {
        ArrayList t;
        TLRPC.TL_document tL_document;
        String a0;
        byte b = this.a;
        bw5 bw5Var = this.d;
        s67 s67Var = this.c;
        i30 i30Var = this.b;
        switch (b) {
            case 0:
                i30Var.M0(s67Var, true, new c20(i30Var, bw5Var, (byte) 4), false);
                return;
            case 1:
                long e = aec.h(i30Var.a).e();
                int i = aec.t0;
                int i2 = i30Var.a;
                if (i != i2) {
                    i30Var.z2.N0(i2);
                }
                if (s67Var.e1() < 0) {
                    if (s67Var.F0() instanceof TLRPC.TL_document) {
                        tL_document = (TLRPC.TL_document) s67Var.F0();
                        t = null;
                    }
                    bw5Var.u();
                    ht2.v(null, 2131753870, new d41((FrameLayout) i30Var.b, i30Var.J0), 2131624185, 36);
                    return;
                }
                t = te4.t(s67Var);
                tL_document = null;
                int i3 = i30Var.a;
                if (t != null) {
                    jaa.B(i3).p0(t, e, false, false, true, 0, 0, null, -1, 0L, 0L, null);
                } else {
                    jaa B = jaa.B(i3);
                    haa e2 = haa.e(tL_document, null, s67Var.k.attachPath, e, null, null, null, null, null, true, 0, 0, 0, i30Var.p2, false);
                    e = e;
                    B.q0(e2);
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    d41 b0 = d41.b0(Q);
                    if (e == aec.h(i30Var.a).e()) {
                        a0 = nd6.M0(2131750427, null);
                    } else if (e > 0) {
                        a0 = nd6.a0(null, null, 2131750426, fh3.s(e));
                    } else {
                        a0 = nd6.a0(null, null, 2131750431, fh3.s(e));
                    }
                    b0.Q(2131624029, 36, a0).j();
                }
                bw5Var.u();
                ht2.v(null, 2131753870, new d41((FrameLayout) i30Var.b, i30Var.J0), 2131624185, 36);
                return;
            case 2:
                i30Var.L0(s67Var);
                bw5Var.u();
                return;
            case 3:
                bw5Var.u();
                i30Var.H0(s67Var);
                return;
            case 4:
                bw5Var.u();
                i30Var.Q0(s67Var);
                return;
            case 5:
                i30Var.M0(s67Var, false, new d20(i30Var, s67Var, bw5Var, (byte) 8), false);
                return;
            case 6:
                bw5Var.u();
                i30Var.H0(s67Var);
                return;
            case 7:
                bw5Var.u();
                i30Var.Q0(s67Var);
                return;
            default:
                te7 te7Var = i30Var.p2;
                TLRPC.Document a = te7Var.a();
                te7Var.c.remove(s67Var);
                if (te7Var.a() != a) {
                    te7Var.e();
                }
                i30Var.q2.remove(s67Var);
                i30Var.t1.f();
                bw5Var.u();
                i30Var.P0(false);
                ht2.v(null, 2131753872, new d41((FrameLayout) i30Var.b, i30Var.J0), 2131624052, 36);
                return;
        }
    }

    public d20(i30 i30Var, s67 s67Var, bw5 bw5Var, byte b) {
        this.a = b;
        this.b = i30Var;
        this.c = s67Var;
        this.d = bw5Var;
    }
}
