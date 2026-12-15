package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class mwf {
    public static final Class a;
    public static final vwf b;
    public static final vwf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        vwf vwfVar = null;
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
                vwfVar = (vwf) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = vwfVar;
        c = new Object();
    }

    public static void a(int i, List list, tle tleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ztf ztfVar = (ztf) tleVar.a;
            int i2 = 0;
            if (z) {
                ztfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += ztf.o((intValue << 1) ^ (intValue >> 31));
                }
                ztfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    ztfVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                ztfVar.j(i << 3);
                ztfVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, tle tleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ztf ztfVar = (ztf) tleVar.a;
            int i2 = 0;
            if (z) {
                ztfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += ztf.p((longValue << 1) ^ (longValue >> 63));
                }
                ztfVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    ztfVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                ztfVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, tle tleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ztf ztfVar = (ztf) tleVar.a;
            int i2 = 0;
            if (z) {
                ztfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += ztf.o(((Integer) list.get(i4)).intValue());
                }
                ztfVar.j(i3);
                while (i2 < list.size()) {
                    ztfVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ztfVar.j(i << 3);
                ztfVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, tle tleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ztf ztfVar = (ztf) tleVar.a;
            int i2 = 0;
            if (z) {
                ztfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += ztf.p(((Long) list.get(i4)).longValue());
                }
                ztfVar.j(i3);
                while (i2 < list.size()) {
                    ztfVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ztfVar.k(i, ((Long) list.get(i2)).longValue());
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
        if (list instanceof ouf) {
            ouf oufVar = (ouf) list;
            int i2 = 0;
            while (i < size) {
                oufVar.i(i);
                i2 += ztf.m(oufVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ztf.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ztf.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ztf.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ouf) {
            ouf oufVar = (ouf) list;
            int i2 = 0;
            while (i < size) {
                oufVar.i(i);
                i2 += ztf.m(oufVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ztf.m(((Integer) list.get(i)).intValue());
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
        if (list instanceof rvf) {
            rvf rvfVar = (rvf) list;
            int i2 = 0;
            while (i < size) {
                rvfVar.i(i);
                i2 += ztf.p(rvfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ztf.p(((Long) list.get(i)).longValue());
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
        if (list instanceof ouf) {
            ouf oufVar = (ouf) list;
            int i2 = 0;
            while (i < size) {
                oufVar.i(i);
                int i3 = oufVar.b[i];
                i2 += ztf.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += ztf.o((intValue << 1) ^ (intValue >> 31));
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
        if (list instanceof rvf) {
            rvf rvfVar = (rvf) list;
            int i2 = 0;
            while (i < size) {
                rvfVar.i(i);
                long j = rvfVar.b[i];
                i2 += ztf.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += ztf.p((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof ouf) {
            ouf oufVar = (ouf) list;
            int i2 = 0;
            while (i < size) {
                oufVar.i(i);
                i2 += ztf.o(oufVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ztf.o(((Integer) list.get(i)).intValue());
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
        if (list instanceof rvf) {
            rvf rvfVar = (rvf) list;
            int i2 = 0;
            while (i < size) {
                rvfVar.i(i);
                i2 += ztf.p(rvfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ztf.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(vwf vwfVar, Object obj, Object obj2) {
        vwfVar.getClass();
        nuf nufVar = (nuf) obj;
        uwf uwfVar = nufVar.zzc;
        uwf uwfVar2 = ((nuf) obj2).zzc;
        uwf uwfVar3 = uwf.e;
        if (!uwfVar3.equals(uwfVar2)) {
            if (uwfVar3.equals(uwfVar)) {
                uwfVar.getClass();
                uwfVar2.getClass();
                int[] copyOf = Arrays.copyOf(uwfVar.a, 0);
                System.arraycopy(uwfVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(uwfVar.b, 0);
                System.arraycopy(uwfVar2.b, 0, copyOf2, 0, 0);
                uwfVar = new uwf(copyOf, copyOf2, true);
            } else {
                uwfVar.getClass();
                if (!uwfVar2.equals(uwfVar3)) {
                    if (uwfVar.d) {
                        System.arraycopy(uwfVar2.a, 0, uwfVar.a, 0, 0);
                        System.arraycopy(uwfVar2.b, 0, uwfVar.b, 0, 0);
                    } else {
                        zad.b();
                        return;
                    }
                }
            }
        }
        nufVar.zzc = uwfVar;
    }

    public static void p(int i, List list, tle tleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ztf ztfVar = (ztf) tleVar.a;
            int i2 = 0;
            if (z) {
                ztfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                ztfVar.j(i3);
                while (i2 < list.size()) {
                    ztfVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                ztfVar.j(i << 3);
                ztfVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, tle tleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ztf ztfVar = (ztf) tleVar.a;
            int i2 = 0;
            if (z) {
                ztfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                ztfVar.j(i3);
                while (i2 < list.size()) {
                    ztfVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ztfVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, tle tleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ztf ztfVar = (ztf) tleVar.a;
            int i2 = 0;
            if (z) {
                ztfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += ztf.m(((Integer) list.get(i4)).intValue());
                }
                ztfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        ztfVar.j(intValue);
                    } else {
                        ztfVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                ztfVar.j(i << 3);
                if (intValue2 >= 0) {
                    ztfVar.j(intValue2);
                } else {
                    ztfVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, tle tleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ztf ztfVar = (ztf) tleVar.a;
            int i2 = 0;
            if (z) {
                ztfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                ztfVar.j(i3);
                while (i2 < list.size()) {
                    ztfVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ztfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, tle tleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ztf ztfVar = (ztf) tleVar.a;
            int i2 = 0;
            if (z) {
                ztfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                ztfVar.j(i3);
                while (i2 < list.size()) {
                    ztfVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ztfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, tle tleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ztf ztfVar = (ztf) tleVar.a;
            int i2 = 0;
            if (z) {
                ztfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                ztfVar.j(i3);
                while (i2 < list.size()) {
                    ztfVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ztfVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, tle tleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ztf ztfVar = (ztf) tleVar.a;
            int i2 = 0;
            if (z) {
                ztfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += ztf.m(((Integer) list.get(i4)).intValue());
                }
                ztfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        ztfVar.j(intValue);
                    } else {
                        ztfVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                ztfVar.j(i << 3);
                if (intValue2 >= 0) {
                    ztfVar.j(intValue2);
                } else {
                    ztfVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, tle tleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ztf ztfVar = (ztf) tleVar.a;
            int i2 = 0;
            if (z) {
                ztfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += ztf.p(((Long) list.get(i4)).longValue());
                }
                ztfVar.j(i3);
                while (i2 < list.size()) {
                    ztfVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ztfVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, tle tleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ztf ztfVar = (ztf) tleVar.a;
            int i2 = 0;
            if (z) {
                ztfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                ztfVar.j(i3);
                while (i2 < list.size()) {
                    ztfVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ztfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, tle tleVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ztf ztfVar = (ztf) tleVar.a;
            int i2 = 0;
            if (z) {
                ztfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                ztfVar.j(i3);
                while (i2 < list.size()) {
                    ztfVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ztfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
