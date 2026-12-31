package defpackage;
public abstract class n1h {
    public static final int a(eu euVar, Object obj, int i) {
        int i2 = euVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int b = lv5.b(i2, i, euVar.a);
            if (b < 0 || lv5.a(obj, euVar.b[b])) {
                return b;
            }
            int i3 = b + 1;
            while (i3 < i2 && euVar.a[i3] == i) {
                if (lv5.a(obj, euVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = b - 1; i4 >= 0 && euVar.a[i4] == i; i4--) {
                if (lv5.a(obj, euVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            uh.c();
            return 0;
        }
    }
}
