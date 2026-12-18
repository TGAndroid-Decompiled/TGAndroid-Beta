package defpackage;
public final class tu4 implements eu4 {
    public final byte a;
    public final mo9 b;

    public tu4(mo9 mo9Var, byte b) {
        this.a = b;
        this.b = mo9Var;
    }

    @Override
    public final Object c(Object obj, v03 v03Var) {
        byte b = this.a;
        mo9 mo9Var = this.b;
        switch (b) {
            case 0:
                mo9Var.a = obj;
                throw new i1(this);
            default:
                mo9Var.a = obj;
                throw new i1(this);
        }
    }
}
