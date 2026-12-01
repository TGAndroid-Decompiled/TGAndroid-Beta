package defpackage;

import org.telegram.tgnet.TLRPC;
public final class q9c implements lhc {
    public final byte a;
    public final dac b;
    public final phc c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public q9c(dac dacVar, phc phcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = dacVar;
        this.c = phcVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 2131743593;
        long j = this.g;
        String str = this.f;
        int i2 = this.e;
        boolean z = this.d;
        phc phcVar = this.c;
        dac dacVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    phcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                dacVar.K(j, false);
                nr7 e = nr7.e();
                if (bool.booleanValue()) {
                    i = 2131743594;
                }
                e.k(296, 1, ve6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    phcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                dacVar.K(j, false);
                nr7 e2 = nr7.e();
                if (bool2.booleanValue()) {
                    i = 2131743594;
                }
                e2.k(296, 1, ve6.M0(i, null));
                return;
        }
    }
}
