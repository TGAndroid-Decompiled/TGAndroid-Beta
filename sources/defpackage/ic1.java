package defpackage;
public final class ic1 implements gw4 {
    public final byte a;
    public final Object b;

    public ic1(gq7 gq7Var, fq7 fq7Var) {
        this.a = (byte) 1;
        this.b = gq7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                d03 d03Var = (d03) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return fjcVar;
            case 1:
                gq7 gq7Var = (gq7) obj4;
                Throwable th = (Throwable) obj;
                fjc fjcVar2 = (fjc) obj2;
                d03 d03Var2 = (d03) obj3;
                gq7.h.set(gq7Var, null);
                gq7Var.f(null);
                return fjcVar;
            default:
                Throwable th2 = (Throwable) obj;
                fjc fjcVar3 = (fjc) obj2;
                d03 d03Var3 = (d03) obj3;
                ((fda) obj4).b();
                return fjcVar;
        }
    }

    public ic1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
