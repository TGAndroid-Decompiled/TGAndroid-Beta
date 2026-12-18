package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class j92 implements yvc {
    public final byte a;
    public final yvc b;

    public j92(yvc yvcVar, byte b) {
        this.a = b;
        this.b = yvcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                yvcVar.a(new sw8((String) obj));
                return;
            case 1:
                jgd jgdVar = (jgd) obj;
                if (jgdVar != null) {
                    yvcVar.a(jgdVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                wf5.m("disconnect session", str);
                yvcVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                yvcVar.a(Boolean.valueOf(z));
                return;
            case 4:
                yvcVar.a((TL_stars.StarGift) obj);
                return;
            default:
                yvcVar.a((Boolean) obj);
                return;
        }
    }
}
