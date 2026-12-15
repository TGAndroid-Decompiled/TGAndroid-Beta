package defpackage;
public final class um7 {
    public final char a;
    public final int b;
    public final um7 c;
    public final int d;

    public um7(char c, xv3 xv3Var, int i, um7 um7Var) {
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
        this.c = um7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(xv3Var.a[i].charset()).length;
        }
        if (um7Var == null) {
            i2 = 0;
        } else {
            i2 = um7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = um7Var != null ? length + um7Var.d : length;
    }
}
