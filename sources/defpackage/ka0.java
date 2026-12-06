package defpackage;
public final class ka0 {
    public ma0 a;
    public String b;
    public String c;
    public long d;
    public byte e;

    public final la0 a() {
        ma0 ma0Var;
        String str;
        String str2;
        if (this.e == 1 && (ma0Var = this.a) != null && (str = this.b) != null && (str2 = this.c) != null) {
            return new la0(ma0Var, str, str2, this.d);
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
        fpb.c(gu2.n("Missing required properties:", sb));
        return null;
    }
}
