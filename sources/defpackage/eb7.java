package defpackage;
public final class eb7 implements mb7 {
    public final byte a;
    public final mb7 b;

    public eb7(mb7 mb7Var, byte b) {
        this.a = b;
        this.b = mb7Var;
    }

    @Override
    public final Object i(w97 w97Var, v87 v87Var, int i) {
        byte b = this.a;
        mb7 mb7Var = this.b;
        switch (b) {
            case 0:
                if (w97Var == null) {
                    pb7.e(null, v87Var, i, mb7Var, new rh(v87Var, i, (byte) 15));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return pb7.e(w97Var, v87Var, i, mb7Var, new xf(w97Var, v87Var, i, (byte) 9));
        }
    }
}
