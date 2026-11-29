package defpackage;

import org.telegram.tgnet.TLRPC;
public final class o7c implements kfc {
    public final byte a;
    public final b8c b;
    public final ofc c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public o7c(b8c b8cVar, ofc ofcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = b8cVar;
        this.c = ofcVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 2131743569;
        long j = this.g;
        String str = this.f;
        int i2 = this.e;
        boolean z = this.d;
        ofc ofcVar = this.c;
        b8c b8cVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    ofcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                b8cVar.K(j, false);
                op7 e = op7.e();
                if (bool.booleanValue()) {
                    i = 2131743570;
                }
                e.k(296, 1, nd6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    ofcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                b8cVar.K(j, false);
                op7 e2 = op7.e();
                if (bool2.booleanValue()) {
                    i = 2131743570;
                }
                e2.k(296, 1, nd6.M0(i, null));
                return;
        }
    }
}
