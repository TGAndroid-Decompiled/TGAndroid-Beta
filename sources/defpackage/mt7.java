package defpackage;
public final class mt7 {
    public final char a;
    public final int b;
    public final mt7 c;
    public final int d;

    public mt7(char c, rz3 rz3Var, int i, mt7 mt7Var) {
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
        this.c = mt7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(rz3Var.a[i].charset()).length;
        }
        if (mt7Var == null) {
            i2 = 0;
        } else {
            i2 = mt7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = mt7Var != null ? length + mt7Var.d : length;
    }
}
