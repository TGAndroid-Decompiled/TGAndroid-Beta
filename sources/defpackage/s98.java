package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class s98 implements d57 {
    public final xa8 a;

    public s98(xa8 xa8Var) {
        this.a = xa8Var;
    }

    @Override
    public final void E0(String str) {
        p98 p98Var = this.a.R1;
        p98Var.a0();
        p98Var.V0.d(str);
    }

    @Override
    public final Paint.FontMetricsInt X() {
        return this.a.R1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override
    public final void l0(TLRPC.TL_document tL_document, String str, Object obj) {
        xa8 xa8Var = this.a;
        ij.X(xa8Var.s2, xa8Var.r1, 1, new wu0(this, tL_document, str, obj, (byte) 13));
    }

    @Override
    public final void z(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        xa8 xa8Var = this.a;
        ij.X(xa8Var.s2, xa8Var.r1, 1, new b42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override
    public final void z0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.R1.y1(i, i2, charSequence, z);
    }
}
