package defpackage;
public final class ue6 {
    public final Object a;
    public w41 b = new w41();
    public boolean c;
    public boolean d;

    public ue6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ue6.class == obj.getClass()) {
            return this.a.equals(((ue6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
