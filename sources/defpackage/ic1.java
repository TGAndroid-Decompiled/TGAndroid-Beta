package defpackage;
public final class ic1 implements iw4 {
    public final byte a;
    public final Object b;

    public ic1(jq7 jq7Var, iq7 iq7Var) {
        this.a = (byte) 1;
        this.b = jq7Var;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                d03 d03Var = (d03) obj3;
                ((a2) obj4).invoke((Throwable) obj);
                return mjcVar;
            case 1:
                jq7 jq7Var = (jq7) obj4;
                Throwable th = (Throwable) obj;
                mjc mjcVar2 = (mjc) obj2;
                d03 d03Var2 = (d03) obj3;
                jq7.h.set(jq7Var, null);
                jq7Var.f(null);
                return mjcVar;
            default:
                Throwable th2 = (Throwable) obj;
                mjc mjcVar3 = (mjc) obj2;
                d03 d03Var3 = (d03) obj3;
                ((ida) obj4).b();
                return mjcVar;
        }
    }

    public ic1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
