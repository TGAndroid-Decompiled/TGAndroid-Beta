package defpackage;
public final class ld1 implements ubf {
    public final byte a;
    public final ilb b;

    public ld1(ilb ilbVar, byte b) {
        this.a = b;
        this.b = ilbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ilb ilbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ilbVar.setPeriod(num.intValue());
                ubf ubfVar = ilbVar.E1;
                if (ubfVar != null) {
                    ubfVar.a(num);
                    return;
                }
                return;
            default:
                ubf ubfVar2 = ilbVar.F1;
                if (ubfVar2 != null) {
                    ubfVar2.a(num);
                    return;
                }
                return;
        }
    }
}
