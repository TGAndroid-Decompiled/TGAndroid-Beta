package defpackage;
public final class s90 {
    public long a;
    public String b;
    public v90 c;
    public fa0 d;
    public ga0 e;
    public ka0 f;
    public byte g;

    public final t90 a() {
        String str;
        v90 v90Var;
        fa0 fa0Var;
        if (this.g == 1 && (str = this.b) != null && (v90Var = this.c) != null && (fa0Var = this.d) != null) {
            return new t90(this.a, str, v90Var, fa0Var, this.e, this.f);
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
        okb.g(ht2.o("Missing required properties:", sb));
        return null;
    }
}
