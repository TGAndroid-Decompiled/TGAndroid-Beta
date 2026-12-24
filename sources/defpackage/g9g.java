package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class g9g {
    public static final Class a;
    public static final p9g b;
    public static final p9g c;

    static {
        Class<?> cls;
        Class<?> cls2;
        p9g p9gVar = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                p9gVar = (p9g) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = p9gVar;
        c = new Object();
    }

    public static void a(int i, List list, vld vldVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            t6g t6gVar = (t6g) vldVar.b;
            int i2 = 0;
            if (z) {
                t6gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += t6g.o((intValue << 1) ^ (intValue >> 31));
                }
                t6gVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    t6gVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                t6gVar.j(i << 3);
                t6gVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, vld vldVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            t6g t6gVar = (t6g) vldVar.b;
            int i2 = 0;
            if (z) {
                t6gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += t6g.p((longValue << 1) ^ (longValue >> 63));
                }
                t6gVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    t6gVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                t6gVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, vld vldVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            t6g t6gVar = (t6g) vldVar.b;
            int i2 = 0;
            if (z) {
                t6gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += t6g.o(((Integer) list.get(i4)).intValue());
                }
                t6gVar.j(i3);
                while (i2 < list.size()) {
                    t6gVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                t6gVar.j(i << 3);
                t6gVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, vld vldVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            t6g t6gVar = (t6g) vldVar.b;
            int i2 = 0;
            if (z) {
                t6gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += t6g.p(((Long) list.get(i4)).longValue());
                }
                t6gVar.j(i3);
                while (i2 < list.size()) {
                    t6gVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                t6gVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i7g) {
            i7g i7gVar = (i7g) list;
            int i2 = 0;
            while (i < size) {
                i7gVar.g(i);
                i2 += t6g.m(i7gVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += t6g.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (t6g.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (t6g.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i7g) {
            i7g i7gVar = (i7g) list;
            int i2 = 0;
            while (i < size) {
                i7gVar.g(i);
                i2 += t6g.m(i7gVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += t6g.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof l8g) {
            l8g l8gVar = (l8g) list;
            int i2 = 0;
            while (i < size) {
                l8gVar.g(i);
                i2 += t6g.p(l8gVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += t6g.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i7g) {
            i7g i7gVar = (i7g) list;
            int i2 = 0;
            while (i < size) {
                i7gVar.g(i);
                int i3 = i7gVar.b[i];
                i2 += t6g.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += t6g.o((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static int l(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof l8g) {
            l8g l8gVar = (l8g) list;
            int i2 = 0;
            while (i < size) {
                l8gVar.g(i);
                long j = l8gVar.b[i];
                i2 += t6g.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += t6g.p((longValue << 1) ^ (longValue >> 63));
            i++;
        }
        return i3;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof i7g) {
            i7g i7gVar = (i7g) list;
            int i2 = 0;
            while (i < size) {
                i7gVar.g(i);
                i2 += t6g.o(i7gVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += t6g.o(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof l8g) {
            l8g l8gVar = (l8g) list;
            int i2 = 0;
            while (i < size) {
                l8gVar.g(i);
                i2 += t6g.p(l8gVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += t6g.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(p9g p9gVar, Object obj, Object obj2) {
        p9gVar.getClass();
        h7g h7gVar = (h7g) obj;
        o9g o9gVar = h7gVar.zzc;
        o9g o9gVar2 = ((h7g) obj2).zzc;
        o9g o9gVar3 = o9g.e;
        if (!o9gVar3.equals(o9gVar2)) {
            if (o9gVar3.equals(o9gVar)) {
                o9gVar.getClass();
                o9gVar2.getClass();
                int[] copyOf = Arrays.copyOf(o9gVar.a, 0);
                System.arraycopy(o9gVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(o9gVar.b, 0);
                System.arraycopy(o9gVar2.b, 0, copyOf2, 0, 0);
                o9gVar = new o9g(copyOf, copyOf2, true);
            } else {
                o9gVar.getClass();
                if (!o9gVar2.equals(o9gVar3)) {
                    if (o9gVar.d) {
                        System.arraycopy(o9gVar2.a, 0, o9gVar.a, 0, 0);
                        System.arraycopy(o9gVar2.b, 0, o9gVar.b, 0, 0);
                    } else {
                        uod.b();
                        return;
                    }
                }
            }
        }
        h7gVar.zzc = o9gVar;
    }

    public static void p(int i, List list, vld vldVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            t6g t6gVar = (t6g) vldVar.b;
            int i2 = 0;
            if (z) {
                t6gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                t6gVar.j(i3);
                while (i2 < list.size()) {
                    t6gVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                t6gVar.j(i << 3);
                t6gVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, vld vldVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            t6g t6gVar = (t6g) vldVar.b;
            int i2 = 0;
            if (z) {
                t6gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                t6gVar.j(i3);
                while (i2 < list.size()) {
                    t6gVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                t6gVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, vld vldVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            t6g t6gVar = (t6g) vldVar.b;
            int i2 = 0;
            if (z) {
                t6gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += t6g.m(((Integer) list.get(i4)).intValue());
                }
                t6gVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        t6gVar.j(intValue);
                    } else {
                        t6gVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                t6gVar.j(i << 3);
                if (intValue2 >= 0) {
                    t6gVar.j(intValue2);
                } else {
                    t6gVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, vld vldVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            t6g t6gVar = (t6g) vldVar.b;
            int i2 = 0;
            if (z) {
                t6gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                t6gVar.j(i3);
                while (i2 < list.size()) {
                    t6gVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                t6gVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, vld vldVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            t6g t6gVar = (t6g) vldVar.b;
            int i2 = 0;
            if (z) {
                t6gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                t6gVar.j(i3);
                while (i2 < list.size()) {
                    t6gVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                t6gVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, vld vldVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            t6g t6gVar = (t6g) vldVar.b;
            int i2 = 0;
            if (z) {
                t6gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                t6gVar.j(i3);
                while (i2 < list.size()) {
                    t6gVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                t6gVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, vld vldVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            t6g t6gVar = (t6g) vldVar.b;
            int i2 = 0;
            if (z) {
                t6gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += t6g.m(((Integer) list.get(i4)).intValue());
                }
                t6gVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        t6gVar.j(intValue);
                    } else {
                        t6gVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                t6gVar.j(i << 3);
                if (intValue2 >= 0) {
                    t6gVar.j(intValue2);
                } else {
                    t6gVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, vld vldVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            t6g t6gVar = (t6g) vldVar.b;
            int i2 = 0;
            if (z) {
                t6gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += t6g.p(((Long) list.get(i4)).longValue());
                }
                t6gVar.j(i3);
                while (i2 < list.size()) {
                    t6gVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                t6gVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, vld vldVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            t6g t6gVar = (t6g) vldVar.b;
            int i2 = 0;
            if (z) {
                t6gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                t6gVar.j(i3);
                while (i2 < list.size()) {
                    t6gVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                t6gVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, vld vldVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            t6g t6gVar = (t6g) vldVar.b;
            int i2 = 0;
            if (z) {
                t6gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                t6gVar.j(i3);
                while (i2 < list.size()) {
                    t6gVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                t6gVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
