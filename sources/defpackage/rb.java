package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rb implements xmc {
    public final byte a;
    public final fc b;

    public rb(fc fcVar, byte b) {
        this.a = b;
        this.b = fcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        fc fcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new ch2(fcVar, (TLRPC.UserFull) obj, (byte) 22));
                return;
            case 1:
                fcVar.b0.commission_permille = ((Integer) obj).intValue();
                fcVar.M0();
                return;
            default:
                fcVar.b0.duration_months = ((Integer) fcVar.d0.get(((Integer) obj).intValue())).intValue();
                fcVar.M0();
                return;
        }
    }
}
