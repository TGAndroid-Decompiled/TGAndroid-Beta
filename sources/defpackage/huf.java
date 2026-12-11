package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class huf {
    public static final Class a;
    public static final quf b;
    public static final quf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        quf qufVar = null;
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
                qufVar = (quf) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = qufVar;
        c = new Object();
    }

    public static void a(int i, List list, r6d r6dVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            urf urfVar = (urf) r6dVar.b;
            int i2 = 0;
            if (z) {
                urfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += urf.o((intValue << 1) ^ (intValue >> 31));
                }
                urfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    urfVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                urfVar.j(i << 3);
                urfVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, r6d r6dVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            urf urfVar = (urf) r6dVar.b;
            int i2 = 0;
            if (z) {
                urfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += urf.p((longValue << 1) ^ (longValue >> 63));
                }
                urfVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    urfVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                urfVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, r6d r6dVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            urf urfVar = (urf) r6dVar.b;
            int i2 = 0;
            if (z) {
                urfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += urf.o(((Integer) list.get(i4)).intValue());
                }
                urfVar.j(i3);
                while (i2 < list.size()) {
                    urfVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                urfVar.j(i << 3);
                urfVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, r6d r6dVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            urf urfVar = (urf) r6dVar.b;
            int i2 = 0;
            if (z) {
                urfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += urf.p(((Long) list.get(i4)).longValue());
                }
                urfVar.j(i3);
                while (i2 < list.size()) {
                    urfVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                urfVar.k(i, ((Long) list.get(i2)).longValue());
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
        if (list instanceof jsf) {
            jsf jsfVar = (jsf) list;
            int i2 = 0;
            while (i < size) {
                jsfVar.i(i);
                i2 += urf.m(jsfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += urf.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (urf.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (urf.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof jsf) {
            jsf jsfVar = (jsf) list;
            int i2 = 0;
            while (i < size) {
                jsfVar.i(i);
                i2 += urf.m(jsfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += urf.m(((Integer) list.get(i)).intValue());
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
        if (list instanceof mtf) {
            mtf mtfVar = (mtf) list;
            int i2 = 0;
            while (i < size) {
                mtfVar.i(i);
                i2 += urf.p(mtfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += urf.p(((Long) list.get(i)).longValue());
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
        if (list instanceof jsf) {
            jsf jsfVar = (jsf) list;
            int i2 = 0;
            while (i < size) {
                jsfVar.i(i);
                int i3 = jsfVar.b[i];
                i2 += urf.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += urf.o((intValue << 1) ^ (intValue >> 31));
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
        if (list instanceof mtf) {
            mtf mtfVar = (mtf) list;
            int i2 = 0;
            while (i < size) {
                mtfVar.i(i);
                long j = mtfVar.b[i];
                i2 += urf.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += urf.p((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof jsf) {
            jsf jsfVar = (jsf) list;
            int i2 = 0;
            while (i < size) {
                jsfVar.i(i);
                i2 += urf.o(jsfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += urf.o(((Integer) list.get(i)).intValue());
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
        if (list instanceof mtf) {
            mtf mtfVar = (mtf) list;
            int i2 = 0;
            while (i < size) {
                mtfVar.i(i);
                i2 += urf.p(mtfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += urf.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(quf qufVar, Object obj, Object obj2) {
        qufVar.getClass();
        isf isfVar = (isf) obj;
        puf pufVar = isfVar.zzc;
        puf pufVar2 = ((isf) obj2).zzc;
        puf pufVar3 = puf.e;
        if (!pufVar3.equals(pufVar2)) {
            if (pufVar3.equals(pufVar)) {
                pufVar.getClass();
                pufVar2.getClass();
                int[] copyOf = Arrays.copyOf(pufVar.a, 0);
                System.arraycopy(pufVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(pufVar.b, 0);
                System.arraycopy(pufVar2.b, 0, copyOf2, 0, 0);
                pufVar = new puf(copyOf, copyOf2, true);
            } else {
                pufVar.getClass();
                if (!pufVar2.equals(pufVar3)) {
                    if (pufVar.d) {
                        System.arraycopy(pufVar2.a, 0, pufVar.a, 0, 0);
                        System.arraycopy(pufVar2.b, 0, pufVar.b, 0, 0);
                    } else {
                        t8d.b();
                        return;
                    }
                }
            }
        }
        isfVar.zzc = pufVar;
    }

    public static void p(int i, List list, r6d r6dVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            urf urfVar = (urf) r6dVar.b;
            int i2 = 0;
            if (z) {
                urfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                urfVar.j(i3);
                while (i2 < list.size()) {
                    urfVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                urfVar.j(i << 3);
                urfVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, r6d r6dVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            urf urfVar = (urf) r6dVar.b;
            int i2 = 0;
            if (z) {
                urfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                urfVar.j(i3);
                while (i2 < list.size()) {
                    urfVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                urfVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, r6d r6dVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            urf urfVar = (urf) r6dVar.b;
            int i2 = 0;
            if (z) {
                urfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += urf.m(((Integer) list.get(i4)).intValue());
                }
                urfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        urfVar.j(intValue);
                    } else {
                        urfVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                urfVar.j(i << 3);
                if (intValue2 >= 0) {
                    urfVar.j(intValue2);
                } else {
                    urfVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, r6d r6dVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            urf urfVar = (urf) r6dVar.b;
            int i2 = 0;
            if (z) {
                urfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                urfVar.j(i3);
                while (i2 < list.size()) {
                    urfVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                urfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, r6d r6dVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            urf urfVar = (urf) r6dVar.b;
            int i2 = 0;
            if (z) {
                urfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                urfVar.j(i3);
                while (i2 < list.size()) {
                    urfVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                urfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, r6d r6dVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            urf urfVar = (urf) r6dVar.b;
            int i2 = 0;
            if (z) {
                urfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                urfVar.j(i3);
                while (i2 < list.size()) {
                    urfVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                urfVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, r6d r6dVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            urf urfVar = (urf) r6dVar.b;
            int i2 = 0;
            if (z) {
                urfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += urf.m(((Integer) list.get(i4)).intValue());
                }
                urfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        urfVar.j(intValue);
                    } else {
                        urfVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                urfVar.j(i << 3);
                if (intValue2 >= 0) {
                    urfVar.j(intValue2);
                } else {
                    urfVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, r6d r6dVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            urf urfVar = (urf) r6dVar.b;
            int i2 = 0;
            if (z) {
                urfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += urf.p(((Long) list.get(i4)).longValue());
                }
                urfVar.j(i3);
                while (i2 < list.size()) {
                    urfVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                urfVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, r6d r6dVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            urf urfVar = (urf) r6dVar.b;
            int i2 = 0;
            if (z) {
                urfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                urfVar.j(i3);
                while (i2 < list.size()) {
                    urfVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                urfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, r6d r6dVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            urf urfVar = (urf) r6dVar.b;
            int i2 = 0;
            if (z) {
                urfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                urfVar.j(i3);
                while (i2 < list.size()) {
                    urfVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                urfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
