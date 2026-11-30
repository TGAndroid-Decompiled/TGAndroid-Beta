package defpackage;

import org.telegram.tgnet.TLRPC;
public final class e7c implements zec {
    public final byte a;
    public final r7c b;
    public final dfc c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public e7c(r7c r7cVar, dfc dfcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = r7cVar;
        this.c = dfcVar;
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
        dfc dfcVar = this.c;
        r7c r7cVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    dfcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                r7cVar.K(j, false);
                ep7 e = ep7.e();
                if (bool.booleanValue()) {
                    i = 2131743594;
                }
                e.k(296, 1, sc6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    dfcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                r7cVar.K(j, false);
                ep7 e2 = ep7.e();
                if (bool2.booleanValue()) {
                    i = 2131743594;
                }
                e2.k(296, 1, sc6.M0(i, null));
                return;
        }
    }
}
