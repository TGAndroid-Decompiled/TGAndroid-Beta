package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class be8 implements e87 {
    public final ff8 a;

    public be8(ff8 ff8Var) {
        this.a = ff8Var;
    }

    @Override
    public final void F(TLRPC.TL_document tL_document, String str, Object obj) {
        ff8 ff8Var = this.a;
        dk.X(ff8Var.d2, ff8Var.c1, 1, new tv0(this, tL_document, str, obj, (byte) 14));
    }

    @Override
    public final void J(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.C1.x1(i, i2, charSequence, z);
    }

    @Override
    public final void L(String str) {
        yd8 yd8Var = this.a.C1;
        yd8Var.a0();
        yd8Var.V0.d(str);
    }

    @Override
    public final void f(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        ff8 ff8Var = this.a;
        dk.X(ff8Var.d2, ff8Var.c1, 1, new t42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override
    public final Paint.FontMetricsInt x() {
        return this.a.C1.getEditField().getPaint().getFontMetricsInt();
    }
}
