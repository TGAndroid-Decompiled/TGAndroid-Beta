package defpackage;
public final class ba0 {
    public long a;
    public String b;
    public ea0 c;
    public oa0 d;
    public pa0 e;
    public ta0 f;
    public byte g;

    public final ca0 a() {
        String str;
        ea0 ea0Var;
        oa0 oa0Var;
        if (this.g == 1 && (str = this.b) != null && (ea0Var = this.c) != null && (oa0Var = this.d) != null) {
            return new ca0(this.a, str, ea0Var, oa0Var, this.e, this.f);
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
        vrb.b(zu2.m("Missing required properties:", sb));
        return null;
    }
}
