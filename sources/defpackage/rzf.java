package defpackage;
public abstract class rzf {
    public static final int a(ru ruVar, Object obj, int i) {
        int i2 = ruVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int b = i46.b(i2, i, ruVar.a);
            if (b < 0 || i46.a(obj, ruVar.b[b])) {
                return b;
            }
            int i3 = b + 1;
            while (i3 < i2 && ruVar.a[i3] == i) {
                if (i46.a(obj, ruVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = b - 1; i4 >= 0 && ruVar.a[i4] == i; i4--) {
                if (i46.a(obj, ruVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            vh.b();
            return 0;
        }
    }
}
