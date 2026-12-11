package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qb implements xkc {
    public final byte a;
    public final ec b;

    public qb(ec ecVar, byte b) {
        this.a = b;
        this.b = ecVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ec ecVar = this.b;
        switch (b) {
            case 0:
                am.f3(new tg2(ecVar, (TLRPC.UserFull) obj, (byte) 22));
                return;
            case 1:
                ecVar.b0.commission_permille = ((Integer) obj).intValue();
                ecVar.M0();
                return;
            default:
                ecVar.b0.duration_months = ((Integer) ecVar.d0.get(((Integer) obj).intValue())).intValue();
                ecVar.M0();
                return;
        }
    }
}
