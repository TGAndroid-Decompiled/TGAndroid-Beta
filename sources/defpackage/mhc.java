package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mhc implements vpc {
    public final byte a;
    public final aic b;
    public final zpc c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public mhc(aic aicVar, zpc zpcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = aicVar;
        this.c = zpcVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 2131743423;
        long j = this.g;
        String str = this.f;
        int i2 = this.e;
        boolean z = this.d;
        zpc zpcVar = this.c;
        aic aicVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    zpcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                aicVar.L(j, false);
                xw7 e = xw7.e();
                if (bool.booleanValue()) {
                    i = 2131743424;
                }
                e.k(301, 1, wi6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    zpcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                aicVar.L(j, false);
                xw7 e2 = xw7.e();
                if (bool2.booleanValue()) {
                    i = 2131743424;
                }
                e2.k(301, 1, wi6.M0(i, null));
                return;
        }
    }
}
