package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class ea2 implements cxc {
    public final byte a;
    public final cxc b;

    public ea2(cxc cxcVar, byte b) {
        this.a = b;
        this.b = cxcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        cxc cxcVar = this.b;
        switch (b) {
            case 0:
                cxcVar.a(new fx8((String) obj));
                return;
            case 1:
                ohd ohdVar = (ohd) obj;
                if (ohdVar != null) {
                    cxcVar.a(ohdVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                bh5.m("disconnect session", str);
                cxcVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                cxcVar.a(Boolean.valueOf(z));
                return;
            case 4:
                cxcVar.a((TL_stars.StarGift) obj);
                return;
            default:
                cxcVar.a((Boolean) obj);
                return;
        }
    }
}
