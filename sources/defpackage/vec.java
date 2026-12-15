package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vec implements smc {
    public final byte a;
    public final jfc b;
    public final wmc c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public vec(jfc jfcVar, wmc wmcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = jfcVar;
        this.c = wmcVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 2131743504;
        long j = this.g;
        String str = this.f;
        int i2 = this.e;
        boolean z = this.d;
        wmc wmcVar = this.c;
        jfc jfcVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    wmcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                jfcVar.L(j, false);
                sv7 e = sv7.e();
                if (bool.booleanValue()) {
                    i = 2131743505;
                }
                e.k(298, 1, ii6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    wmcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                jfcVar.L(j, false);
                sv7 e2 = sv7.e();
                if (bool2.booleanValue()) {
                    i = 2131743505;
                }
                e2.k(298, 1, ii6.M0(i, null));
                return;
        }
    }
}
