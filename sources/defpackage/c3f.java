package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c3f implements nbf {
    public final byte a;
    public final x3f b;
    public final rbf c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public c3f(x3f x3fVar, rbf rbfVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = x3fVar;
        this.c = rbfVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 2131743361;
        long j = this.g;
        String str = this.f;
        int i2 = this.e;
        boolean z = this.d;
        rbf rbfVar = this.c;
        x3f x3fVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    rbfVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                x3fVar.U(j, false);
                ex7 e = ex7.e();
                if (bool.booleanValue()) {
                    i = 2131743362;
                }
                e.k(302, 1, fj6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    rbfVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                x3fVar.U(j, false);
                ex7 e2 = ex7.e();
                if (bool2.booleanValue()) {
                    i = 2131743362;
                }
                e2.k(302, 1, fj6.M0(i, null));
                return;
        }
    }
}
