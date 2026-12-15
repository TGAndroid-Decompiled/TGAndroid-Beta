package defpackage;
public final class jd1 implements cnc {
    public final byte a;
    public final plb b;

    public jd1(plb plbVar, byte b) {
        this.a = b;
        this.b = plbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        plb plbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                plbVar.setPeriod(num.intValue());
                cnc cncVar = plbVar.B1;
                if (cncVar != null) {
                    cncVar.a(num);
                    return;
                }
                return;
            default:
                cnc cncVar2 = plbVar.C1;
                if (cncVar2 != null) {
                    cncVar2.a(num);
                    return;
                }
                return;
        }
    }
}
