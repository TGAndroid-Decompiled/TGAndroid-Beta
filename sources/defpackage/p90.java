package defpackage;
public final class p90 {
    public long a;
    public String b;
    public s90 c;
    public ca0 d;
    public da0 e;
    public ha0 f;
    public byte g;

    public final q90 a() {
        String str;
        s90 s90Var;
        ca0 ca0Var;
        if (this.g == 1 && (str = this.b) != null && (s90Var = this.c) != null && (ca0Var = this.d) != null) {
            return new q90(this.a, str, s90Var, ca0Var, this.e, this.f);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.g & 1) == 0) {
            sb.append(" timestamp");
        }
        if (this.b == null) {
            sb.append(" type");
        }
        if (this.c == null) {
            sb.append(" app");
        }
        if (this.d == null) {
            sb.append(" device");
        }
        jnb.g(wt2.o("Missing required properties:", sb));
        return null;
    }
}
