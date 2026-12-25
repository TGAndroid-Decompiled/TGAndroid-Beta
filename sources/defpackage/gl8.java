package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class gl8 implements ue7 {
    public final jm8 a;

    public gl8(jm8 jm8Var) {
        this.a = jm8Var;
    }

    @Override
    public final Paint.FontMetricsInt E() {
        return this.a.F1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override
    public final void J(TLRPC.TL_document tL_document, String str, Object obj) {
        jm8 jm8Var = this.a;
        el.X(jm8Var.g2, jm8Var.f1, 1, new fx0(this, tL_document, str, obj, (byte) 14));
    }

    @Override
    public final void W(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.F1.E1(i, i2, charSequence, z);
    }

    @Override
    public final void X(String str) {
        dl8 dl8Var = this.a.F1;
        dl8Var.b0();
        dl8Var.Y0.d(str);
    }

    @Override
    public final void t(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        jm8 jm8Var = this.a;
        el.X(jm8Var.g2, jm8Var.f1, 1, new q62(this, botInlineResult, z, i, (byte) 1));
    }
}
