package defpackage;
public final class bl7 {
    public final char a;
    public final int b;
    public final bl7 c;
    public final int d;

    public bl7(char c, fv3 fv3Var, int i, bl7 bl7Var) {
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
        this.c = bl7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(fv3Var.a[i].charset()).length;
        }
        if (bl7Var == null) {
            i2 = 0;
        } else {
            i2 = bl7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = bl7Var != null ? length + bl7Var.d : length;
    }
}
