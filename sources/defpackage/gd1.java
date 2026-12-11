package defpackage;
public final class gd1 implements xkc {
    public final byte a;
    public final rjb b;

    public gd1(rjb rjbVar, byte b) {
        this.a = b;
        this.b = rjbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rjb rjbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                rjbVar.setPeriod(num.intValue());
                xkc xkcVar = rjbVar.B1;
                if (xkcVar != null) {
                    xkcVar.a(num);
                    return;
                }
                return;
            default:
                xkc xkcVar2 = rjbVar.C1;
                if (xkcVar2 != null) {
                    xkcVar2.a(num);
                    return;
                }
                return;
        }
    }
}
