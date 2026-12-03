package defpackage;
public final class ac6 {
    public final Object a;
    public l41 b = new l41();
    public boolean c;
    public boolean d;

    public ac6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ac6.class == obj.getClass()) {
            return this.a.equals(((ac6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
