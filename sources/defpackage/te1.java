package defpackage;
public final class te1 implements qhe {
    public final byte a;
    public final cvb b;

    public te1(cvb cvbVar, byte b) {
        this.a = b;
        this.b = cvbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        cvb cvbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                cvbVar.setPeriod(num.intValue());
                qhe qheVar = cvbVar.E1;
                if (qheVar != null) {
                    qheVar.a(num);
                    return;
                }
                return;
            default:
                qhe qheVar2 = cvbVar.F1;
                if (qheVar2 != null) {
                    qheVar2.a(num);
                    return;
                }
                return;
        }
    }
}
