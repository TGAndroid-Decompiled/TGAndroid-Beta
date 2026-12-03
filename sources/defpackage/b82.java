package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class b82 implements qic {
    public final byte a;
    public final qic b;

    public b82(qic qicVar, byte b) {
        this.a = b;
        this.b = qicVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qic qicVar = this.b;
        switch (b) {
            case 0:
                qicVar.a(new km8((String) obj));
                return;
            case 1:
                m1d m1dVar = (m1d) obj;
                if (m1dVar != null) {
                    qicVar.a(m1dVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                t85.m("disconnect session", str);
                qicVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                qicVar.a(Boolean.valueOf(z));
                return;
            case 4:
                qicVar.a((TL_stars.StarGift) obj);
                return;
            default:
                qicVar.a((Boolean) obj);
                return;
        }
    }
}
