package defpackage;
public final class pj7 {
    public final char a;
    public final int b;
    public final pj7 c;
    public final int d;

    public pj7(char c, fu3 fu3Var, int i, pj7 pj7Var) {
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
        this.c = pj7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(fu3Var.a[i].charset()).length;
        }
        if (pj7Var == null) {
            i2 = 0;
        } else {
            i2 = pj7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = pj7Var != null ? length + pj7Var.d : length;
    }
}
