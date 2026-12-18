package defpackage;
public final class fdb implements rvc {
    public final byte a = 0;
    public final boolean[] b;
    public final rvc c;
    public final yvc d;

    public fdb(yvc yvcVar, boolean[] zArr, rvc rvcVar) {
        this.d = yvcVar;
        this.b = zArr;
        this.c = rvcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        yvc yvcVar = this.d;
        rvc rvcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (yvcVar != null) {
                    yvcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                rvcVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                rvcVar.a(str, l);
                if (yvcVar != null) {
                    yvcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public fdb(boolean[] zArr, rvc rvcVar, yvc yvcVar) {
        this.b = zArr;
        this.c = rvcVar;
        this.d = yvcVar;
    }
}
