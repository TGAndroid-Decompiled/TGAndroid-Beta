package defpackage;
public final class bd1 implements mkc {
    public final byte a;
    public final ajb b;

    public bd1(ajb ajbVar, byte b) {
        this.a = b;
        this.b = ajbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ajb ajbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ajbVar.setPeriod(num.intValue());
                mkc mkcVar = ajbVar.B1;
                if (mkcVar != null) {
                    mkcVar.a(num);
                    return;
                }
                return;
            default:
                mkc mkcVar2 = ajbVar.C1;
                if (mkcVar2 != null) {
                    mkcVar2.a(num);
                    return;
                }
                return;
        }
    }
}
