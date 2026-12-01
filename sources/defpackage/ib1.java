package defpackage;
public final class ib1 implements iu4 {
    public final byte a;
    public final Object b;

    public ib1(in7 in7Var, hn7 hn7Var) {
        this.a = (byte) 1;
        this.b = in7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        gec gecVar = gec.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                qy2 qy2Var = (qy2) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return gecVar;
            case 1:
                in7 in7Var = (in7) obj4;
                Throwable th = (Throwable) obj;
                gec gecVar2 = (gec) obj2;
                qy2 qy2Var2 = (qy2) obj3;
                in7.h.set(in7Var, null);
                in7Var.f(null);
                return gecVar;
            default:
                Throwable th2 = (Throwable) obj;
                gec gecVar3 = (gec) obj2;
                qy2 qy2Var3 = (qy2) obj3;
                ((c9a) obj4).b();
                return gecVar;
        }
    }

    public ib1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
