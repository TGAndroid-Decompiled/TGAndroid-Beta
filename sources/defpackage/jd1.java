package defpackage;
public final class jd1 implements xmc {
    public final byte a;
    public final klb b;

    public jd1(klb klbVar, byte b) {
        this.a = b;
        this.b = klbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        klb klbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                klbVar.setPeriod(num.intValue());
                xmc xmcVar = klbVar.B1;
                if (xmcVar != null) {
                    xmcVar.a(num);
                    return;
                }
                return;
            default:
                xmc xmcVar2 = klbVar.C1;
                if (xmcVar2 != null) {
                    xmcVar2.a(num);
                    return;
                }
                return;
        }
    }
}
