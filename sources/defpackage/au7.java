package defpackage;
public final class au7 {
    public final char a;
    public final int b;
    public final au7 c;
    public final int d;

    public au7(char c, tz3 tz3Var, int i, au7 au7Var) {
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
        this.c = au7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(tz3Var.a[i].charset()).length;
        }
        if (au7Var == null) {
            i2 = 0;
        } else {
            i2 = au7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = au7Var != null ? length + au7Var.d : length;
    }
}
