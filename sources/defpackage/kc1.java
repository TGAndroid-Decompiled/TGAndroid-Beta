package defpackage;
public final class kc1 implements mx4 {
    public final byte a;
    public final Object b;

    public kc1(oq7 oq7Var, nq7 nq7Var) {
        this.a = (byte) 1;
        this.b = oq7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                hz2 hz2Var = (hz2) obj3;
                ((z1) obj4).invoke((Throwable) obj);
                return j4fVar;
            case 1:
                oq7 oq7Var = (oq7) obj4;
                Throwable th = (Throwable) obj;
                j4f j4fVar2 = (j4f) obj2;
                hz2 hz2Var2 = (hz2) obj3;
                oq7.h.set(oq7Var, null);
                oq7Var.f(null);
                return j4fVar;
            default:
                Throwable th2 = (Throwable) obj;
                j4f j4fVar3 = (j4f) obj2;
                hz2 hz2Var3 = (hz2) obj3;
                ((nca) obj4).b();
                return j4fVar;
        }
    }

    public kc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
