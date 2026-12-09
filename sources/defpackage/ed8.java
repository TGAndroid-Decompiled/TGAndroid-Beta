package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class ed8 implements r77 {
    public final ie8 a;

    public ed8(ie8 ie8Var) {
        this.a = ie8Var;
    }

    @Override
    public final void G(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        ie8 ie8Var = this.a;
        dk.X(ie8Var.c2, ie8Var.b1, 1, new x42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override
    public final void G0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.B1.x1(i, i2, charSequence, z);
    }

    @Override
    public final void M0(String str) {
        bd8 bd8Var = this.a.B1;
        bd8Var.a0();
        bd8Var.V0.d(str);
    }

    @Override
    public final Paint.FontMetricsInt g0() {
        return this.a.B1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override
    public final void u0(TLRPC.TL_document tL_document, String str, Object obj) {
        ie8 ie8Var = this.a;
        dk.X(ie8Var.c2, ie8Var.b1, 1, new tv0(this, tL_document, str, obj, (byte) 14));
    }
}
