package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class s78 implements w37 {
    public final x88 a;

    public s78(x88 x88Var) {
        this.a = x88Var;
    }

    @Override
    public final void B0(TLRPC.TL_document tL_document, String str, Object obj) {
        x88 x88Var = this.a;
        jk.X(x88Var.s2, x88Var.r1, 1, new kv0(this, tL_document, str, obj, (byte) 13));
    }

    @Override
    public final void W0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.R1.A1(i, i2, charSequence, z);
    }

    @Override
    public final void e1(String str) {
        p78 p78Var = this.a.R1;
        p78Var.a0();
        p78Var.V0.d(str);
    }

    @Override
    public final Paint.FontMetricsInt p0() {
        return this.a.R1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override
    public final void v(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        x88 x88Var = this.a;
        jk.X(x88Var.s2, x88Var.r1, 1, new h42(this, i, botInlineResult, z, (byte) 1));
    }
}
