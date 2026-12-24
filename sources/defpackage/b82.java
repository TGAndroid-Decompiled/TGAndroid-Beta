package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class b82 implements cqc {
    public final byte a;
    public final cqc b;

    public b82(cqc cqcVar, byte b) {
        this.a = b;
        this.b = cqcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        cqc cqcVar = this.b;
        switch (b) {
            case 0:
                cqcVar.a(new rr8((String) obj));
                return;
            case 1:
                i9d i9dVar = (i9d) obj;
                if (i9dVar != null) {
                    cqcVar.a(i9dVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                pb5.m("disconnect session", str);
                cqcVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                cqcVar.a(Boolean.valueOf(z));
                return;
            case 4:
                cqcVar.a((TL_stars.StarGift) obj);
                return;
            default:
                cqcVar.a((Boolean) obj);
                return;
        }
    }
}
