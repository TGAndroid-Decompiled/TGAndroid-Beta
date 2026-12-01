package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class t98 implements c57 {
    public final ya8 a;

    public t98(ya8 ya8Var) {
        this.a = ya8Var;
    }

    @Override
    public final void E0(String str) {
        q98 q98Var = this.a.R1;
        q98Var.a0();
        q98Var.V0.d(str);
    }

    @Override
    public final Paint.FontMetricsInt X() {
        return this.a.R1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override
    public final void l0(TLRPC.TL_document tL_document, String str, Object obj) {
        ya8 ya8Var = this.a;
        ij.X(ya8Var.s2, ya8Var.r1, 1, new wu0(this, tL_document, str, obj, (byte) 13));
    }

    @Override
    public final void z(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        ya8 ya8Var = this.a;
        ij.X(ya8Var.s2, ya8Var.r1, 1, new b42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override
    public final void z0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.R1.y1(i, i2, charSequence, z);
    }
}
