package defpackage;
public final class vc1 implements qic {
    public final byte a;
    public final ehb b;

    public vc1(ehb ehbVar, byte b) {
        this.a = b;
        this.b = ehbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ehb ehbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ehbVar.setPeriod(num.intValue());
                qic qicVar = ehbVar.B1;
                if (qicVar != null) {
                    qicVar.a(num);
                    return;
                }
                return;
            default:
                qic qicVar2 = ehbVar.C1;
                if (qicVar2 != null) {
                    qicVar2.a(num);
                    return;
                }
                return;
        }
    }
}
