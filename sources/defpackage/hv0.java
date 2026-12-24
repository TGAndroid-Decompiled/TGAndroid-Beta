package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class hv0 extends fi7 {
    public TL_iv.RichMessage C3;
    public final boolean D3;
    public final TLRPC.BotInlineResult E3;

    public hv0(int i, TLRPC.TL_message tL_message, boolean z, TLRPC.BotInlineResult botInlineResult) {
        super(i, tL_message, true, true);
        this.D3 = z;
        this.E3 = botInlineResult;
    }

    @Override
    public final TL_iv.RichMessage H0() {
        if (this.D3) {
            TL_iv.RichMessage richMessage = this.C3;
            if (richMessage == null) {
                TL_iv.RichMessage n = ood.n(ood.w(this.K1, this.E3));
                this.C3 = n;
                return n;
            }
            return richMessage;
        }
        return super.H0();
    }

    @Override
    public final boolean Z3() {
        return false;
    }

    @Override
    public final boolean a4() {
        return false;
    }
}
