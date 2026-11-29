package defpackage;
public final class tq5 extends wq5 {
    public final byte d;
    public final uq5 e;

    public tq5(uq5 uq5Var, byte b) {
        this.d = b;
        this.e = uq5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        uq5 uq5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof at7) {
                    at7 at7Var = (at7) obj;
                    if (at7Var.a() > 0) {
                        if (((hc9) uq5Var).e.b(at7Var.a) == at7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((hc9) uq5Var).contains(obj);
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
    public final xcc iterator() {
        return h().listIterator(0);
    }

    @Override
    public final kq5 r() {
        return new ir5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        uq5 uq5Var = this.e;
        switch (b) {
            case 0:
                hc9 hc9Var = (hc9) uq5Var;
                tq5 tq5Var = hc9Var.h;
                if (tq5Var == null) {
                    tq5Var = new tq5(hc9Var, (byte) 1);
                    hc9Var.h = tq5Var;
                }
                return tq5Var.size();
            default:
                return ((hc9) uq5Var).e.c;
        }
    }
}
