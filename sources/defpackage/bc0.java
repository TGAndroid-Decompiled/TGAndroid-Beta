package defpackage;
public final class bc0 {
    public dc0 a;
    public String b;
    public String c;
    public long d;
    public byte e;

    public final cc0 a() {
        dc0 dc0Var;
        String str;
        String str2;
        if (this.e == 1 && (dc0Var = this.a) != null && (str = this.b) != null && (str2 = this.c) != null) {
            return new cc0(dc0Var, str, str2, this.d);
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
        qac.g(yw2.o("Missing required properties:", sb));
        return null;
    }
}
