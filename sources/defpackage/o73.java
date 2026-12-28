package defpackage;
public final class o73 extends q73 {
    public static final o73 c = new o73("", (byte) 0);
    public static final o73 d = new o73("", (byte) 1);
    public final byte b;

    public o73(Comparable comparable, byte b) {
        super(comparable);
        this.b = b;
    }

    @Override
    public final int a(q73 q73Var) {
        switch (this.b) {
            case 0:
                if (q73Var == this) {
                    return 0;
                }
                return 1;
            case 1:
                if (q73Var == this) {
                    return 0;
                }
                return -1;
            default:
                return super.compareTo(q73Var);
        }
    }

    @Override
    public final void b(StringBuilder sb) {
        switch (this.b) {
            case 0:
                throw new AssertionError();
            case 1:
                sb.append("(-∞");
                return;
            default:
                sb.append('[');
                sb.append(this.a);
                return;
        }
    }

    @Override
    public final void c(StringBuilder sb) {
        switch (this.b) {
            case 0:
                sb.append("+∞)");
                return;
            case 1:
                throw new AssertionError();
            default:
                sb.append(this.a);
                sb.append(')');
                return;
        }
    }

    @Override
    public final int compareTo(Object obj) {
        switch (this.b) {
            case 0:
                if (((q73) obj) == this) {
                    return 0;
                }
                return 1;
            case 1:
                if (((q73) obj) == this) {
                    return 0;
                }
                return -1;
            default:
                return super.compareTo(obj);
        }
    }

    @Override
    public final Comparable d() {
        switch (this.b) {
            case 0:
                throw new IllegalStateException("range unbounded on this side");
            case 1:
                throw new IllegalStateException("range unbounded on this side");
            default:
                return super.d();
        }
    }

    @Override
    public final boolean e(Comparable comparable) {
        switch (this.b) {
            case 0:
                return false;
            case 1:
                return true;
            default:
                int i = ab9.c;
                if (this.a.compareTo(comparable) > 0) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int hashCode() {
        switch (this.b) {
            case 0:
                return System.identityHashCode(this);
            case 1:
                return System.identityHashCode(this);
            default:
                return this.a.hashCode();
        }
    }

    public final String toString() {
        switch (this.b) {
            case 0:
                return "+∞";
            case 1:
                return "-∞";
            default:
                return "\\" + this.a + "/";
        }
    }
}
