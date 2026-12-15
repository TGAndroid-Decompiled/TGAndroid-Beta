package defpackage;
public final class rm7 {
    public final char a;
    public final int b;
    public final rm7 c;
    public final int d;

    public rm7(char c, vv3 vv3Var, int i, rm7 rm7Var) {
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
        this.c = rm7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(vv3Var.a[i].charset()).length;
        }
        if (rm7Var == null) {
            i2 = 0;
        } else {
            i2 = rm7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = rm7Var != null ? length + rm7Var.d : length;
    }
}
