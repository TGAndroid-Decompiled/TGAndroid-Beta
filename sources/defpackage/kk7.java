package defpackage;
public final class kk7 {
    public final char a;
    public final int b;
    public final kk7 c;
    public final int d;

    public kk7(char c, av3 av3Var, int i, kk7 kk7Var) {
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
        this.c = kk7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(av3Var.a[i].charset()).length;
        }
        if (kk7Var == null) {
            i2 = 0;
        } else {
            i2 = kk7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = kk7Var != null ? length + kk7Var.d : length;
    }
}
