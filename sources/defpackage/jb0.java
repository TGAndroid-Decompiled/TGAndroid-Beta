package defpackage;
public final class jb0 {
    public lb0 a;
    public String b;
    public String c;
    public long d;
    public byte e;

    public final kb0 a() {
        lb0 lb0Var;
        String str;
        String str2;
        if (this.e == 1 && (lb0Var = this.a) != null && (str = this.b) != null && (str2 = this.c) != null) {
            return new kb0(lb0Var, str, str2, this.d);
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
        vce.b(du2.o("Missing required properties:", sb));
        return null;
    }
}
