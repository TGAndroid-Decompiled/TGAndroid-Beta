package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class a82 implements pic {
    public final byte a;
    public final pic b;

    public a82(pic picVar, byte b) {
        this.a = b;
        this.b = picVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        pic picVar = this.b;
        switch (b) {
            case 0:
                picVar.a(new jm8((String) obj));
                return;
            case 1:
                l1d l1dVar = (l1d) obj;
                if (l1dVar != null) {
                    picVar.a(l1dVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                r85.m("disconnect session", str);
                picVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                picVar.a(Boolean.valueOf(z));
                return;
            case 4:
                picVar.a((TL_stars.StarGift) obj);
                return;
            default:
                picVar.a((Boolean) obj);
                return;
        }
    }
}
