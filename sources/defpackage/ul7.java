package defpackage;
public final class ul7 {
    public final char a;
    public final int b;
    public final ul7 c;
    public final int d;

    public ul7(char c, hv3 hv3Var, int i, ul7 ul7Var) {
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
        this.c = ul7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(hv3Var.a[i].charset()).length;
        }
        if (ul7Var == null) {
            i2 = 0;
        } else {
            i2 = ul7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = ul7Var != null ? length + ul7Var.d : length;
    }
}
