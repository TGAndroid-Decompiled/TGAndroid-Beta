package defpackage;
public final class r90 {
    public t90 a;
    public String b;
    public String c;
    public long d;
    public byte e;

    public final s90 a() {
        t90 t90Var;
        String str;
        String str2;
        if (this.e == 1 && (t90Var = this.a) != null && (str = this.b) != null && (str2 = this.c) != null) {
            return new s90(t90Var, str, str2, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" rolloutVariant");
        }
        if (this.b == null) {
            sb.append(" parameterKey");
        }
        if (this.c == null) {
            sb.append(" parameterValue");
        }
        if ((this.e & 1) == 0) {
            sb.append(" templateVersion");
        }
        rmb.g(et2.n("Missing required properties:", sb));
        return null;
    }
}
