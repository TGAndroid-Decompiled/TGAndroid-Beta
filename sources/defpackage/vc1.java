package defpackage;
public final class vc1 implements pic {
    public final byte a;
    public final dhb b;

    public vc1(dhb dhbVar, byte b) {
        this.a = b;
        this.b = dhbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        dhb dhbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                dhbVar.setPeriod(num.intValue());
                pic picVar = dhbVar.B1;
                if (picVar != null) {
                    picVar.a(num);
                    return;
                }
                return;
            default:
                pic picVar2 = dhbVar.C1;
                if (picVar2 != null) {
                    picVar2.a(num);
                    return;
                }
                return;
        }
    }
}
