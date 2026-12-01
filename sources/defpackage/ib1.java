package defpackage;
public final class ib1 implements ju4 {
    public final byte a;
    public final Object b;

    public ib1(jn7 jn7Var, in7 in7Var) {
        this.a = (byte) 1;
        this.b = jn7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        jec jecVar = jec.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                qy2 qy2Var = (qy2) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return jecVar;
            case 1:
                jn7 jn7Var = (jn7) obj4;
                Throwable th = (Throwable) obj;
                jec jecVar2 = (jec) obj2;
                qy2 qy2Var2 = (qy2) obj3;
                jn7.h.set(jn7Var, null);
                jn7Var.f(null);
                return jecVar;
            default:
                Throwable th2 = (Throwable) obj;
                jec jecVar3 = (jec) obj2;
                qy2 qy2Var3 = (qy2) obj3;
                ((f9a) obj4).b();
                return jecVar;
        }
    }

    public ib1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
