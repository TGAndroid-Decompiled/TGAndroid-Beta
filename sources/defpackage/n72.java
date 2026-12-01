package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class n72 implements vhc {
    public final byte a;
    public final vhc b;

    public n72(vhc vhcVar, byte b) {
        this.a = b;
        this.b = vhcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.a(new ul8((String) obj));
                return;
            case 1:
                r0d r0dVar = (r0d) obj;
                if (r0dVar != null) {
                    vhcVar.a(r0dVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                x75.m("disconnect session", str);
                vhcVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                vhcVar.a(Boolean.valueOf(z));
                return;
            case 4:
                vhcVar.a((TL_stars.StarGift) obj);
                return;
            default:
                vhcVar.a((Boolean) obj);
                return;
        }
    }
}
