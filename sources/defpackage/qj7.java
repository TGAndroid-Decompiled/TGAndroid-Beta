package defpackage;
public final class qj7 {
    public final char a;
    public final int b;
    public final qj7 c;
    public final int d;

    public qj7(char c, fu3 fu3Var, int i, qj7 qj7Var) {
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
        this.c = qj7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(fu3Var.a[i].charset()).length;
        }
        if (qj7Var == null) {
            i2 = 0;
        } else {
            i2 = qj7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = qj7Var != null ? length + qj7Var.d : length;
    }
}
