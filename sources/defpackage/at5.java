package defpackage;
public final class at5 extends dt5 {
    public final byte d;
    public final bt5 e;

    public at5(bt5 bt5Var, byte b) {
        this.d = b;
        this.e = bt5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        bt5 bt5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof cx7) {
                    cx7 cx7Var = (cx7) obj;
                    if (cx7Var.a() > 0) {
                        if (((eg9) bt5Var).e.b(cx7Var.a) == cx7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((eg9) bt5Var).contains(obj);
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
    public final khc iterator() {
        return h().listIterator(0);
    }

    @Override
    public final rs5 r() {
        return new pt5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        bt5 bt5Var = this.e;
        switch (b) {
            case 0:
                eg9 eg9Var = (eg9) bt5Var;
                at5 at5Var = eg9Var.h;
                if (at5Var == null) {
                    at5Var = new at5(eg9Var, (byte) 1);
                    eg9Var.h = at5Var;
                }
                return at5Var.size();
            default:
                return ((eg9) bt5Var).e.c;
        }
    }
}
