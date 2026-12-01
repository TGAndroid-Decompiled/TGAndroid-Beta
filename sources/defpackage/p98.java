package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class p98 implements c57 {
    public final ua8 a;

    public p98(ua8 ua8Var) {
        this.a = ua8Var;
    }

    @Override
    public final void E0(String str) {
        m98 m98Var = this.a.R1;
        m98Var.a0();
        m98Var.V0.d(str);
    }

    @Override
    public final Paint.FontMetricsInt X() {
        return this.a.R1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override
    public final void l0(TLRPC.TL_document tL_document, String str, Object obj) {
        ua8 ua8Var = this.a;
        ij.X(ua8Var.s2, ua8Var.r1, 1, new wu0(this, tL_document, str, obj, (byte) 13));
    }

    @Override
    public final void z(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        ua8 ua8Var = this.a;
        ij.X(ua8Var.s2, ua8Var.r1, 1, new b42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override
    public final void z0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.R1.y1(i, i2, charSequence, z);
    }
}
