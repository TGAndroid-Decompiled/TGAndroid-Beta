package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class n1f implements Runnable {
    public final byte a;
    public final h2f b;
    public final int c;
    public final TLRPC.TL_textWithEntities d;
    public final String e;
    public final String f;

    public n1f(h2f h2fVar, int i, TLRPC.TL_textWithEntities tL_textWithEntities, String str, String str2, byte b) {
        this.a = b;
        this.b = h2fVar;
        this.c = i;
        this.d = tL_textWithEntities;
        this.e = str;
        this.f = str2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                h2f h2fVar = this.b;
                int i = h2fVar.R1;
                int i2 = this.c;
                if (i2 == i) {
                    sn8 sn8Var = h2fVar.x1;
                    od6 od6Var = h2fVar.y1;
                    if (h2fVar.Q1 == null) {
                        zmb zmbVar = new zmb(h2fVar.getContext());
                        h2fVar.Q1 = zmbVar;
                        zmbVar.setPadding(nm.M(22.0f), nm.M(12.0f), nm.M(22.0f), nm.M(6.0f));
                        h2fVar.Q1.getPaint().setTextSize(nm.M(apa.S0));
                        h2fVar.Q1.setTextColor(yle.u0(yle.d5, h2fVar.K0));
                        h2fVar.Q1.setLinkColor(yle.u0(yle.Rc, h2fVar.K0));
                        h2fVar.Q1.d(od6Var);
                        h2fVar.Q1.setUntranslatedAlpha(0.2f);
                    }
                    od6Var.setBreakStrategy(0);
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = this.d;
                    String str = this.e;
                    String str2 = this.f;
                    ii6 e = mi6.e(tL_textWithEntities2, tL_textWithEntities, str, str2);
                    h2fVar.Q1.setOnSettled(null);
                    h2fVar.Q1.setOriginal(h2fVar.J0(tL_textWithEntities2));
                    h2fVar.Q1.c("", 0, e.e, e.f, e.g, false);
                    if (h2fVar.Q1.getParent() != sn8Var) {
                        nm.F2(h2fVar.Q1);
                        sn8Var.addView(h2fVar.Q1, euh.c(-2.0f, -1));
                    }
                    od6Var.setMinHeight(0);
                    od6Var.setVisibility(8);
                    h2fVar.Q1.setVisibility(0);
                    h2fVar.G1.D(sn8Var);
                    n1f n1fVar = new n1f(h2fVar, i2, tL_textWithEntities2, str, str2, (byte) 1);
                    if (h2fVar.S1) {
                        n1fVar.run();
                        return;
                    }
                    if (h2fVar.T1 == null) {
                        nm.i3(h2fVar.U1, 700L);
                    }
                    h2fVar.T1 = n1fVar;
                    return;
                }
                return;
            default:
                h2f h2fVar2 = this.b;
                int i3 = h2fVar2.R1;
                int i4 = this.c;
                if (i4 == i3) {
                    h2fVar2.P1 = LocalTranslate.m(this.d, this.e, this.f, true, new s1f(h2fVar2, i4));
                    return;
                }
                return;
        }
    }
}
