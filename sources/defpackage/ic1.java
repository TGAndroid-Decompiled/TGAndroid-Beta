package defpackage;
public final class ic1 implements jw4 {
    public final byte a;
    public final Object b;

    public ic1(kq7 kq7Var, jq7 jq7Var) {
        this.a = (byte) 1;
        this.b = kq7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                d03 d03Var = (d03) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return ojcVar;
            case 1:
                kq7 kq7Var = (kq7) obj4;
                Throwable th = (Throwable) obj;
                ojc ojcVar2 = (ojc) obj2;
                d03 d03Var2 = (d03) obj3;
                kq7.h.set(kq7Var, null);
                kq7Var.f(null);
                return ojcVar;
            default:
                Throwable th2 = (Throwable) obj;
                ojc ojcVar3 = (ojc) obj2;
                d03 d03Var3 = (d03) obj3;
                ((jda) obj4).b();
                return ojcVar;
        }
    }

    public ic1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
