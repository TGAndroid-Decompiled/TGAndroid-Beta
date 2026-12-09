package defpackage;
public final class hm7 {
    public final char a;
    public final int b;
    public final hm7 c;
    public final int d;

    public hm7(char c, jv3 jv3Var, int i, hm7 hm7Var) {
        char c2;
        int length;
        int i2;
        if (c == 65535) {
            c2 = 1000;
        } else {
            c2 = c;
        }
        this.a = c2;
        this.b = i;
        this.c = hm7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(jv3Var.a[i].charset()).length;
        }
        if (hm7Var == null) {
            i2 = 0;
        } else {
            i2 = hm7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = hm7Var != null ? length + hm7Var.d : length;
    }
}
