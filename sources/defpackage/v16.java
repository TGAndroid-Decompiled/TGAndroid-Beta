package defpackage;
public final class v16 implements lv2 {
    public final byte a;
    public final jh8 b;

    public v16(jh8 jh8Var, byte b) {
        this.a = b;
        this.b = jh8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        jh8 jh8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                jh8Var.o0(num);
                return;
            default:
                jh8Var.n0(num);
                return;
        }
    }
}
