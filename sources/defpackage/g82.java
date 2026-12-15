package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class g82 implements xmc {
    public final byte a;
    public final xmc b;

    public g82(xmc xmcVar, byte b) {
        this.a = b;
        this.b = xmcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        xmc xmcVar = this.b;
        switch (b) {
            case 0:
                xmcVar.a(new yp8((String) obj));
                return;
            case 1:
                x5d x5dVar = (x5d) obj;
                if (x5dVar != null) {
                    xmcVar.a(x5dVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                eb5.m("disconnect session", str);
                xmcVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                xmcVar.a(Boolean.valueOf(z));
                return;
            case 4:
                xmcVar.a((TL_stars.StarGift) obj);
                return;
            default:
                xmcVar.a((Boolean) obj);
                return;
        }
    }
}
