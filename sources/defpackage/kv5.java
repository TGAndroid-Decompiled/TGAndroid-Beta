package defpackage;
public final class kv5 extends nv5 {
    public final byte d;
    public final lv5 e;

    public kv5(lv5 lv5Var, byte b) {
        this.d = b;
        this.e = lv5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        lv5 lv5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof ez7) {
                    ez7 ez7Var = (ez7) obj;
                    if (ez7Var.a() > 0) {
                        if (((ri9) lv5Var).e.b(ez7Var.a) == ez7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((ri9) lv5Var).contains(obj);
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
    public final fkc iterator() {
        return h().listIterator(0);
    }

    @Override
    public final bv5 r() {
        return new zv5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        lv5 lv5Var = this.e;
        switch (b) {
            case 0:
                ri9 ri9Var = (ri9) lv5Var;
                kv5 kv5Var = ri9Var.h;
                if (kv5Var == null) {
                    kv5Var = new kv5(ri9Var, (byte) 1);
                    ri9Var.h = kv5Var;
                }
                return kv5Var.size();
            default:
                return ((ri9) lv5Var).e.c;
        }
    }
}
