package defpackage;
public final class jd1 implements zmc {
    public final byte a;
    public final nlb b;

    public jd1(nlb nlbVar, byte b) {
        this.a = b;
        this.b = nlbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nlb nlbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                nlbVar.setPeriod(num.intValue());
                zmc zmcVar = nlbVar.B1;
                if (zmcVar != null) {
                    zmcVar.a(num);
                    return;
                }
                return;
            default:
                zmc zmcVar2 = nlbVar.C1;
                if (zmcVar2 != null) {
                    zmcVar2.a(num);
                    return;
                }
                return;
        }
    }
}
