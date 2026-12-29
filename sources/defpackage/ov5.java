package defpackage;
public final class ov5 extends rv5 {
    public final byte d;
    public final pv5 e;

    public ov5(pv5 pv5Var, byte b) {
        this.d = b;
        this.e = pv5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        pv5 pv5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof o08) {
                    o08 o08Var = (o08) obj;
                    if (o08Var.a() > 0) {
                        if (((mj9) pv5Var).e.b(o08Var.a) == o08Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((mj9) pv5Var).contains(obj);
        }
    }

    @Override
    public final int g(int i, Object[] objArr) {
        return c().g(i, objArr);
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
    public final s8f iterator() {
        return c().listIterator(0);
    }

    @Override
    public final fv5 r() {
        return new fw5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        pv5 pv5Var = this.e;
        switch (b) {
            case 0:
                return pv5Var.o().size();
            default:
                return ((mj9) pv5Var).e.c;
        }
    }
}
