package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uze implements w7f {
    public final byte a;
    public final i0f b;
    public final a8f c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public uze(i0f i0fVar, a8f a8fVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = i0fVar;
        this.c = a8fVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 2131743395;
        long j = this.g;
        String str = this.f;
        int i2 = this.e;
        boolean z = this.d;
        a8f a8fVar = this.c;
        i0f i0fVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    a8fVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                i0fVar.M(j, false);
                yv7 e = yv7.e();
                if (bool.booleanValue()) {
                    i = 2131743396;
                }
                e.k(302, 1, ki6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    a8fVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                i0fVar.M(j, false);
                yv7 e2 = yv7.e();
                if (bool2.booleanValue()) {
                    i = 2131743396;
                }
                e2.k(302, 1, ki6.M0(i, null));
                return;
        }
    }
}
