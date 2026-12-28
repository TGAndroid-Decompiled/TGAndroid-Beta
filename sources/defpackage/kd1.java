package defpackage;
public final class kd1 implements d8f {
    public final byte a;
    public final njb b;

    public kd1(njb njbVar, byte b) {
        this.a = b;
        this.b = njbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        njb njbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                njbVar.setPeriod(num.intValue());
                d8f d8fVar = njbVar.E1;
                if (d8fVar != null) {
                    d8fVar.a(num);
                    return;
                }
                return;
            default:
                d8f d8fVar2 = njbVar.F1;
                if (d8fVar2 != null) {
                    d8fVar2.a(num);
                    return;
                }
                return;
        }
    }
}
