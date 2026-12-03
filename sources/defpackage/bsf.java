package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class bsf {
    public static final Class a;
    public static final ksf b;
    public static final ksf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        ksf ksfVar = null;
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
                ksfVar = (ksf) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = ksfVar;
        c = new Object();
    }

    public static void a(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            opf opfVar = (opf) gxdVar.a;
            int i2 = 0;
            if (z) {
                opfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += opf.o((intValue << 1) ^ (intValue >> 31));
                }
                opfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    opfVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                opfVar.j(i << 3);
                opfVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            opf opfVar = (opf) gxdVar.a;
            int i2 = 0;
            if (z) {
                opfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += opf.p((longValue << 1) ^ (longValue >> 63));
                }
                opfVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    opfVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                opfVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            opf opfVar = (opf) gxdVar.a;
            int i2 = 0;
            if (z) {
                opfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += opf.o(((Integer) list.get(i4)).intValue());
                }
                opfVar.j(i3);
                while (i2 < list.size()) {
                    opfVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                opfVar.j(i << 3);
                opfVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            opf opfVar = (opf) gxdVar.a;
            int i2 = 0;
            if (z) {
                opfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += opf.p(((Long) list.get(i4)).longValue());
                }
                opfVar.j(i3);
                while (i2 < list.size()) {
                    opfVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                opfVar.k(i, ((Long) list.get(i2)).longValue());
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
        if (list instanceof dqf) {
            dqf dqfVar = (dqf) list;
            int i2 = 0;
            while (i < size) {
                dqfVar.i(i);
                i2 += opf.m(dqfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += opf.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (opf.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (opf.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof dqf) {
            dqf dqfVar = (dqf) list;
            int i2 = 0;
            while (i < size) {
                dqfVar.i(i);
                i2 += opf.m(dqfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += opf.m(((Integer) list.get(i)).intValue());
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
        if (list instanceof grf) {
            grf grfVar = (grf) list;
            int i2 = 0;
            while (i < size) {
                grfVar.i(i);
                i2 += opf.p(grfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += opf.p(((Long) list.get(i)).longValue());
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
        if (list instanceof dqf) {
            dqf dqfVar = (dqf) list;
            int i2 = 0;
            while (i < size) {
                dqfVar.i(i);
                int i3 = dqfVar.b[i];
                i2 += opf.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += opf.o((intValue << 1) ^ (intValue >> 31));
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
        if (list instanceof grf) {
            grf grfVar = (grf) list;
            int i2 = 0;
            while (i < size) {
                grfVar.i(i);
                long j = grfVar.b[i];
                i2 += opf.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += opf.p((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof dqf) {
            dqf dqfVar = (dqf) list;
            int i2 = 0;
            while (i < size) {
                dqfVar.i(i);
                i2 += opf.o(dqfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += opf.o(((Integer) list.get(i)).intValue());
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
        if (list instanceof grf) {
            grf grfVar = (grf) list;
            int i2 = 0;
            while (i < size) {
                grfVar.i(i);
                i2 += opf.p(grfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += opf.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(ksf ksfVar, Object obj, Object obj2) {
        ksfVar.getClass();
        cqf cqfVar = (cqf) obj;
        jsf jsfVar = cqfVar.zzc;
        jsf jsfVar2 = ((cqf) obj2).zzc;
        jsf jsfVar3 = jsf.e;
        if (!jsfVar3.equals(jsfVar2)) {
            if (jsfVar3.equals(jsfVar)) {
                jsfVar.getClass();
                jsfVar2.getClass();
                int[] copyOf = Arrays.copyOf(jsfVar.a, 0);
                System.arraycopy(jsfVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(jsfVar.b, 0);
                System.arraycopy(jsfVar2.b, 0, copyOf2, 0, 0);
                jsfVar = new jsf(copyOf, copyOf2, true);
            } else {
                jsfVar.getClass();
                if (!jsfVar2.equals(jsfVar3)) {
                    if (jsfVar.d) {
                        System.arraycopy(jsfVar2.a, 0, jsfVar.a, 0, 0);
                        System.arraycopy(jsfVar2.b, 0, jsfVar.b, 0, 0);
                    } else {
                        h7d.b();
                        return;
                    }
                }
            }
        }
        cqfVar.zzc = jsfVar;
    }

    public static void p(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            opf opfVar = (opf) gxdVar.a;
            int i2 = 0;
            if (z) {
                opfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                opfVar.j(i3);
                while (i2 < list.size()) {
                    opfVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                opfVar.j(i << 3);
                opfVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            opf opfVar = (opf) gxdVar.a;
            int i2 = 0;
            if (z) {
                opfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                opfVar.j(i3);
                while (i2 < list.size()) {
                    opfVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                opfVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            opf opfVar = (opf) gxdVar.a;
            int i2 = 0;
            if (z) {
                opfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += opf.m(((Integer) list.get(i4)).intValue());
                }
                opfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        opfVar.j(intValue);
                    } else {
                        opfVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                opfVar.j(i << 3);
                if (intValue2 >= 0) {
                    opfVar.j(intValue2);
                } else {
                    opfVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            opf opfVar = (opf) gxdVar.a;
            int i2 = 0;
            if (z) {
                opfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                opfVar.j(i3);
                while (i2 < list.size()) {
                    opfVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                opfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            opf opfVar = (opf) gxdVar.a;
            int i2 = 0;
            if (z) {
                opfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                opfVar.j(i3);
                while (i2 < list.size()) {
                    opfVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                opfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            opf opfVar = (opf) gxdVar.a;
            int i2 = 0;
            if (z) {
                opfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                opfVar.j(i3);
                while (i2 < list.size()) {
                    opfVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                opfVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            opf opfVar = (opf) gxdVar.a;
            int i2 = 0;
            if (z) {
                opfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += opf.m(((Integer) list.get(i4)).intValue());
                }
                opfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        opfVar.j(intValue);
                    } else {
                        opfVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                opfVar.j(i << 3);
                if (intValue2 >= 0) {
                    opfVar.j(intValue2);
                } else {
                    opfVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            opf opfVar = (opf) gxdVar.a;
            int i2 = 0;
            if (z) {
                opfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += opf.p(((Long) list.get(i4)).longValue());
                }
                opfVar.j(i3);
                while (i2 < list.size()) {
                    opfVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                opfVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            opf opfVar = (opf) gxdVar.a;
            int i2 = 0;
            if (z) {
                opfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                opfVar.j(i3);
                while (i2 < list.size()) {
                    opfVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                opfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, gxd gxdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            opf opfVar = (opf) gxdVar.a;
            int i2 = 0;
            if (z) {
                opfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                opfVar.j(i3);
                while (i2 < list.size()) {
                    opfVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                opfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
