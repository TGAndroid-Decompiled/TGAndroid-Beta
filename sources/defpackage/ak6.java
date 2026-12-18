package defpackage;
public final class ak6 {
    public final Object a;
    public n51 b = new n51();
    public boolean c;
    public boolean d;

    public ak6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ak6.class == obj.getClass()) {
            return this.a.equals(((ak6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
