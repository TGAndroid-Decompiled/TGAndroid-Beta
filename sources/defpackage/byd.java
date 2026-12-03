package defpackage;
public abstract class byd {
    public static final int a(et etVar, Object obj, int i) {
        int i2 = etVar.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int a = rs3.a(i2, i, etVar.a);
            if (a < 0 || qv5.a(obj, etVar.b[a])) {
                return a;
            }
            int i3 = a + 1;
            while (i3 < i2 && etVar.a[i3] == i) {
                if (qv5.a(obj, etVar.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = a - 1; i4 >= 0 && etVar.a[i4] == i; i4--) {
                if (qv5.a(obj, etVar.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            jg.b();
            return 0;
        }
    }
}
