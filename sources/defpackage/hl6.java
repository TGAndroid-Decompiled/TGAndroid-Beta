package defpackage;
public final class hl6 {
    public final Object a;
    public l61 b = new l61();
    public boolean c;
    public boolean d;

    public hl6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hl6.class == obj.getClass()) {
            return this.a.equals(((hl6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
