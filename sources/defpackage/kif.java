package defpackage;
public final class kif implements yjf {
    public final byte a;
    public final qif b;

    public kif(qif qifVar, byte b) {
        this.a = b;
        this.b = qifVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qif qifVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                qifVar.dismiss();
                return;
            default:
                qifVar.h2 = (String) obj;
                o6a o6aVar = qifVar.o2;
                pm.r(o6aVar);
                pm.i3(o6aVar, 350L);
                return;
        }
    }
}
