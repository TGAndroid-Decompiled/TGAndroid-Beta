package defpackage;
public final class ra3 extends ta3 {
    public static final ra3 c = new ra3("", (byte) 0);
    public static final ra3 d = new ra3("", (byte) 1);
    public final byte b;

    public ra3(Comparable comparable, byte b) {
        super(comparable);
        this.b = b;
    }

    @Override
    public final int a(ta3 ta3Var) {
        switch (this.b) {
            case 0:
                if (ta3Var == this) {
                    return 0;
                }
                return 1;
            case 1:
                if (ta3Var == this) {
                    return 0;
                }
                return -1;
            default:
                return super.compareTo(ta3Var);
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
                if (((ta3) obj) == this) {
                    return 0;
                }
                return 1;
            case 1:
                if (((ta3) obj) == this) {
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
                int i = gj9.c;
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
