package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tcc implements qkc {
    public final byte a;
    public final hdc b;
    public final ukc c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public tcc(hdc hdcVar, ukc ukcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = hdcVar;
        this.c = ukcVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 2131743520;
        long j = this.g;
        String str = this.f;
        int i2 = this.e;
        boolean z = this.d;
        ukc ukcVar = this.c;
        hdc hdcVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    ukcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                hdcVar.L(j, false);
                ru7 e = ru7.e();
                if (bool.booleanValue()) {
                    i = 2131743521;
                }
                e.k(298, 1, jh6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    ukcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                hdcVar.L(j, false);
                ru7 e2 = ru7.e();
                if (bool2.booleanValue()) {
                    i = 2131743521;
                }
                e2.k(298, 1, jh6.M0(i, null));
                return;
        }
    }
}
