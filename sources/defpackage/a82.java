package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class a82 implements ubf {
    public final byte a;
    public final ubf b;

    public a82(ubf ubfVar, byte b) {
        this.a = b;
        this.b = ubfVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                ubfVar.a(new ir8((String) obj));
                return;
            case 1:
                kwf kwfVar = (kwf) obj;
                if (kwfVar != null) {
                    ubfVar.a(kwfVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                uc5.m("disconnect session", str);
                ubfVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                ubfVar.a(Boolean.valueOf(z));
                return;
            case 4:
                ubfVar.a((TL_stars.StarGift) obj);
                return;
            default:
                ubfVar.a((Boolean) obj);
                return;
        }
    }
}
