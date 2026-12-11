package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class g82 implements xkc {
    public final byte a;
    public final xkc b;

    public g82(xkc xkcVar, byte b) {
        this.a = b;
        this.b = xkcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                xkcVar.a(new vo8((String) obj));
                return;
            case 1:
                u3d u3dVar = (u3d) obj;
                if (u3dVar != null) {
                    xkcVar.a(u3dVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                la5.m("disconnect session", str);
                xkcVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                xkcVar.a(Boolean.valueOf(z));
                return;
            case 4:
                xkcVar.a((TL_stars.StarGift) obj);
                return;
            default:
                xkcVar.a((Boolean) obj);
                return;
        }
    }
}
