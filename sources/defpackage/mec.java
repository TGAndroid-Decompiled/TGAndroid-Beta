package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mec implements jmc {
    public final byte a;
    public final afc b;
    public final nmc c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public mec(afc afcVar, nmc nmcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = afcVar;
        this.c = nmcVar;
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
        nmc nmcVar = this.c;
        afc afcVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    nmcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                afcVar.L(j, false);
                ov7 e = ov7.e();
                if (bool.booleanValue()) {
                    i = 2131743505;
                }
                e.k(298, 1, fi6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    nmcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                afcVar.L(j, false);
                ov7 e2 = ov7.e();
                if (bool2.booleanValue()) {
                    i = 2131743505;
                }
                e2.k(298, 1, fi6.M0(i, null));
                return;
        }
    }
}
