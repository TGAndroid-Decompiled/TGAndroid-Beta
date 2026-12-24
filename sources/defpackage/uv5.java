package defpackage;
public final class uv5 extends xv5 {
    public final byte d;
    public final vv5 e;

    public uv5(vv5 vv5Var, byte b) {
        this.d = b;
        this.e = vv5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        vv5 vv5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof i08) {
                    i08 i08Var = (i08) obj;
                    if (i08Var.a() > 0) {
                        if (((mk9) vv5Var).e.b(i08Var.a) == i08Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((mk9) vv5Var).contains(obj);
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
        return c().i(i, objArr);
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
    public final xmc iterator() {
        return c().listIterator(0);
    }

    @Override
    public final lv5 r() {
        return new jw5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        vv5 vv5Var = this.e;
        switch (b) {
            case 0:
                mk9 mk9Var = (mk9) vv5Var;
                uv5 uv5Var = mk9Var.h;
                if (uv5Var == null) {
                    uv5Var = new uv5(mk9Var, (byte) 1);
                    mk9Var.h = uv5Var;
                }
                return uv5Var.size();
            default:
                return ((mk9) vv5Var).e.c;
        }
    }
}
