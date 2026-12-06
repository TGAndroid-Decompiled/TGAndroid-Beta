package defpackage;
public final class v90 {
    public long a;
    public String b;
    public y90 c;
    public ia0 d;
    public ja0 e;
    public na0 f;
    public byte g;

    public final w90 a() {
        String str;
        y90 y90Var;
        ia0 ia0Var;
        if (this.g == 1 && (str = this.b) != null && (y90Var = this.c) != null && (ia0Var = this.d) != null) {
            return new w90(this.a, str, y90Var, ia0Var, this.e, this.f);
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
        fpb.c(gu2.n("Missing required properties:", sb));
        return null;
    }
}
