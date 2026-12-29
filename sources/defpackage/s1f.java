package defpackage;

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class s1f implements gi6 {
    public final int a;
    public final h2f b;

    public s1f(h2f h2fVar, int i) {
        this.b = h2fVar;
        this.a = i;
    }

    @Override
    public final void a(ii6 ii6Var) {
        h2f h2fVar = this.b;
        if (this.a != h2fVar.R1) {
            return;
        }
        h2fVar.Q1.c(h2fVar.J0(ii6Var.c), ii6Var.d, ii6Var.e, ii6Var.f, ii6Var.g, true);
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities) {
        int i;
        h2f h2fVar = this.b;
        int i2 = h2fVar.R1;
        int i3 = this.a;
        if (i3 != i2) {
            return;
        }
        h2fVar.P1 = null;
        if (tL_textWithEntities == null) {
            if (h2fVar.N1) {
                h2fVar.dismiss();
                ex7.e().k(ex7.Y4, 1, fj6.M0(2131743361, null));
                return;
            }
            mob.w(null, 2131743361, new v41((FrameLayout) h2fVar.b, h2fVar.K0), null);
            a2f a2fVar = h2fVar.v1.f;
            String str = h2fVar.u1;
            h2fVar.t1 = str;
            a2fVar.setText(h2f.H0(str, null, null));
            return;
        }
        h2fVar.N1 = false;
        CharSequence J0 = h2fVar.J0(tL_textWithEntities);
        zmb zmbVar = h2fVar.Q1;
        zmbVar.h = J0;
        zmbVar.f = true;
        if (!zmbVar.e) {
            try {
                ymb ymbVar = zmbVar.b;
                ymbVar.getClass();
                ymbVar.j(J0, J0.length(), null, 0, true);
            } catch (Exception e) {
                ug4.g(e, true);
                zmbVar.e = true;
                zmbVar.n = null;
            }
        }
        try {
            i = zmbVar.a();
        } catch (Exception unused) {
            i = -1;
        }
        if (zmbVar.getMeasuredHeight() == 0 || i != zmbVar.getMeasuredHeight()) {
            zmbVar.requestLayout();
        }
        zmbVar.invalidate();
        h2fVar.Q1.setOnSettled(new mre(this, i3, J0, (byte) 2));
    }
}
