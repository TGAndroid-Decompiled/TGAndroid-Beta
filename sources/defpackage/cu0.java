package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cu0 extends xa7 {
    public ylc C3;
    public final boolean D3;
    public final frb E3;

    public cu0(int i, TLRPC.TL_message tL_message, boolean z, frb frbVar) {
        super(i, tL_message, true, true);
        this.D3 = z;
        this.E3 = frbVar;
    }

    @Override
    public final ylc H0() {
        if (this.D3) {
            ylc ylcVar = this.C3;
            if (ylcVar == null) {
                ylc n = fyf.n(fyf.w(this.K1, this.E3));
                this.C3 = n;
                return n;
            }
            return ylcVar;
        }
        return super.H0();
    }

    @Override
    public final boolean a4() {
        return false;
    }

    @Override
    public final boolean b4() {
        return false;
    }
}
