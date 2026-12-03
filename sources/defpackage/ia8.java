package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class ia8 implements v57 {
    public final nb8 a;

    public ia8(nb8 nb8Var) {
        this.a = nb8Var;
    }

    @Override
    public final void F0(String str) {
        fa8 fa8Var = this.a.V1;
        fa8Var.a0();
        fa8Var.V0.d(str);
    }

    @Override
    public final Paint.FontMetricsInt Z() {
        return this.a.V1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override
    public final void m0(TLRPC.TL_document tL_document, String str, Object obj) {
        nb8 nb8Var = this.a;
        qj.X(nb8Var.w2, nb8Var.v1, 1, new iv0(this, tL_document, str, obj, (byte) 13));
    }

    @Override
    public final void y(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        nb8 nb8Var = this.a;
        qj.X(nb8Var.w2, nb8Var.v1, 1, new o42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override
    public final void z0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.V1.y1(i, i2, charSequence, z);
    }
}
