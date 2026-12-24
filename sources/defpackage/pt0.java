package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class pt0 extends fc7 {
    public TL_iv.RichMessage B3;
    public final boolean C3;
    public final TLRPC.BotInlineResult D3;

    public pt0(int i, TLRPC.TL_message tL_message, boolean z, TLRPC.BotInlineResult botInlineResult) {
        super(i, tL_message, true, true);
        this.C3 = z;
        this.D3 = botInlineResult;
    }

    @Override
    public final TL_iv.RichMessage H0() {
        if (this.C3) {
            TL_iv.RichMessage richMessage = this.B3;
            if (richMessage == null) {
                TL_iv.RichMessage n = zed.n(zed.w(this.K1, this.D3));
                this.B3 = n;
                return n;
            }
            return richMessage;
        }
        return super.H0();
    }

    @Override
    public final boolean X3() {
        return false;
    }

    @Override
    public final boolean Y3() {
        return false;
    }
}
