package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class i78 implements c37 {
    public final m88 a;

    public i78(m88 m88Var) {
        this.a = m88Var;
    }

    @Override
    public final void H0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.L1.y1(i, i2, charSequence, z);
    }

    @Override
    public final void T0(String str) {
        f78 f78Var = this.a.L1;
        f78Var.Z();
        f78Var.V0.d(str);
    }

    @Override
    public final void m0(TLRPC.TL_document tL_document, String str, Object obj) {
        m88 m88Var = this.a;
        ij.X(m88Var.m2, m88Var.l1, 1, new ku0(this, tL_document, str, obj, (byte) 13));
    }

    @Override
    public final void s(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        m88 m88Var = this.a;
        ij.X(m88Var.m2, m88Var.l1, 1, new l32(this, i, botInlineResult, z, (byte) 1));
    }

    @Override
    public final Paint.FontMetricsInt w() {
        return this.a.L1.getEditField().getPaint().getFontMetricsInt();
    }
}
