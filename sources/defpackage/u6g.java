package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class u6g {
    public static final Class a;
    public static final d7g b;
    public static final d7g c;

    static {
        Class<?> cls;
        Class<?> cls2;
        d7g d7gVar = null;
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
                d7gVar = (d7g) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = d7gVar;
        c = new Object();
    }

    public static void a(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            h4g h4gVar = (h4g) grdVar.b;
            int i2 = 0;
            if (z) {
                h4gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += h4g.o((intValue << 1) ^ (intValue >> 31));
                }
                h4gVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    h4gVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                h4gVar.j(i << 3);
                h4gVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            h4g h4gVar = (h4g) grdVar.b;
            int i2 = 0;
            if (z) {
                h4gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += h4g.p((longValue << 1) ^ (longValue >> 63));
                }
                h4gVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    h4gVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                h4gVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            h4g h4gVar = (h4g) grdVar.b;
            int i2 = 0;
            if (z) {
                h4gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += h4g.o(((Integer) list.get(i4)).intValue());
                }
                h4gVar.j(i3);
                while (i2 < list.size()) {
                    h4gVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                h4gVar.j(i << 3);
                h4gVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            h4g h4gVar = (h4g) grdVar.b;
            int i2 = 0;
            if (z) {
                h4gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += h4g.p(((Long) list.get(i4)).longValue());
                }
                h4gVar.j(i3);
                while (i2 < list.size()) {
                    h4gVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                h4gVar.k(i, ((Long) list.get(i2)).longValue());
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
        if (list instanceof w4g) {
            w4g w4gVar = (w4g) list;
            int i2 = 0;
            while (i < size) {
                w4gVar.g(i);
                i2 += h4g.m(w4gVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += h4g.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (h4g.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (h4g.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w4g) {
            w4g w4gVar = (w4g) list;
            int i2 = 0;
            while (i < size) {
                w4gVar.g(i);
                i2 += h4g.m(w4gVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += h4g.m(((Integer) list.get(i)).intValue());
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
        if (list instanceof z5g) {
            z5g z5gVar = (z5g) list;
            int i2 = 0;
            while (i < size) {
                z5gVar.g(i);
                i2 += h4g.p(z5gVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += h4g.p(((Long) list.get(i)).longValue());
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
        if (list instanceof w4g) {
            w4g w4gVar = (w4g) list;
            int i2 = 0;
            while (i < size) {
                w4gVar.g(i);
                int i3 = w4gVar.b[i];
                i2 += h4g.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += h4g.o((intValue << 1) ^ (intValue >> 31));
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
        if (list instanceof z5g) {
            z5g z5gVar = (z5g) list;
            int i2 = 0;
            while (i < size) {
                z5gVar.g(i);
                long j = z5gVar.b[i];
                i2 += h4g.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += h4g.p((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof w4g) {
            w4g w4gVar = (w4g) list;
            int i2 = 0;
            while (i < size) {
                w4gVar.g(i);
                i2 += h4g.o(w4gVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += h4g.o(((Integer) list.get(i)).intValue());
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
        if (list instanceof z5g) {
            z5g z5gVar = (z5g) list;
            int i2 = 0;
            while (i < size) {
                z5gVar.g(i);
                i2 += h4g.p(z5gVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += h4g.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(d7g d7gVar, Object obj, Object obj2) {
        d7gVar.getClass();
        v4g v4gVar = (v4g) obj;
        c7g c7gVar = v4gVar.zzc;
        c7g c7gVar2 = ((v4g) obj2).zzc;
        c7g c7gVar3 = c7g.e;
        if (!c7gVar3.equals(c7gVar2)) {
            if (c7gVar3.equals(c7gVar)) {
                c7gVar.getClass();
                c7gVar2.getClass();
                int[] copyOf = Arrays.copyOf(c7gVar.a, 0);
                System.arraycopy(c7gVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(c7gVar.b, 0);
                System.arraycopy(c7gVar2.b, 0, copyOf2, 0, 0);
                c7gVar = new c7g(copyOf, copyOf2, true);
            } else {
                c7gVar.getClass();
                if (!c7gVar2.equals(c7gVar3)) {
                    if (c7gVar.d) {
                        System.arraycopy(c7gVar2.a, 0, c7gVar.a, 0, 0);
                        System.arraycopy(c7gVar2.b, 0, c7gVar.b, 0, 0);
                    } else {
                        hpd.a();
                        return;
                    }
                }
            }
        }
        v4gVar.zzc = c7gVar;
    }

    public static void p(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            h4g h4gVar = (h4g) grdVar.b;
            int i2 = 0;
            if (z) {
                h4gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                h4gVar.j(i3);
                while (i2 < list.size()) {
                    h4gVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                h4gVar.j(i << 3);
                h4gVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            h4g h4gVar = (h4g) grdVar.b;
            int i2 = 0;
            if (z) {
                h4gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                h4gVar.j(i3);
                while (i2 < list.size()) {
                    h4gVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                h4gVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            h4g h4gVar = (h4g) grdVar.b;
            int i2 = 0;
            if (z) {
                h4gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += h4g.m(((Integer) list.get(i4)).intValue());
                }
                h4gVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        h4gVar.j(intValue);
                    } else {
                        h4gVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                h4gVar.j(i << 3);
                if (intValue2 >= 0) {
                    h4gVar.j(intValue2);
                } else {
                    h4gVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            h4g h4gVar = (h4g) grdVar.b;
            int i2 = 0;
            if (z) {
                h4gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                h4gVar.j(i3);
                while (i2 < list.size()) {
                    h4gVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                h4gVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            h4g h4gVar = (h4g) grdVar.b;
            int i2 = 0;
            if (z) {
                h4gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                h4gVar.j(i3);
                while (i2 < list.size()) {
                    h4gVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                h4gVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            h4g h4gVar = (h4g) grdVar.b;
            int i2 = 0;
            if (z) {
                h4gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                h4gVar.j(i3);
                while (i2 < list.size()) {
                    h4gVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                h4gVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            h4g h4gVar = (h4g) grdVar.b;
            int i2 = 0;
            if (z) {
                h4gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += h4g.m(((Integer) list.get(i4)).intValue());
                }
                h4gVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        h4gVar.j(intValue);
                    } else {
                        h4gVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                h4gVar.j(i << 3);
                if (intValue2 >= 0) {
                    h4gVar.j(intValue2);
                } else {
                    h4gVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            h4g h4gVar = (h4g) grdVar.b;
            int i2 = 0;
            if (z) {
                h4gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += h4g.p(((Long) list.get(i4)).longValue());
                }
                h4gVar.j(i3);
                while (i2 < list.size()) {
                    h4gVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                h4gVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            h4g h4gVar = (h4g) grdVar.b;
            int i2 = 0;
            if (z) {
                h4gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                h4gVar.j(i3);
                while (i2 < list.size()) {
                    h4gVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                h4gVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, grd grdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            h4g h4gVar = (h4g) grdVar.b;
            int i2 = 0;
            if (z) {
                h4gVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                h4gVar.j(i3);
                while (i2 < list.size()) {
                    h4gVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                h4gVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
