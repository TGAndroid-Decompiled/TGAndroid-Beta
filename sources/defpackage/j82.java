package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class j82 implements glc {
    public final byte a;
    public final glc b;

    public j82(glc glcVar, byte b) {
        this.a = b;
        this.b = glcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        glc glcVar = this.b;
        switch (b) {
            case 0:
                glcVar.a(new fp8((String) obj));
                return;
            case 1:
                e4d e4dVar = (e4d) obj;
                if (e4dVar != null) {
                    glcVar.a(e4dVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                ma5.m("disconnect session", str);
                glcVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                glcVar.a(Boolean.valueOf(z));
                return;
            case 4:
                glcVar.a((TL_stars.StarGift) obj);
                return;
            default:
                glcVar.a((Boolean) obj);
                return;
        }
    }
}
