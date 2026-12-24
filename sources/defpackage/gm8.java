package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class gm8 implements jf7 {
    public final jn8 a;

    public gm8(jn8 jn8Var) {
        this.a = jn8Var;
    }

    @Override
    public final Paint.FontMetricsInt E() {
        return this.a.F1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override
    public final void J(TLRPC.TL_document tL_document, String str, Object obj) {
        jn8 jn8Var = this.a;
        el.X(jn8Var.g2, jn8Var.f1, 1, new gx0(this, tL_document, str, obj, (byte) 14));
    }

    @Override
    public final void W(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.F1.E1(i, i2, charSequence, z);
    }

    @Override
    public final void X(String str) {
        dm8 dm8Var = this.a.F1;
        dm8Var.b0();
        dm8Var.Y0.d(str);
    }

    @Override
    public final void t(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        jn8 jn8Var = this.a;
        el.X(jn8Var.g2, jn8Var.f1, 1, new s62(this, botInlineResult, z, i, (byte) 1));
    }
}
