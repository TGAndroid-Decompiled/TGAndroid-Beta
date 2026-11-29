package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class p72 implements rfc {
    public final byte a;
    public final rfc b;

    public p72(rfc rfcVar, byte b) {
        this.a = b;
        this.b = rfcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rfc rfcVar = this.b;
        switch (b) {
            case 0:
                rfcVar.a(new qj8((String) obj));
                return;
            case 1:
                fyc fycVar = (fyc) obj;
                if (fycVar != null) {
                    rfcVar.a(fycVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                s65.m("disconnect session", str);
                rfcVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                rfcVar.a(Boolean.valueOf(z));
                return;
            case 4:
                rfcVar.a((TL_stars.StarGift) obj);
                return;
            default:
                rfcVar.a((Boolean) obj);
                return;
        }
    }
}
