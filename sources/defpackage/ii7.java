package defpackage;
public final class ii7 {
    public final char a;
    public final int b;
    public final ii7 c;
    public final int d;

    public ii7(char c, gu3 gu3Var, int i, ii7 ii7Var) {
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
        this.c = ii7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(gu3Var.a[i].charset()).length;
        }
        if (ii7Var == null) {
            i2 = 0;
        } else {
            i2 = ii7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = ii7Var != null ? length + ii7Var.d : length;
    }
}
