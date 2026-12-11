package defpackage;
public abstract class h0e {
    public static final int a(qt qtVar, Object obj, int i) {
        int i2 = qtVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = ys3.a(i2, i, qtVar.a);
            if (a < 0 || fx5.a(obj, qtVar.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && qtVar.a[i3] == i) {
                if (fx5.a(obj, qtVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && qtVar.a[i4] == i; i4--) {
                if (fx5.a(obj, qtVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            ug.b();
            return 0;
        }
    }
}
