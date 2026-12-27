package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cv0 extends vh7 {
    public r7c C3;
    public final boolean D3;
    public final TLRPC.BotInlineResult E3;

    public cv0(int i, TLRPC.TL_message tL_message, boolean z, TLRPC.BotInlineResult botInlineResult) {
        super(i, tL_message, true, true);
        this.D3 = z;
        this.E3 = botInlineResult;
    }

    @Override
    public final r7c H0() {
        if (this.D3) {
            r7c r7cVar = this.C3;
            if (r7cVar == null) {
                r7c n = v7f.n(v7f.w(this.K1, this.E3));
                this.C3 = n;
                return n;
            }
            return r7cVar;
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
