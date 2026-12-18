package defpackage;
public final class ae1 implements yvc {
    public final byte a;
    public final htb b;

    public ae1(htb htbVar, byte b) {
        this.a = b;
        this.b = htbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        htb htbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                htbVar.setPeriod(num.intValue());
                yvc yvcVar = htbVar.E1;
                if (yvcVar != null) {
                    yvcVar.a(num);
                    return;
                }
                return;
            default:
                yvc yvcVar2 = htbVar.F1;
                if (yvcVar2 != null) {
                    yvcVar2.a(num);
                    return;
                }
                return;
        }
    }
}
