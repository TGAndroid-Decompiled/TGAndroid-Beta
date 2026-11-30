package defpackage;
public final class mh7 {
    public final char a;
    public final int b;
    public final mh7 c;
    public final int d;

    public mh7(char c, ht3 ht3Var, int i, mh7 mh7Var) {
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
        this.c = mh7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(ht3Var.a[i].charset()).length;
        }
        if (mh7Var == null) {
            i2 = 0;
        } else {
            i2 = mh7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = mh7Var != null ? length + mh7Var.d : length;
    }
}
