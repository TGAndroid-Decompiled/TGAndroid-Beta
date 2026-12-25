package defpackage;
public final class jl3 {
    public static final jl3 c = new jl3(new fo2((byte) 19));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = swc.a;
        d = "1";
        e = "2";
    }

    public jl3(fo2 fo2Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof jl3) {
                jl3 jl3Var = (jl3) obj;
                if (this.a == jl3Var.a && this.b == jl3Var.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((16337 + this.a) * 31) + this.b) * 31;
    }
}
