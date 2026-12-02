package defpackage;
public final class ea0 {
    public ga0 a;
    public String b;
    public String c;
    public long d;
    public byte e;

    public final fa0 a() {
        ga0 ga0Var;
        String str;
        String str2;
        if (this.e == 1 && (ga0Var = this.a) != null && (str = this.b) != null && (str2 = this.c) != null) {
            return new fa0(ga0Var, str, str2, this.d);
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
        knb.g(wt2.o("Missing required properties:", sb));
        return null;
    }
}
