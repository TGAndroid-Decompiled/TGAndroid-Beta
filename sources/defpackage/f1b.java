package defpackage;
public final class f1b implements iic {
    public final byte a = 0;
    public final boolean[] b;
    public final iic c;
    public final pic d;

    public f1b(pic picVar, boolean[] zArr, iic iicVar) {
        this.d = picVar;
        this.b = zArr;
        this.c = iicVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        pic picVar = this.d;
        iic iicVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (picVar != null) {
                    picVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                iicVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                iicVar.a(str, l);
                if (picVar != null) {
                    picVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public f1b(boolean[] zArr, iic iicVar, pic picVar) {
        this.b = zArr;
        this.c = iicVar;
        this.d = picVar;
    }
}
