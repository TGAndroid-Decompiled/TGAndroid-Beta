package defpackage;
public final class ha0 {
    public ja0 a;
    public String b;
    public String c;
    public long d;
    public byte e;

    public final ia0 a() {
        ja0 ja0Var;
        String str;
        String str2;
        if (this.e == 1 && (ja0Var = this.a) != null && (str = this.b) != null && (str2 = this.c) != null) {
            return new ia0(ja0Var, str, str2, this.d);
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
        okb.g(ht2.o("Missing required properties:", sb));
        return null;
    }
}
