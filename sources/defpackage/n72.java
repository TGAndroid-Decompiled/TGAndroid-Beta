package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class n72 implements phc {
    public final byte a;
    public final phc b;

    public n72(phc phcVar, byte b) {
        this.a = b;
        this.b = phcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        phc phcVar = this.b;
        switch (b) {
            case 0:
                phcVar.a(new ql8((String) obj));
                return;
            case 1:
                n0d n0dVar = (n0d) obj;
                if (n0dVar != null) {
                    phcVar.a(n0dVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                x75.m("disconnect session", str);
                phcVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                phcVar.a(Boolean.valueOf(z));
                return;
            case 4:
                phcVar.a((TL_stars.StarGift) obj);
                return;
            default:
                phcVar.a((Boolean) obj);
                return;
        }
    }
}
