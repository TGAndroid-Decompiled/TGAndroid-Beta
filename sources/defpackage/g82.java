package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class g82 implements zmc {
    public final byte a;
    public final zmc b;

    public g82(zmc zmcVar, byte b) {
        this.a = b;
        this.b = zmcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zmc zmcVar = this.b;
        switch (b) {
            case 0:
                zmcVar.a(new zp8((String) obj));
                return;
            case 1:
                z5d z5dVar = (z5d) obj;
                if (z5dVar != null) {
                    zmcVar.a(z5dVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                fb5.m("disconnect session", str);
                zmcVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                zmcVar.a(Boolean.valueOf(z));
                return;
            case 4:
                zmcVar.a((TL_stars.StarGift) obj);
                return;
            default:
                zmcVar.a((Boolean) obj);
                return;
        }
    }
}
