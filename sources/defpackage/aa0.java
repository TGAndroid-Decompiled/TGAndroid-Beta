package defpackage;
public final class aa0 {
    public long a;
    public String b;
    public da0 c;
    public na0 d;
    public oa0 e;
    public sa0 f;
    public byte g;

    public final ba0 a() {
        String str;
        da0 da0Var;
        na0 na0Var;
        if (this.g == 1 && (str = this.b) != null && (da0Var = this.c) != null && (na0Var = this.d) != null) {
            return new ba0(this.a, str, da0Var, na0Var, this.e, this.f);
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
        xpb.d(ku2.n("Missing required properties:", sb));
        return null;
    }
}
