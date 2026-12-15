package defpackage;
public final class fv5 extends iv5 {
    public final byte d;
    public final gv5 e;

    public fv5(gv5 gv5Var, byte b) {
        this.d = b;
        this.e = gv5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        gv5 gv5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof yy7) {
                    yy7 yy7Var = (yy7) obj;
                    if (yy7Var.a() > 0) {
                        if (((li9) gv5Var).e.b(yy7Var.a) == yy7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((li9) gv5Var).contains(obj);
        }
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
    public final int i(int i, Object[] objArr) {
        return h().i(i, objArr);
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
    public final ujc iterator() {
        return h().listIterator(0);
    }

    @Override
    public final wu5 r() {
        return new uv5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        gv5 gv5Var = this.e;
        switch (b) {
            case 0:
                li9 li9Var = (li9) gv5Var;
                fv5 fv5Var = li9Var.h;
                if (fv5Var == null) {
                    fv5Var = new fv5(li9Var, (byte) 1);
                    li9Var.h = fv5Var;
                }
                return fv5Var.size();
            default:
                return ((li9) gv5Var).e.c;
        }
    }
}
