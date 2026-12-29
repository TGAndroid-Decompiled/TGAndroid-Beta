package defpackage;
public final class lc1 implements nx4 {
    public final byte a;
    public final Object b;

    public lc1(tr7 tr7Var, sr7 sr7Var) {
        this.a = (byte) 1;
        this.b = tr7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                jz2 jz2Var = (jz2) obj3;
                ((z1) obj4).invoke((Throwable) obj);
                return a8fVar;
            case 1:
                tr7 tr7Var = (tr7) obj4;
                Throwable th = (Throwable) obj;
                a8f a8fVar2 = (a8f) obj2;
                jz2 jz2Var2 = (jz2) obj3;
                tr7.h.set(tr7Var, null);
                tr7Var.f(null);
                return a8fVar;
            default:
                Throwable th2 = (Throwable) obj;
                a8f a8fVar3 = (a8f) obj2;
                jz2 jz2Var3 = (jz2) obj3;
                ((hea) obj4).b();
                return a8fVar;
        }
    }

    public lc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
