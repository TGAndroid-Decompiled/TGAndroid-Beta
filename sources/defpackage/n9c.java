package defpackage;

import org.telegram.tgnet.TLRPC;
public final class n9c implements ihc {
    public final byte a;
    public final aac b;
    public final mhc c;
    public final boolean d;
    public final int e;
    public final String f;
    public final long g;

    public n9c(aac aacVar, mhc mhcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = aacVar;
        this.c = mhcVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 2131743593;
        long j = this.g;
        String str = this.f;
        int i2 = this.e;
        boolean z = this.d;
        mhc mhcVar = this.c;
        aac aacVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    mhcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities, str);
                    return;
                }
                aacVar.K(j, false);
                kr7 e = kr7.e();
                if (bool.booleanValue()) {
                    i = 2131743594;
                }
                e.k(296, 1, ue6.M0(i, null));
                return;
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    mhcVar.a(Boolean.valueOf(z), Integer.valueOf(i2), tL_textWithEntities2, str);
                    return;
                }
                aacVar.K(j, false);
                kr7 e2 = kr7.e();
                if (bool2.booleanValue()) {
                    i = 2131743594;
                }
                e2.k(296, 1, ue6.M0(i, null));
                return;
        }
    }
}
