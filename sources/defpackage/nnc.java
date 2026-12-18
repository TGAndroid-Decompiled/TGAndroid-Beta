package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nnc implements rvc {
    public final byte a;
    public final boc b;
    public final vvc c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public nnc(boc bocVar, vvc vvcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = bocVar;
        this.c = vvcVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 2131743468;
        long j = this.g;
        String str = this.f;
        int i2 = this.e;
        boolean z = this.d;
        vvc vvcVar = this.c;
        boc bocVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    vvcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                bocVar.L(j, false);
                v18 e = v18.e();
                if (bool.booleanValue()) {
                    i = 2131743469;
                }
                e.k(298, 1, on6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    vvcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                bocVar.L(j, false);
                v18 e2 = v18.e();
                if (bool2.booleanValue()) {
                    i = 2131743469;
                }
                e2.k(298, 1, on6.M0(i, null));
                return;
        }
    }
}
