package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rb implements yvc {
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
                cm.f3(new fi2(fcVar, (TLRPC.UserFull) obj, (byte) 22));
                return;
            case 1:
                fcVar.e0.commission_permille = ((Integer) obj).intValue();
                fcVar.T0();
                return;
            default:
                fcVar.e0.duration_months = ((Integer) fcVar.g0.get(((Integer) obj).intValue())).intValue();
                fcVar.T0();
                return;
        }
    }
}
