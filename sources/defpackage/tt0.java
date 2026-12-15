package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class tt0 extends db7 {
    public TL_iv.RichMessage v3;
    public final boolean w3;
    public final TLRPC.BotInlineResult x3;

    public tt0(int i, TLRPC.TL_message tL_message, boolean z, TLRPC.BotInlineResult botInlineResult) {
        super(i, tL_message, true, true);
        this.w3 = z;
        this.x3 = botInlineResult;
    }

    @Override
    public final TL_iv.RichMessage E0() {
        if (this.w3) {
            TL_iv.RichMessage richMessage = this.v3;
            if (richMessage == null) {
                TL_iv.RichMessage n = rbd.n(rbd.w(this.K1, this.x3));
                this.v3 = n;
                return n;
            }
            return richMessage;
        }
        return super.E0();
    }

    @Override
    public final boolean P3() {
        return false;
    }

    @Override
    public final boolean Q3() {
        return false;
    }
}
