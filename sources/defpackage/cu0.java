package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cu0 extends dc7 {
    public qoc D3;
    public final boolean E3;
    public final ntb F3;

    public cu0(int i, TLRPC.TL_message tL_message, boolean z, ntb ntbVar) {
        super(i, tL_message, true, true);
        this.E3 = z;
        this.F3 = ntbVar;
    }

    @Override
    public final qoc H0() {
        if (this.E3) {
            qoc qocVar = this.D3;
            if (qocVar == null) {
                qoc n = z1g.n(z1g.w(this.K1, this.F3));
                this.D3 = n;
                return n;
            }
            return qocVar;
        }
        return super.H0();
    }

    @Override
    public final boolean b4() {
        return false;
    }

    @Override
    public final boolean c4() {
        return false;
    }
}
