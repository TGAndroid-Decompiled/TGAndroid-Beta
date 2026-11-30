package defpackage;
public final class br5 extends er5 {
    public final byte d;
    public final cr5 e;

    public br5(cr5 cr5Var, byte b) {
        this.d = b;
        this.e = cr5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        cr5 cr5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof yt7) {
                    yt7 yt7Var = (yt7) obj;
                    if (yt7Var.a() > 0) {
                        if (((ed9) cr5Var).e.b(yt7Var.a) == yt7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((ed9) cr5Var).contains(obj);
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
    public final tdc iterator() {
        return h().listIterator(0);
    }

    @Override
    public final sq5 r() {
        return new qr5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        cr5 cr5Var = this.e;
        switch (b) {
            case 0:
                ed9 ed9Var = (ed9) cr5Var;
                br5 br5Var = ed9Var.h;
                if (br5Var == null) {
                    br5Var = new br5(ed9Var, (byte) 1);
                    ed9Var.h = br5Var;
                }
                return br5Var.size();
            default:
                return ((ed9) cr5Var).e.c;
        }
    }
}
