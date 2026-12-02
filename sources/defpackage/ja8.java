package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class ja8 implements w57 {
    public final ob8 a;

    public ja8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override
    public final void F0(String str) {
        ga8 ga8Var = this.a.V1;
        ga8Var.a0();
        ga8Var.V0.d(str);
    }

    @Override
    public final Paint.FontMetricsInt Z() {
        return this.a.V1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override
    public final void m0(TLRPC.TL_document tL_document, String str, Object obj) {
        ob8 ob8Var = this.a;
        qj.X(ob8Var.w2, ob8Var.v1, 1, new iv0(this, tL_document, str, obj, (byte) 13));
    }

    @Override
    public final void y(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        ob8 ob8Var = this.a;
        qj.X(ob8Var.w2, ob8Var.v1, 1, new o42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override
    public final void z0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.V1.y1(i, i2, charSequence, z);
    }
}
