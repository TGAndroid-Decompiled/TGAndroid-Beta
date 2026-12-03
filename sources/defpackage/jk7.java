package defpackage;
public final class jk7 {
    public final char a;
    public final int b;
    public final jk7 c;
    public final int d;

    public jk7(char c, zu3 zu3Var, int i, jk7 jk7Var) {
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
        this.c = jk7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(zu3Var.a[i].charset()).length;
        }
        if (jk7Var == null) {
            i2 = 0;
        } else {
            i2 = jk7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = jk7Var != null ? length + jk7Var.d : length;
    }
}
