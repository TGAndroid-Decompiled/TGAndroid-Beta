package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class g82 implements qmc {
    public final byte a;
    public final qmc b;

    public g82(qmc qmcVar, byte b) {
        this.a = b;
        this.b = qmcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                qmcVar.a(new vp8((String) obj));
                return;
            case 1:
                n5d n5dVar = (n5d) obj;
                if (n5dVar != null) {
                    qmcVar.a(n5dVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                cb5.m("disconnect session", str);
                qmcVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                qmcVar.a(Boolean.valueOf(z));
                return;
            case 4:
                qmcVar.a((TL_stars.StarGift) obj);
                return;
            default:
                qmcVar.a((Boolean) obj);
                return;
        }
    }
}
