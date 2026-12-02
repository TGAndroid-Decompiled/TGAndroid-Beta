package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class csf {
    public static final Class a;
    public static final lsf b;
    public static final lsf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        lsf lsfVar = null;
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
                lsfVar = (lsf) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = lsfVar;
        c = new Object();
    }

    public static void a(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ppf ppfVar = (ppf) hxdVar.a;
            int i2 = 0;
            if (z) {
                ppfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += ppf.o((intValue << 1) ^ (intValue >> 31));
                }
                ppfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    ppfVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                ppfVar.j(i << 3);
                ppfVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ppf ppfVar = (ppf) hxdVar.a;
            int i2 = 0;
            if (z) {
                ppfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += ppf.p((longValue << 1) ^ (longValue >> 63));
                }
                ppfVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    ppfVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                ppfVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ppf ppfVar = (ppf) hxdVar.a;
            int i2 = 0;
            if (z) {
                ppfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += ppf.o(((Integer) list.get(i4)).intValue());
                }
                ppfVar.j(i3);
                while (i2 < list.size()) {
                    ppfVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                ppfVar.j(i << 3);
                ppfVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ppf ppfVar = (ppf) hxdVar.a;
            int i2 = 0;
            if (z) {
                ppfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += ppf.p(((Long) list.get(i4)).longValue());
                }
                ppfVar.j(i3);
                while (i2 < list.size()) {
                    ppfVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ppfVar.k(i, ((Long) list.get(i2)).longValue());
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
        if (list instanceof eqf) {
            eqf eqfVar = (eqf) list;
            int i2 = 0;
            while (i < size) {
                eqfVar.i(i);
                i2 += ppf.m(eqfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ppf.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ppf.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ppf.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof eqf) {
            eqf eqfVar = (eqf) list;
            int i2 = 0;
            while (i < size) {
                eqfVar.i(i);
                i2 += ppf.m(eqfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ppf.m(((Integer) list.get(i)).intValue());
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
        if (list instanceof hrf) {
            hrf hrfVar = (hrf) list;
            int i2 = 0;
            while (i < size) {
                hrfVar.i(i);
                i2 += ppf.p(hrfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ppf.p(((Long) list.get(i)).longValue());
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
        if (list instanceof eqf) {
            eqf eqfVar = (eqf) list;
            int i2 = 0;
            while (i < size) {
                eqfVar.i(i);
                int i3 = eqfVar.b[i];
                i2 += ppf.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += ppf.o((intValue << 1) ^ (intValue >> 31));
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
        if (list instanceof hrf) {
            hrf hrfVar = (hrf) list;
            int i2 = 0;
            while (i < size) {
                hrfVar.i(i);
                long j = hrfVar.b[i];
                i2 += ppf.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += ppf.p((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof eqf) {
            eqf eqfVar = (eqf) list;
            int i2 = 0;
            while (i < size) {
                eqfVar.i(i);
                i2 += ppf.o(eqfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ppf.o(((Integer) list.get(i)).intValue());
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
        if (list instanceof hrf) {
            hrf hrfVar = (hrf) list;
            int i2 = 0;
            while (i < size) {
                hrfVar.i(i);
                i2 += ppf.p(hrfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += ppf.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(lsf lsfVar, Object obj, Object obj2) {
        lsfVar.getClass();
        dqf dqfVar = (dqf) obj;
        ksf ksfVar = dqfVar.zzc;
        ksf ksfVar2 = ((dqf) obj2).zzc;
        ksf ksfVar3 = ksf.e;
        if (!ksfVar3.equals(ksfVar2)) {
            if (ksfVar3.equals(ksfVar)) {
                ksfVar.getClass();
                ksfVar2.getClass();
                int[] copyOf = Arrays.copyOf(ksfVar.a, 0);
                System.arraycopy(ksfVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(ksfVar.b, 0);
                System.arraycopy(ksfVar2.b, 0, copyOf2, 0, 0);
                ksfVar = new ksf(copyOf, copyOf2, true);
            } else {
                ksfVar.getClass();
                if (!ksfVar2.equals(ksfVar3)) {
                    if (ksfVar.d) {
                        System.arraycopy(ksfVar2.a, 0, ksfVar.a, 0, 0);
                        System.arraycopy(ksfVar2.b, 0, ksfVar.b, 0, 0);
                    } else {
                        h7d.b();
                        return;
                    }
                }
            }
        }
        dqfVar.zzc = ksfVar;
    }

    public static void p(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ppf ppfVar = (ppf) hxdVar.a;
            int i2 = 0;
            if (z) {
                ppfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                ppfVar.j(i3);
                while (i2 < list.size()) {
                    ppfVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                ppfVar.j(i << 3);
                ppfVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ppf ppfVar = (ppf) hxdVar.a;
            int i2 = 0;
            if (z) {
                ppfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                ppfVar.j(i3);
                while (i2 < list.size()) {
                    ppfVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ppfVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ppf ppfVar = (ppf) hxdVar.a;
            int i2 = 0;
            if (z) {
                ppfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += ppf.m(((Integer) list.get(i4)).intValue());
                }
                ppfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        ppfVar.j(intValue);
                    } else {
                        ppfVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                ppfVar.j(i << 3);
                if (intValue2 >= 0) {
                    ppfVar.j(intValue2);
                } else {
                    ppfVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ppf ppfVar = (ppf) hxdVar.a;
            int i2 = 0;
            if (z) {
                ppfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                ppfVar.j(i3);
                while (i2 < list.size()) {
                    ppfVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ppfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ppf ppfVar = (ppf) hxdVar.a;
            int i2 = 0;
            if (z) {
                ppfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                ppfVar.j(i3);
                while (i2 < list.size()) {
                    ppfVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ppfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ppf ppfVar = (ppf) hxdVar.a;
            int i2 = 0;
            if (z) {
                ppfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                ppfVar.j(i3);
                while (i2 < list.size()) {
                    ppfVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ppfVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ppf ppfVar = (ppf) hxdVar.a;
            int i2 = 0;
            if (z) {
                ppfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += ppf.m(((Integer) list.get(i4)).intValue());
                }
                ppfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        ppfVar.j(intValue);
                    } else {
                        ppfVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                ppfVar.j(i << 3);
                if (intValue2 >= 0) {
                    ppfVar.j(intValue2);
                } else {
                    ppfVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ppf ppfVar = (ppf) hxdVar.a;
            int i2 = 0;
            if (z) {
                ppfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += ppf.p(((Long) list.get(i4)).longValue());
                }
                ppfVar.j(i3);
                while (i2 < list.size()) {
                    ppfVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ppfVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ppf ppfVar = (ppf) hxdVar.a;
            int i2 = 0;
            if (z) {
                ppfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                ppfVar.j(i3);
                while (i2 < list.size()) {
                    ppfVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ppfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, hxd hxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            ppf ppfVar = (ppf) hxdVar.a;
            int i2 = 0;
            if (z) {
                ppfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                ppfVar.j(i3);
                while (i2 < list.size()) {
                    ppfVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                ppfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
