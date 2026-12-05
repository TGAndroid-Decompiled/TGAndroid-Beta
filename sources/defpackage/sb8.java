package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class sb8 implements h67 {
    public final wc8 a;

    public sb8(wc8 wc8Var) {
        this.a = wc8Var;
    }

    @Override
    public final void F0(String str) {
        pb8 pb8Var = this.a.V1;
        pb8Var.a0();
        pb8Var.V0.d(str);
    }

    @Override
    public final Paint.FontMetricsInt X() {
        return this.a.V1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override
    public final void k0(TLRPC.TL_document tL_document, String str, Object obj) {
        wc8 wc8Var = this.a;
        rj.X(wc8Var.w2, wc8Var.v1, 1, new jv0(this, tL_document, str, obj, (byte) 14));
    }

    @Override
    public final void w(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        wc8 wc8Var = this.a;
        rj.X(wc8Var.w2, wc8Var.v1, 1, new o42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override
    public final void y0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.V1.x1(i, i2, charSequence, z);
    }
}
