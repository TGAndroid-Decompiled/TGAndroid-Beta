package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class f82 implements mkc {
    public final byte a;
    public final mkc b;

    public f82(mkc mkcVar, byte b) {
        this.a = b;
        this.b = mkcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mkc mkcVar = this.b;
        switch (b) {
            case 0:
                mkcVar.a(new yn8((String) obj));
                return;
            case 1:
                j3d j3dVar = (j3d) obj;
                if (j3dVar != null) {
                    mkcVar.a(j3dVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                h95.m("disconnect session", str);
                mkcVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                mkcVar.a(Boolean.valueOf(z));
                return;
            case 4:
                mkcVar.a((TL_stars.StarGift) obj);
                return;
            default:
                mkcVar.a((Boolean) obj);
                return;
        }
    }
}
