package defpackage;
public final class t3b implements qkc {
    public final byte a = 0;
    public final boolean[] b;
    public final qkc c;
    public final xkc d;

    public t3b(xkc xkcVar, boolean[] zArr, qkc qkcVar) {
        this.d = xkcVar;
        this.b = zArr;
        this.c = qkcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        xkc xkcVar = this.d;
        qkc qkcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (xkcVar != null) {
                    xkcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                qkcVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                qkcVar.a(str, l);
                if (xkcVar != null) {
                    xkcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public t3b(boolean[] zArr, qkc qkcVar, xkc xkcVar) {
        this.b = zArr;
        this.c = qkcVar;
        this.d = xkcVar;
    }
}
