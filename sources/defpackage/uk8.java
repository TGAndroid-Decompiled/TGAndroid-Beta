package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class uk8 implements wd7 {
    public final xl8 a;

    public uk8(xl8 xl8Var) {
        this.a = xl8Var;
    }

    @Override
    public final Paint.FontMetricsInt F() {
        return this.a.F1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override
    public final void Q(TLRPC.TL_document tL_document, String str, Object obj) {
        xl8 xl8Var = this.a;
        ek.X(xl8Var.g2, xl8Var.f1, 1, new hw0(this, tL_document, str, obj, (byte) 14));
    }

    @Override
    public final void W(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.F1.A1(i, i2, charSequence, z);
    }

    @Override
    public final void X(String str) {
        rk8 rk8Var = this.a.F1;
        rk8Var.a0();
        rk8Var.Y0.d(str);
    }

    @Override
    public final void s(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        xl8 xl8Var = this.a;
        ek.X(xl8Var.g2, xl8Var.f1, 1, new v52(this, botInlineResult, z, i, (byte) 1));
    }
}
