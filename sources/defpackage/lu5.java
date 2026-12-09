package defpackage;
public final class lu5 extends ou5 {
    public final byte d;
    public final mu5 e;

    public lu5(mu5 mu5Var, byte b) {
        this.d = b;
        this.e = mu5Var;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.d;
        mu5 mu5Var = this.e;
        switch (b) {
            case 0:
                if (obj instanceof oy7) {
                    oy7 oy7Var = (oy7) obj;
                    if (oy7Var.a() > 0) {
                        if (((sh9) mu5Var).e.b(oy7Var.a) == oy7Var.a()) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return ((sh9) mu5Var).contains(obj);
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
    public final lic iterator() {
        return h().listIterator(0);
    }

    @Override
    public final cu5 r() {
        return new av5(this);
    }

    @Override
    public final int size() {
        byte b = this.d;
        mu5 mu5Var = this.e;
        switch (b) {
            case 0:
                sh9 sh9Var = (sh9) mu5Var;
                lu5 lu5Var = sh9Var.h;
                if (lu5Var == null) {
                    lu5Var = new lu5(sh9Var, (byte) 1);
                    sh9Var.h = lu5Var;
                }
                return lu5Var.size();
            default:
                return ((sh9) mu5Var).e.c;
        }
    }
}
