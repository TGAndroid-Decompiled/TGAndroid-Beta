package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class t62 implements ngc {
    public final byte a;
    public final ngc b;

    public t62(ngc ngcVar, byte b) {
        this.a = b;
        this.b = ngcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                ngcVar.a(new pk8((String) obj));
                return;
            case 1:
                nzc nzcVar = (nzc) obj;
                if (nzcVar != null) {
                    ngcVar.a(nzcVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                a75.m("disconnect session", str);
                ngcVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                ngcVar.a(Boolean.valueOf(z));
                return;
            case 4:
                ngcVar.a((TL_stars.StarGift) obj);
                return;
            default:
                ngcVar.a((Boolean) obj);
                return;
        }
    }
}
