package defpackage;
public final class gd1 implements cqc {
    public final byte a;
    public final onb b;

    public gd1(onb onbVar, byte b) {
        this.a = b;
        this.b = onbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        onb onbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                onbVar.setPeriod(num.intValue());
                cqc cqcVar = onbVar.B1;
                if (cqcVar != null) {
                    cqcVar.a(num);
                    return;
                }
                return;
            default:
                cqc cqcVar2 = onbVar.C1;
                if (cqcVar2 != null) {
                    cqcVar2.a(num);
                    return;
                }
                return;
        }
    }
}
