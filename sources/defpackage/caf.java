package defpackage;

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class caf implements se6 {
    public final int a;
    public final paf b;

    public caf(paf pafVar, int i) {
        this.b = pafVar;
        this.a = i;
    }

    @Override
    public final void a(ue6 ue6Var) {
        paf pafVar = this.b;
        if (this.a != pafVar.R1) {
            return;
        }
        pafVar.Q1.c(pafVar.J0(ue6Var.c), ue6Var.d, ue6Var.e, ue6Var.f, ue6Var.g, true);
    }

    @Override
    public final void b(TLRPC.TL_textWithEntities tL_textWithEntities) {
        int i;
        paf pafVar = this.b;
        int i2 = pafVar.R1;
        int i3 = this.a;
        if (i3 != i2) {
            return;
        }
        pafVar.P1 = null;
        if (tL_textWithEntities == null) {
            if (pafVar.N1) {
                pafVar.dismiss();
                ws7.e().k(ws7.Y4, 1, rf6.M0(2131743359, null));
                return;
            }
            loa.v(null, 2131743359, new j41((FrameLayout) pafVar.b, pafVar.K0), null);
            iaf iafVar = pafVar.v1.f;
            String str = pafVar.u1;
            pafVar.t1 = str;
            iafVar.setText(paf.H0(str, null, null));
            return;
        }
        pafVar.N1 = false;
        CharSequence J0 = pafVar.J0(tL_textWithEntities);
        qfb qfbVar = pafVar.Q1;
        qfbVar.h = J0;
        qfbVar.f = true;
        if (!qfbVar.e) {
            try {
                pfb pfbVar = qfbVar.b;
                pfbVar.getClass();
                pfbVar.j(J0, J0.length(), null, 0, true);
            } catch (Exception e) {
                qe4.g(e, true);
                qfbVar.e = true;
                qfbVar.n = null;
            }
        }
        try {
            i = qfbVar.a();
        } catch (Exception unused) {
            i = -1;
        }
        if (qfbVar.getMeasuredHeight() == 0 || i != qfbVar.getMeasuredHeight()) {
            qfbVar.requestLayout();
        }
        qfbVar.invalidate();
        pafVar.Q1.setOnSettled(new i0f(this, i3, J0, (byte) 2));
    }
}
