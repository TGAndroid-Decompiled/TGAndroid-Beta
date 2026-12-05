package defpackage;
public final class vk7 {
    public final char a;
    public final int b;
    public final vk7 c;
    public final int d;

    public vk7(char c, bv3 bv3Var, int i, vk7 vk7Var) {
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
        this.c = vk7Var;
        if (c2 == 1000) {
            length = 1;
        } else {
            length = String.valueOf(c).getBytes(bv3Var.a[i].charset()).length;
        }
        if (vk7Var == null) {
            i2 = 0;
        } else {
            i2 = vk7Var.b;
        }
        length = i2 != i ? length + 3 : length;
        this.d = vk7Var != null ? length + vk7Var.d : length;
    }
}
