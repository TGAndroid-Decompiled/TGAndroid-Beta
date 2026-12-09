package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class puf {
    public static final Class a;
    public static final yuf b;
    public static final yuf c;

    static {
        Class<?> cls;
        Class<?> cls2;
        yuf yufVar = null;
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
                yufVar = (yuf) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = yufVar;
        c = new Object();
    }

    public static void a(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            csf csfVar = (csf) ehdVar.b;
            int i2 = 0;
            if (z) {
                csfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += csf.o((intValue << 1) ^ (intValue >> 31));
                }
                csfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    csfVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                csfVar.j(i << 3);
                csfVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            csf csfVar = (csf) ehdVar.b;
            int i2 = 0;
            if (z) {
                csfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += csf.p((longValue << 1) ^ (longValue >> 63));
                }
                csfVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    csfVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                csfVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            csf csfVar = (csf) ehdVar.b;
            int i2 = 0;
            if (z) {
                csfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += csf.o(((Integer) list.get(i4)).intValue());
                }
                csfVar.j(i3);
                while (i2 < list.size()) {
                    csfVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                csfVar.j(i << 3);
                csfVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            csf csfVar = (csf) ehdVar.b;
            int i2 = 0;
            if (z) {
                csfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += csf.p(((Long) list.get(i4)).longValue());
                }
                csfVar.j(i3);
                while (i2 < list.size()) {
                    csfVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                csfVar.k(i, ((Long) list.get(i2)).longValue());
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
        if (list instanceof rsf) {
            rsf rsfVar = (rsf) list;
            int i2 = 0;
            while (i < size) {
                rsfVar.i(i);
                i2 += csf.m(rsfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += csf.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (csf.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (csf.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof rsf) {
            rsf rsfVar = (rsf) list;
            int i2 = 0;
            while (i < size) {
                rsfVar.i(i);
                i2 += csf.m(rsfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += csf.m(((Integer) list.get(i)).intValue());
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
        if (list instanceof utf) {
            utf utfVar = (utf) list;
            int i2 = 0;
            while (i < size) {
                utfVar.i(i);
                i2 += csf.p(utfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += csf.p(((Long) list.get(i)).longValue());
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
        if (list instanceof rsf) {
            rsf rsfVar = (rsf) list;
            int i2 = 0;
            while (i < size) {
                rsfVar.i(i);
                int i3 = rsfVar.b[i];
                i2 += csf.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += csf.o((intValue << 1) ^ (intValue >> 31));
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
        if (list instanceof utf) {
            utf utfVar = (utf) list;
            int i2 = 0;
            while (i < size) {
                utfVar.i(i);
                long j = utfVar.b[i];
                i2 += csf.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += csf.p((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof rsf) {
            rsf rsfVar = (rsf) list;
            int i2 = 0;
            while (i < size) {
                rsfVar.i(i);
                i2 += csf.o(rsfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += csf.o(((Integer) list.get(i)).intValue());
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
        if (list instanceof utf) {
            utf utfVar = (utf) list;
            int i2 = 0;
            while (i < size) {
                utfVar.i(i);
                i2 += csf.p(utfVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += csf.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(yuf yufVar, Object obj, Object obj2) {
        yufVar.getClass();
        qsf qsfVar = (qsf) obj;
        xuf xufVar = qsfVar.zzc;
        xuf xufVar2 = ((qsf) obj2).zzc;
        xuf xufVar3 = xuf.e;
        if (!xufVar3.equals(xufVar2)) {
            if (xufVar3.equals(xufVar)) {
                xufVar.getClass();
                xufVar2.getClass();
                int[] copyOf = Arrays.copyOf(xufVar.a, 0);
                System.arraycopy(xufVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(xufVar.b, 0);
                System.arraycopy(xufVar2.b, 0, copyOf2, 0, 0);
                xufVar = new xuf(copyOf, copyOf2, true);
            } else {
                xufVar.getClass();
                if (!xufVar2.equals(xufVar3)) {
                    if (xufVar.d) {
                        System.arraycopy(xufVar2.a, 0, xufVar.a, 0, 0);
                        System.arraycopy(xufVar2.b, 0, xufVar.b, 0, 0);
                    } else {
                        c9d.b();
                        return;
                    }
                }
            }
        }
        qsfVar.zzc = xufVar;
    }

    public static void p(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            csf csfVar = (csf) ehdVar.b;
            int i2 = 0;
            if (z) {
                csfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                csfVar.j(i3);
                while (i2 < list.size()) {
                    csfVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                csfVar.j(i << 3);
                csfVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            csf csfVar = (csf) ehdVar.b;
            int i2 = 0;
            if (z) {
                csfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                csfVar.j(i3);
                while (i2 < list.size()) {
                    csfVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                csfVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            csf csfVar = (csf) ehdVar.b;
            int i2 = 0;
            if (z) {
                csfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += csf.m(((Integer) list.get(i4)).intValue());
                }
                csfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        csfVar.j(intValue);
                    } else {
                        csfVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                csfVar.j(i << 3);
                if (intValue2 >= 0) {
                    csfVar.j(intValue2);
                } else {
                    csfVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            csf csfVar = (csf) ehdVar.b;
            int i2 = 0;
            if (z) {
                csfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                csfVar.j(i3);
                while (i2 < list.size()) {
                    csfVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                csfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            csf csfVar = (csf) ehdVar.b;
            int i2 = 0;
            if (z) {
                csfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                csfVar.j(i3);
                while (i2 < list.size()) {
                    csfVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                csfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            csf csfVar = (csf) ehdVar.b;
            int i2 = 0;
            if (z) {
                csfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                csfVar.j(i3);
                while (i2 < list.size()) {
                    csfVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                csfVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            csf csfVar = (csf) ehdVar.b;
            int i2 = 0;
            if (z) {
                csfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += csf.m(((Integer) list.get(i4)).intValue());
                }
                csfVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        csfVar.j(intValue);
                    } else {
                        csfVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                csfVar.j(i << 3);
                if (intValue2 >= 0) {
                    csfVar.j(intValue2);
                } else {
                    csfVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            csf csfVar = (csf) ehdVar.b;
            int i2 = 0;
            if (z) {
                csfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += csf.p(((Long) list.get(i4)).longValue());
                }
                csfVar.j(i3);
                while (i2 < list.size()) {
                    csfVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                csfVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            csf csfVar = (csf) ehdVar.b;
            int i2 = 0;
            if (z) {
                csfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                csfVar.j(i3);
                while (i2 < list.size()) {
                    csfVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                csfVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, ehd ehdVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            csf csfVar = (csf) ehdVar.b;
            int i2 = 0;
            if (z) {
                csfVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                csfVar.j(i3);
                while (i2 < list.size()) {
                    csfVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                csfVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
