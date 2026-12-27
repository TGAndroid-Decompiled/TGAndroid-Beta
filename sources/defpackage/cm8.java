package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class cm8 implements bf7 {
    public final fn8 a;

    public cm8(fn8 fn8Var) {
        this.a = fn8Var;
    }

    @Override
    public final void D0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.F1.E1(i, i2, charSequence, z);
    }

    @Override
    public final void L0(String str) {
        yl8 yl8Var = this.a.F1;
        yl8Var.b0();
        yl8Var.Y0.d(str);
    }

    @Override
    public final Paint.FontMetricsInt W() {
        return this.a.F1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override
    public final void j0(TLRPC.TL_document tL_document, String str, Object obj) {
        fn8 fn8Var = this.a;
        dl.X(fn8Var.g2, fn8Var.f1, 1, new bx0(this, tL_document, str, obj, (byte) 14));
    }

    @Override
    public final void w(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        fn8 fn8Var = this.a;
        dl.X(fn8Var.g2, fn8Var.f1, 1, new l62(this, botInlineResult, z, i, (byte) 1));
    }
}
