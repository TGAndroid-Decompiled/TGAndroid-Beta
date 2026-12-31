package defpackage;
public final class vk1 extends cl1 {
    public final cl1 a;
    public final cl1 b;

    public vk1(cl1 cl1Var, cl1 cl1Var2) {
        this.a = cl1Var;
        cl1Var2.getClass();
        this.b = cl1Var2;
    }

    @Override
    public final boolean b(char c) {
        if (this.a.b(c) && this.b.b(c)) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return this.a + ".and(" + this.b + ")";
    }
}
