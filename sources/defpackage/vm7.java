package defpackage;
public final class vm7 {
    public final char a;
    public final int b;
    public final vm7 c;
    public final int d;

    public vm7(char c, yv3 yv3Var, int i, vm7 vm7Var) {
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
        this.c = vm7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(yv3Var.a[i].charset()).length;
        }
        if (vm7Var == null) {
            i2 = 0;
        } else {
            i2 = vm7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = vm7Var != null ? length + vm7Var.d : length;
    }
}
