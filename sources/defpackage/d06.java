package defpackage;
public final class d06 extends g06 {
    public final byte d;
    public final e06 e;

    public d06(e06 e06Var, byte b) {
        this.d = b;
        this.e = e06Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        e06 e06Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof f58) {
                    f58 f58Var = (f58) obj;
                    if (f58Var.a() > 0) {
                        if (((np9) e06Var).e.b(f58Var.a) == f58Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((np9) e06Var).contains(obj);
        }
    }

    @Override
    public final int g(int i, Object[] objArr) {
        return f().g(i, objArr);
    }

    @Override
    public final int hashCode() {
        switch (this.d) {
            case 0:
                return this.e.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override
    public final boolean m() {
        switch (this.d) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    @Override
    public final xsc iterator() {
        return f().listIterator(0);
    }

    @Override
    public final uz5 r() {
        return new u06(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        e06 e06Var = this.e;
        switch (b) {
            case 0:
                return e06Var.o().size();
            default:
                return ((np9) e06Var).e.c;
        }
    }
}
