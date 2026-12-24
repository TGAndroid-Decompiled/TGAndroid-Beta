package defpackage;
public final class jw5 extends lv5 {
    public final uv5 c;

    public jw5(uv5 uv5Var) {
        this.c = uv5Var;
    }

    @Override
    public final Object get(int i) {
        uv5 uv5Var = this.c;
        switch (uv5Var.d) {
            case 0:
                j08 j08Var = ((mk9) uv5Var.e).e;
                uaf.j(i, j08Var.c);
                return new i08(j08Var, i);
            default:
                j08 j08Var2 = ((mk9) uv5Var.e).e;
                uaf.j(i, j08Var2.c);
                return j08Var2.a[i];
        }
    }

    @Override
    public final boolean m() {
        return this.c.m();
    }

    @Override
    public final int size() {
        return this.c.size();
    }
}
