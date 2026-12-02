package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mac implements jic {
    public final byte a;
    public final zac b;
    public final nic c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public mac(zac zacVar, nic nicVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = zacVar;
        this.c = nicVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 2131743587;
        long j = this.g;
        String str = this.f;
        int i2 = this.e;
        boolean z = this.d;
        nic nicVar = this.c;
        zac zacVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    nicVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                zacVar.K(j, false);
                es7 e = es7.e();
                if (bool.booleanValue()) {
                    i = 2131743588;
                }
                e.k(296, 1, pf6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    nicVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                zacVar.K(j, false);
                es7 e2 = es7.e();
                if (bool2.booleanValue()) {
                    i = 2131743588;
                }
                e2.k(296, 1, pf6.M0(i, null));
                return;
        }
    }
}
