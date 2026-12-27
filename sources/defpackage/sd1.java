package defpackage;
public final class sd1 implements m15 {
    public final byte a;
    public final Object b;

    public sd1(sx7 sx7Var, rx7 rx7Var) {
        this.a = (byte) 1;
        this.b = sx7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        rde rdeVar = rde.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                c23 c23Var = (c23) obj3;
                ((z1) obj4).invoke((Throwable) obj);
                return rdeVar;
            case 1:
                sx7 sx7Var = (sx7) obj4;
                Throwable th = (Throwable) obj;
                rde rdeVar2 = (rde) obj2;
                c23 c23Var2 = (c23) obj3;
                sx7.h.set(sx7Var, null);
                sx7Var.f(null);
                return rdeVar;
            default:
                Throwable th2 = (Throwable) obj;
                rde rdeVar3 = (rde) obj2;
                c23 c23Var3 = (c23) obj3;
                ((pma) obj4).b();
                return rdeVar;
        }
    }

    public sd1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
