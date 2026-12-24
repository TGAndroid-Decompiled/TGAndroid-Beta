package defpackage;
public final class if6 {
    public final Object a;
    public t41 b = new t41();
    public boolean c;
    public boolean d;

    public if6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && if6.class == obj.getClass()) {
            return this.a.equals(((if6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
