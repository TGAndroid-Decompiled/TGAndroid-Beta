package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class ae8 implements d87 {
    public final ef8 a;

    public ae8(ef8 ef8Var) {
        this.a = ef8Var;
    }

    @Override
    public final void F(TLRPC.TL_document tL_document, String str, Object obj) {
        ef8 ef8Var = this.a;
        dk.X(ef8Var.d2, ef8Var.c1, 1, new tv0(this, tL_document, str, obj, (byte) 14));
    }

    @Override
    public final void J(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.C1.x1(i, i2, charSequence, z);
    }

    @Override
    public final void L(String str) {
        xd8 xd8Var = this.a.C1;
        xd8Var.a0();
        xd8Var.V0.d(str);
    }

    @Override
    public final void f(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        ef8 ef8Var = this.a;
        dk.X(ef8Var.d2, ef8Var.c1, 1, new t42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override
    public final Paint.FontMetricsInt x() {
        return this.a.C1.getEditField().getPaint().getFontMetricsInt();
    }
}
