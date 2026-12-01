package defpackage;

import org.telegram.tgnet.tl.TL_stars;
public final class n72 implements shc {
    public final byte a;
    public final shc b;

    public n72(shc shcVar, byte b) {
        this.a = b;
        this.b = shcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                shcVar.a(new tl8((String) obj));
                return;
            case 1:
                q0d q0dVar = (q0d) obj;
                if (q0dVar != null) {
                    shcVar.a(q0dVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                y75.m("disconnect session", str);
                shcVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                shcVar.a(Boolean.valueOf(z));
                return;
            case 4:
                shcVar.a((TL_stars.StarGift) obj);
                return;
            default:
                shcVar.a((Boolean) obj);
                return;
        }
    }
}
