package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kbf implements rjf {
    public final byte a;
    public final ecf b;
    public final vjf c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public kbf(ecf ecfVar, vjf vjfVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = ecfVar;
        this.c = vjfVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 2131743359;
        long j = this.g;
        String str = this.f;
        int i2 = this.e;
        boolean z = this.d;
        vjf vjfVar = this.c;
        ecf ecfVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    vjfVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                ecfVar.U(j, false);
                ws7 e = ws7.e();
                if (bool.booleanValue()) {
                    i = 2131743360;
                }
                e.k(302, 1, rf6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    vjfVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                ecfVar.U(j, false);
                ws7 e2 = ws7.e();
                if (bool2.booleanValue()) {
                    i = 2131743360;
                }
                e2.k(302, 1, rf6.M0(i, null));
                return;
        }
    }
}
