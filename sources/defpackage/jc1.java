package defpackage;
public final class jc1 implements shc {
    public final byte a;
    public final kgb b;

    public jc1(kgb kgbVar, byte b) {
        this.a = b;
        this.b = kgbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kgb kgbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                kgbVar.setPeriod(num.intValue());
                shc shcVar = kgbVar.B1;
                if (shcVar != null) {
                    shcVar.a(num);
                    return;
                }
                return;
            default:
                shc shcVar2 = kgbVar.C1;
                if (shcVar2 != null) {
                    shcVar2.a(num);
                    return;
                }
                return;
        }
    }
}
