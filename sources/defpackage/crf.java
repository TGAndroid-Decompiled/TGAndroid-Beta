package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class crf {
    public static final Class a;
    public static final lrf b;
    public static final lrf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        lrf lrfVar = null;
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
                lrfVar = (lrf) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = lrfVar;
        c = new Object();
    }

    public static void a(int i, List list, kge kgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            pof pofVar = (pof) kgeVar.a;
            int i2 = 0;
            if (z) {
                pofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += pof.o((intValue << 1) ^ (intValue >> 31));
                }
                pofVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    pofVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                pofVar.j(i << 3);
                pofVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, kge kgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            pof pofVar = (pof) kgeVar.a;
            int i2 = 0;
            if (z) {
                pofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += pof.p((longValue << 1) ^ (longValue >> 63));
                }
                pofVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    pofVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                pofVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, kge kgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            pof pofVar = (pof) kgeVar.a;
            int i2 = 0;
            if (z) {
                pofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += pof.o(((Integer) list.get(i4)).intValue());
                }
                pofVar.j(i3);
                while (i2 < list.size()) {
                    pofVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                pofVar.j(i << 3);
                pofVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, kge kgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            pof pofVar = (pof) kgeVar.a;
            int i2 = 0;
            if (z) {
                pofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += pof.p(((Long) list.get(i4)).longValue());
                }
                pofVar.j(i3);
                while (i2 < list.size()) {
                    pofVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                pofVar.k(i, ((Long) list.get(i2)).longValue());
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
        if (list instanceof epf) {
            epf epfVar = (epf) list;
            int i2 = 0;
            while (i < size) {
                epfVar.i(i);
                i2 += pof.m(epfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += pof.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (pof.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (pof.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof epf) {
            epf epfVar = (epf) list;
            int i2 = 0;
            while (i < size) {
                epfVar.i(i);
                i2 += pof.m(epfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += pof.m(((Integer) list.get(i)).intValue());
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
        if (list instanceof hqf) {
            hqf hqfVar = (hqf) list;
            int i2 = 0;
            while (i < size) {
                hqfVar.i(i);
                i2 += pof.p(hqfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += pof.p(((Long) list.get(i)).longValue());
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
        if (list instanceof epf) {
            epf epfVar = (epf) list;
            int i2 = 0;
            while (i < size) {
                epfVar.i(i);
                int i3 = epfVar.b[i];
                i2 += pof.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += pof.o((intValue << 1) ^ (intValue >> 31));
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
        if (list instanceof hqf) {
            hqf hqfVar = (hqf) list;
            int i2 = 0;
            while (i < size) {
                hqfVar.i(i);
                long j = hqfVar.b[i];
                i2 += pof.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += pof.p((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof epf) {
            epf epfVar = (epf) list;
            int i2 = 0;
            while (i < size) {
                epfVar.i(i);
                i2 += pof.o(epfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += pof.o(((Integer) list.get(i)).intValue());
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
        if (list instanceof hqf) {
            hqf hqfVar = (hqf) list;
            int i2 = 0;
            while (i < size) {
                hqfVar.i(i);
                i2 += pof.p(hqfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += pof.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(lrf lrfVar, Object obj, Object obj2) {
        lrfVar.getClass();
        dpf dpfVar = (dpf) obj;
        krf krfVar = dpfVar.zzc;
        krf krfVar2 = ((dpf) obj2).zzc;
        krf krfVar3 = krf.e;
        if (!krfVar3.equals(krfVar2)) {
            if (krfVar3.equals(krfVar)) {
                krfVar.getClass();
                krfVar2.getClass();
                int[] copyOf = Arrays.copyOf(krfVar.a, 0);
                System.arraycopy(krfVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(krfVar.b, 0);
                System.arraycopy(krfVar2.b, 0, copyOf2, 0, 0);
                krfVar = new krf(copyOf, copyOf2, true);
            } else {
                krfVar.getClass();
                if (!krfVar2.equals(krfVar3)) {
                    if (krfVar.d) {
                        System.arraycopy(krfVar2.a, 0, krfVar.a, 0, 0);
                        System.arraycopy(krfVar2.b, 0, krfVar.b, 0, 0);
                    } else {
                        u5d.b();
                        return;
                    }
                }
            }
        }
        dpfVar.zzc = krfVar;
    }

    public static void p(int i, List list, kge kgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            pof pofVar = (pof) kgeVar.a;
            int i2 = 0;
            if (z) {
                pofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                pofVar.j(i3);
                while (i2 < list.size()) {
                    pofVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                pofVar.j(i << 3);
                pofVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, kge kgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            pof pofVar = (pof) kgeVar.a;
            int i2 = 0;
            if (z) {
                pofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                pofVar.j(i3);
                while (i2 < list.size()) {
                    pofVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                pofVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, kge kgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            pof pofVar = (pof) kgeVar.a;
            int i2 = 0;
            if (z) {
                pofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += pof.m(((Integer) list.get(i4)).intValue());
                }
                pofVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        pofVar.j(intValue);
                    } else {
                        pofVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                pofVar.j(i << 3);
                if (intValue2 >= 0) {
                    pofVar.j(intValue2);
                } else {
                    pofVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, kge kgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            pof pofVar = (pof) kgeVar.a;
            int i2 = 0;
            if (z) {
                pofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                pofVar.j(i3);
                while (i2 < list.size()) {
                    pofVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                pofVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, kge kgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            pof pofVar = (pof) kgeVar.a;
            int i2 = 0;
            if (z) {
                pofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                pofVar.j(i3);
                while (i2 < list.size()) {
                    pofVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                pofVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, kge kgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            pof pofVar = (pof) kgeVar.a;
            int i2 = 0;
            if (z) {
                pofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                pofVar.j(i3);
                while (i2 < list.size()) {
                    pofVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                pofVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, kge kgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            pof pofVar = (pof) kgeVar.a;
            int i2 = 0;
            if (z) {
                pofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += pof.m(((Integer) list.get(i4)).intValue());
                }
                pofVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        pofVar.j(intValue);
                    } else {
                        pofVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                pofVar.j(i << 3);
                if (intValue2 >= 0) {
                    pofVar.j(intValue2);
                } else {
                    pofVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, kge kgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            pof pofVar = (pof) kgeVar.a;
            int i2 = 0;
            if (z) {
                pofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += pof.p(((Long) list.get(i4)).longValue());
                }
                pofVar.j(i3);
                while (i2 < list.size()) {
                    pofVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                pofVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, kge kgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            pof pofVar = (pof) kgeVar.a;
            int i2 = 0;
            if (z) {
                pofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                pofVar.j(i3);
                while (i2 < list.size()) {
                    pofVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                pofVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, kge kgeVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            pof pofVar = (pof) kgeVar.a;
            int i2 = 0;
            if (z) {
                pofVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                pofVar.j(i3);
                while (i2 < list.size()) {
                    pofVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                pofVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
