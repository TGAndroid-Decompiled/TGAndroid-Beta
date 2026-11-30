package defpackage;
public final class pi7 {
    public final char a;
    public final int b;
    public final pi7 c;
    public final int d;

    public pi7(char c, lt3 lt3Var, int i, pi7 pi7Var) {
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
        this.c = pi7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(lt3Var.a[i].charset()).length;
        }
        if (pi7Var == null) {
            i2 = 0;
        } else {
            i2 = pi7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = pi7Var != null ? length + pi7Var.d : length;
    }
}
