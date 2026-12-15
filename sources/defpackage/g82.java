package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class g82 implements cnc {
    public final byte a;
    public final cnc b;

    public g82(cnc cncVar, byte b) {
        this.a = b;
        this.b = cncVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                cncVar.a(new bq8((String) obj));
                return;
            case 1:
                b6d b6dVar = (b6d) obj;
                if (b6dVar != null) {
                    cncVar.a(b6dVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                ib5.m("disconnect session", str);
                cncVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                cncVar.a(Boolean.valueOf(z));
                return;
            case 4:
                cncVar.a((TL_stars.StarGift) obj);
                return;
            default:
                cncVar.a((Boolean) obj);
                return;
        }
    }
}
