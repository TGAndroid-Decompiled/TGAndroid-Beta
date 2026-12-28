package defpackage;
public abstract class eqg {
    public static final int a(du duVar, Object obj, int i) {
        int i2 = duVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int b = uy5.b(i2, i, duVar.a);
            if (b < 0 || uy5.a(obj, duVar.b[b])) {
                return b;
            }
            int i3 = b + 1;
            while (i3 < i2 && duVar.a[i3] == i) {
                if (uy5.a(obj, duVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = b - 1; i4 >= 0 && duVar.a[i4] == i; i4--) {
                if (uy5.a(obj, duVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            sh.c();
            return 0;
        }
    }
}
