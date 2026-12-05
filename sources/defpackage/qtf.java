package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class qtf {
    public static final Class a;
    public static final ztf b;
    public static final ztf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        ztf ztfVar = null;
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
                ztfVar = (ztf) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = ztfVar;
        c = new Object();
    }

    public static void a(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            drf drfVar = (drf) wydVar.a;
            int i2 = 0;
            if (z) {
                drfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += drf.o((intValue << 1) ^ (intValue >> 31));
                }
                drfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    drfVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                drfVar.j(i << 3);
                drfVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            drf drfVar = (drf) wydVar.a;
            int i2 = 0;
            if (z) {
                drfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += drf.p((longValue << 1) ^ (longValue >> 63));
                }
                drfVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    drfVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                drfVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            drf drfVar = (drf) wydVar.a;
            int i2 = 0;
            if (z) {
                drfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += drf.o(((Integer) list.get(i4)).intValue());
                }
                drfVar.j(i3);
                while (i2 < list.size()) {
                    drfVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                drfVar.j(i << 3);
                drfVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            drf drfVar = (drf) wydVar.a;
            int i2 = 0;
            if (z) {
                drfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += drf.p(((Long) list.get(i4)).longValue());
                }
                drfVar.j(i3);
                while (i2 < list.size()) {
                    drfVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                drfVar.k(i, ((Long) list.get(i2)).longValue());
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
        if (list instanceof srf) {
            srf srfVar = (srf) list;
            int i2 = 0;
            while (i < size) {
                srfVar.i(i);
                i2 += drf.m(srfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += drf.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (drf.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (drf.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof srf) {
            srf srfVar = (srf) list;
            int i2 = 0;
            while (i < size) {
                srfVar.i(i);
                i2 += drf.m(srfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += drf.m(((Integer) list.get(i)).intValue());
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
        if (list instanceof vsf) {
            vsf vsfVar = (vsf) list;
            int i2 = 0;
            while (i < size) {
                vsfVar.i(i);
                i2 += drf.p(vsfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += drf.p(((Long) list.get(i)).longValue());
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
        if (list instanceof srf) {
            srf srfVar = (srf) list;
            int i2 = 0;
            while (i < size) {
                srfVar.i(i);
                int i3 = srfVar.b[i];
                i2 += drf.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += drf.o((intValue << 1) ^ (intValue >> 31));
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
        if (list instanceof vsf) {
            vsf vsfVar = (vsf) list;
            int i2 = 0;
            while (i < size) {
                vsfVar.i(i);
                long j = vsfVar.b[i];
                i2 += drf.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += drf.p((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof srf) {
            srf srfVar = (srf) list;
            int i2 = 0;
            while (i < size) {
                srfVar.i(i);
                i2 += drf.o(srfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += drf.o(((Integer) list.get(i)).intValue());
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
        if (list instanceof vsf) {
            vsf vsfVar = (vsf) list;
            int i2 = 0;
            while (i < size) {
                vsfVar.i(i);
                i2 += drf.p(vsfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += drf.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(ztf ztfVar, Object obj, Object obj2) {
        ztfVar.getClass();
        rrf rrfVar = (rrf) obj;
        ytf ytfVar = rrfVar.zzc;
        ytf ytfVar2 = ((rrf) obj2).zzc;
        ytf ytfVar3 = ytf.e;
        if (!ytfVar3.equals(ytfVar2)) {
            if (ytfVar3.equals(ytfVar)) {
                ytfVar.getClass();
                ytfVar2.getClass();
                int[] copyOf = Arrays.copyOf(ytfVar.a, 0);
                System.arraycopy(ytfVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(ytfVar.b, 0);
                System.arraycopy(ytfVar2.b, 0, copyOf2, 0, 0);
                ytfVar = new ytf(copyOf, copyOf2, true);
            } else {
                ytfVar.getClass();
                if (!ytfVar2.equals(ytfVar3)) {
                    if (ytfVar.d) {
                        System.arraycopy(ytfVar2.a, 0, ytfVar.a, 0, 0);
                        System.arraycopy(ytfVar2.b, 0, ytfVar.b, 0, 0);
                    } else {
                        b8d.b();
                        return;
                    }
                }
            }
        }
        rrfVar.zzc = ytfVar;
    }

    public static void p(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            drf drfVar = (drf) wydVar.a;
            int i2 = 0;
            if (z) {
                drfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                drfVar.j(i3);
                while (i2 < list.size()) {
                    drfVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                drfVar.j(i << 3);
                drfVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            drf drfVar = (drf) wydVar.a;
            int i2 = 0;
            if (z) {
                drfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                drfVar.j(i3);
                while (i2 < list.size()) {
                    drfVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                drfVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            drf drfVar = (drf) wydVar.a;
            int i2 = 0;
            if (z) {
                drfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += drf.m(((Integer) list.get(i4)).intValue());
                }
                drfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        drfVar.j(intValue);
                    } else {
                        drfVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                drfVar.j(i << 3);
                if (intValue2 >= 0) {
                    drfVar.j(intValue2);
                } else {
                    drfVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            drf drfVar = (drf) wydVar.a;
            int i2 = 0;
            if (z) {
                drfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                drfVar.j(i3);
                while (i2 < list.size()) {
                    drfVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                drfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            drf drfVar = (drf) wydVar.a;
            int i2 = 0;
            if (z) {
                drfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                drfVar.j(i3);
                while (i2 < list.size()) {
                    drfVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                drfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            drf drfVar = (drf) wydVar.a;
            int i2 = 0;
            if (z) {
                drfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                drfVar.j(i3);
                while (i2 < list.size()) {
                    drfVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                drfVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            drf drfVar = (drf) wydVar.a;
            int i2 = 0;
            if (z) {
                drfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += drf.m(((Integer) list.get(i4)).intValue());
                }
                drfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        drfVar.j(intValue);
                    } else {
                        drfVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                drfVar.j(i << 3);
                if (intValue2 >= 0) {
                    drfVar.j(intValue2);
                } else {
                    drfVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            drf drfVar = (drf) wydVar.a;
            int i2 = 0;
            if (z) {
                drfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += drf.p(((Long) list.get(i4)).longValue());
                }
                drfVar.j(i3);
                while (i2 < list.size()) {
                    drfVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                drfVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            drf drfVar = (drf) wydVar.a;
            int i2 = 0;
            if (z) {
                drfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                drfVar.j(i3);
                while (i2 < list.size()) {
                    drfVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                drfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, wyd wydVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            drf drfVar = (drf) wydVar.a;
            int i2 = 0;
            if (z) {
                drfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                drfVar.j(i3);
                while (i2 < list.size()) {
                    drfVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                drfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
