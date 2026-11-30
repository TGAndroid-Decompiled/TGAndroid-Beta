package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class p88 implements e47 {
    public final t98 a;

    public p88(t98 t98Var) {
        this.a = t98Var;
    }

    @Override
    public final void B0(TLRPC.TL_document tL_document, String str, Object obj) {
        t98 t98Var = this.a;
        jj.X(t98Var.s2, t98Var.r1, 1, new ku0(this, tL_document, str, obj, (byte) 13));
    }

    @Override
    public final void W0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.R1.y1(i, i2, charSequence, z);
    }

    @Override
    public final void e1(String str) {
        m88 m88Var = this.a.R1;
        m88Var.a0();
        m88Var.V0.d(str);
    }

    @Override
    public final Paint.FontMetricsInt p0() {
        return this.a.R1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override
    public final void v(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        t98 t98Var = this.a;
        jj.X(t98Var.s2, t98Var.r1, 1, new l32(this, i, botInlineResult, z, (byte) 1));
    }
}
