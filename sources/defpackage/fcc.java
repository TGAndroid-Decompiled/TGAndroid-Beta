package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fcc implements fkc {
    public final byte a;
    public final tcc b;
    public final jkc c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public fcc(tcc tccVar, jkc jkcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = tccVar;
        this.c = jkcVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 2131743543;
        long j = this.g;
        String str = this.f;
        int i2 = this.e;
        boolean z = this.d;
        jkc jkcVar = this.c;
        tcc tccVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    jkcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                tccVar.L(j, false);
                yt7 e = yt7.e();
                if (bool.booleanValue()) {
                    i = 2131743544;
                }
                e.k(298, 1, fg6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    jkcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                tccVar.L(j, false);
                yt7 e2 = yt7.e();
                if (bool2.booleanValue()) {
                    i = 2131743544;
                }
                e2.k(298, 1, fg6.M0(i, null));
                return;
        }
    }
}
