package defpackage;
public final class ub1 implements bv4 {
    public final byte a;
    public final Object b;

    public ub1(yn7 yn7Var, xn7 xn7Var) {
        this.a = (byte) 1;
        this.b = yn7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                jz2 jz2Var = (jz2) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return ffcVar;
            case 1:
                yn7 yn7Var = (yn7) obj4;
                Throwable th = (Throwable) obj;
                ffc ffcVar2 = (ffc) obj2;
                jz2 jz2Var2 = (jz2) obj3;
                yn7.h.set(yn7Var, null);
                yn7Var.f(null);
                return ffcVar;
            default:
                Throwable th2 = (Throwable) obj;
                ffc ffcVar3 = (ffc) obj2;
                jz2 jz2Var3 = (jz2) obj3;
                ((u9a) obj4).b();
                return ffcVar;
        }
    }

    public ub1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
