package defpackage;
public final class r67 implements z67 {
    public final byte a;
    public final z67 b;

    public r67(z67 z67Var, byte b) {
        this.a = b;
        this.b = z67Var;
    }

    @Override
    public final Object m(i57 i57Var, g47 g47Var, int i) {
        byte b = this.a;
        z67 z67Var = this.b;
        switch (b) {
            case 0:
                if (i57Var == null) {
                    c77.e(null, g47Var, i, z67Var, new qh(g47Var, i, (byte) 12));
                    throw null;
                }
                throw new ClassCastException();
            default:
                return c77.e(i57Var, g47Var, i, z67Var, new wf(i57Var, g47Var, i, (byte) 9));
        }
    }
}
