package defpackage;
public final class ib1 implements iu4 {
    public final byte a;
    public final Object b;

    public ib1(jn7 jn7Var, in7 in7Var) {
        this.a = (byte) 1;
        this.b = jn7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        lec lecVar = lec.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                qy2 qy2Var = (qy2) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return lecVar;
            case 1:
                jn7 jn7Var = (jn7) obj4;
                Throwable th = (Throwable) obj;
                lec lecVar2 = (lec) obj2;
                qy2 qy2Var2 = (qy2) obj3;
                jn7.h.set(jn7Var, null);
                jn7Var.f(null);
                return lecVar;
            default:
                Throwable th2 = (Throwable) obj;
                lec lecVar3 = (lec) obj2;
                qy2 qy2Var3 = (qy2) obj3;
                ((g9a) obj4).b();
                return lecVar;
        }
    }

    public ib1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
