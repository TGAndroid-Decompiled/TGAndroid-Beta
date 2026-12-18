package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class hu0 extends ug7 {
    public final TLRPC.BotInlineResult A3;
    public TL_iv.RichMessage y3;
    public final boolean z3;

    public hu0(int i, TLRPC.TL_message tL_message, boolean z, TLRPC.BotInlineResult botInlineResult) {
        super(i, tL_message, true, true);
        this.z3 = z;
        this.A3 = botInlineResult;
    }

    @Override
    public final TL_iv.RichMessage E0() {
        if (this.z3) {
            TL_iv.RichMessage richMessage = this.y3;
            if (richMessage == null) {
                TL_iv.RichMessage n = amd.n(amd.w(this.K1, this.A3));
                this.y3 = n;
                return n;
            }
            return richMessage;
        }
        return super.E0();
    }

    @Override
    public final boolean S3() {
        return false;
    }

    @Override
    public final boolean T3() {
        return false;
    }
}
