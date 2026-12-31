package defpackage;
public final class v62 implements yjf {
    public final byte a;
    public final yjf b;

    public v62(yjf yjfVar, byte b) {
        this.a = b;
        this.b = yjfVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                yjfVar.a(new om8((String) obj));
                return;
            case 1:
                e4g e4gVar = (e4g) obj;
                if (e4gVar != null) {
                    yjfVar.a(e4gVar);
                    return;
                }
                return;
            case 2:
                String str = (String) obj;
                aa5.m("disconnect session", str);
                yjfVar.a(str);
                return;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                yjfVar.a(Boolean.valueOf(z));
                return;
            case 4:
                yjfVar.a((fwc) obj);
                return;
            default:
                yjfVar.a((Boolean) obj);
                return;
        }
    }
}
