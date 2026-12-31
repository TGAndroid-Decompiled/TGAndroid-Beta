package defpackage;

import java.nio.charset.CharsetEncoder;
public final class sj7 {
    public final int a;
    public final byte b;
    public final boolean c;
    public final int d;
    public final sj7 e;
    public final int f;

    public sj7(String str, int i, int i2, xu3 xu3Var, int i3, sj7 sj7Var) {
        boolean z;
        CharsetEncoder[] charsetEncoderArr = xu3Var.a;
        this.a = i;
        this.b = i2;
        int i4 = 1;
        if (i2 == 1 && str.charAt(i) == 65535) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        this.d = i3;
        this.e = sj7Var;
        if (!z) {
            if (i2 == 2) {
                i4 = str.substring(i, i + 2).getBytes(charsetEncoderArr[i3].charset()).length;
            } else {
                i4 = String.valueOf(str.charAt(i)).getBytes(charsetEncoderArr[i3].charset()).length;
            }
        }
        i4 = (sj7Var != null ? sj7Var.d : 0) != i3 ? i4 + 3 : i4;
        this.f = sj7Var != null ? i4 + sj7Var.f : i4;
    }
}
