package defpackage;
public final class os7 {
    public final char a;
    public final int b;
    public final os7 c;
    public final int d;

    public os7(char c, ly3 ly3Var, int i, os7 os7Var) {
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
        this.c = os7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(ly3Var.a[i].charset()).length;
        }
        if (os7Var == null) {
            i2 = 0;
        } else {
            i2 = os7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = os7Var != null ? length + os7Var.d : length;
    }
}
