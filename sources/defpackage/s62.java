package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class s62 implements gfc {
    public final byte a;
    public final gfc b;

    public s62(gfc gfcVar, byte b) {
        this.a = b;
        this.b = gfcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                gfcVar.a(new gj8((String) obj));
                return;
            case 1:
                vxc vxcVar = (vxc) obj;
                if (vxcVar != null) {
                    gfcVar.a(vxcVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                x55.m("disconnect session", str);
                gfcVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                gfcVar.a(Boolean.valueOf(z));
                return;
            case 4:
                gfcVar.a((TL_stars.StarGift) obj);
                return;
            default:
                gfcVar.a((Boolean) obj);
                return;
        }
    }
}
