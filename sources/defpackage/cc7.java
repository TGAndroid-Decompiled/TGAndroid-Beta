package defpackage;
public final class cc7 implements kc7 {
    public final byte a;
    public final kc7 b;

    public cc7(kc7 kc7Var, byte b) {
        this.a = b;
        this.b = kc7Var;
    }

    @Override
    public final Object j(ta7 ta7Var, s97 s97Var, int i) {
        byte b = this.a;
        kc7 kc7Var = this.b;
        switch (b) {
            case 0:
                if (ta7Var == null) {
                    nc7.e(null, s97Var, i, kc7Var, new ri(s97Var, i, (byte) 14));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return nc7.e(ta7Var, s97Var, i, kc7Var, new xg(ta7Var, s97Var, i, (byte) 9));
        }
    }
}
