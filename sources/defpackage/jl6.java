package defpackage;
public final class jl6 {
    public final Object a;
    public n61 b = new n61();
    public boolean c;
    public boolean d;

    public jl6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jl6.class == obj.getClass()) {
            return this.a.equals(((jl6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
