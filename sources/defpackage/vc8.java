package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class vc8 implements f77 {
    public final zd8 a;

    public vc8(zd8 zd8Var) {
        this.a = zd8Var;
    }

    @Override
    public final void E(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        zd8 zd8Var = this.a;
        ck.X(zd8Var.c2, zd8Var.b1, 1, new t42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override
    public final void I0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.B1.x1(i, i2, charSequence, z);
    }

    @Override
    public final void M0(String str) {
        sc8 sc8Var = this.a.B1;
        sc8Var.a0();
        sc8Var.V0.d(str);
    }

    @Override
    public final Paint.FontMetricsInt f0() {
        return this.a.B1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override
    public final void u0(TLRPC.TL_document tL_document, String str, Object obj) {
        zd8 zd8Var = this.a;
        ck.X(zd8Var.c2, zd8Var.b1, 1, new tv0(this, tL_document, str, obj, (byte) 14));
    }
}
