package defpackage;
public final class pya implements rjf {
    public final byte a = 0;
    public final boolean[] b;
    public final rjf c;
    public final yjf d;

    public pya(yjf yjfVar, boolean[] zArr, rjf rjfVar) {
        this.d = yjfVar;
        this.b = zArr;
        this.c = rjfVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        yjf yjfVar = this.d;
        rjf rjfVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (yjfVar != null) {
                    yjfVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                rjfVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                rjfVar.a(str, l);
                if (yjfVar != null) {
                    yjfVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public pya(boolean[] zArr, rjf rjfVar, yjf yjfVar) {
        this.b = zArr;
        this.c = rjfVar;
        this.d = yjfVar;
    }
}
