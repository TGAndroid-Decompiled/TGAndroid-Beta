package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class a82 implements fkc {
    public final byte a;
    public final fkc b;

    public a82(fkc fkcVar, byte b) {
        this.a = b;
        this.b = fkcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.a(new rn8((String) obj));
                return;
            case 1:
                c3d c3dVar = (c3d) obj;
                if (c3dVar != null) {
                    fkcVar.a(c3dVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                b95.m("disconnect session", str);
                fkcVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                fkcVar.a(Boolean.valueOf(z));
                return;
            case 4:
                fkcVar.a((TL_stars.StarGift) obj);
                return;
            default:
                fkcVar.a((Boolean) obj);
                return;
        }
    }
}
