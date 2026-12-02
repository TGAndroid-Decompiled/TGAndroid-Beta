package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t9c implements ohc {
    public final byte a;
    public final gac b;
    public final shc c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public t9c(gac gacVar, shc shcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = gacVar;
        this.c = shcVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 2131743588;
        long j = this.g;
        String str = this.f;
        int i2 = this.e;
        boolean z = this.d;
        shc shcVar = this.c;
        gac gacVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    shcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                gacVar.K(j, false);
                or7 e = or7.e();
                if (bool.booleanValue()) {
                    i = 2131743589;
                }
                e.k(296, 1, ue6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    shcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                gacVar.K(j, false);
                or7 e2 = or7.e();
                if (bool2.booleanValue()) {
                    i = 2131743589;
                }
                e2.k(296, 1, ue6.M0(i, null));
                return;
        }
    }
}
