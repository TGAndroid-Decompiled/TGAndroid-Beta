package defpackage;
public final class jd1 implements qmc {
    public final byte a;
    public final dlb b;

    public jd1(dlb dlbVar, byte b) {
        this.a = b;
        this.b = dlbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        dlb dlbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                dlbVar.setPeriod(num.intValue());
                qmc qmcVar = dlbVar.B1;
                if (qmcVar != null) {
                    qmcVar.a(num);
                    return;
                }
                return;
            default:
                qmc qmcVar2 = dlbVar.C1;
                if (qmcVar2 != null) {
                    qmcVar2.a(num);
                    return;
                }
                return;
        }
    }
}
