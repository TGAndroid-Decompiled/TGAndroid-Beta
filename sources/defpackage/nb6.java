package defpackage;
public final class nb6 extends y1 {
    public final lb6 a;
    public boolean b;
    public int c;

    public nb6(lb6 lb6Var) {
        this.a = lb6Var;
    }

    @Override
    public final boolean b(fl0 fl0Var) {
        if (!(fl0Var instanceof sb6)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.b = false;
        }
        return true;
    }

    @Override
    public final fl0 e() {
        return this.a;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final hm2 h(pr3 pr3Var) {
        if (pr3Var.h) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return hm2.a(pr3Var.b);
    }
}
