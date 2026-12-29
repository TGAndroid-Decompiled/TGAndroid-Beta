package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class omi {
    public static final Class a;
    public static final xmi b;
    public static final xmi c;

    static {
        Class<?> cls;
        Class<?> cls2;
        xmi xmiVar = null;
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
                xmiVar = (xmi) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = xmiVar;
        c = new Object();
    }

    public static void a(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bki bkiVar = (bki) ovfVar.b;
            int i2 = 0;
            if (z) {
                bkiVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    int intValue = ((Integer) list.get(i4)).intValue();
                    i3 += bki.o((intValue << 1) ^ (intValue >> 31));
                }
                bkiVar.j(i3);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    bkiVar.j((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                bkiVar.j(i << 3);
                bkiVar.j((intValue3 << 1) ^ (intValue3 >> 31));
                i2++;
            }
        }
    }

    public static void b(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bki bkiVar = (bki) ovfVar.b;
            int i2 = 0;
            if (z) {
                bkiVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    long longValue = ((Long) list.get(i4)).longValue();
                    i3 += bki.p((longValue << 1) ^ (longValue >> 63));
                }
                bkiVar.j(i3);
                while (i2 < list.size()) {
                    long longValue2 = ((Long) list.get(i2)).longValue();
                    bkiVar.l((longValue2 << 1) ^ (longValue2 >> 63));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                long longValue3 = ((Long) list.get(i2)).longValue();
                bkiVar.k(i, (longValue3 << 1) ^ (longValue3 >> 63));
                i2++;
            }
        }
    }

    public static void c(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bki bkiVar = (bki) ovfVar.b;
            int i2 = 0;
            if (z) {
                bkiVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += bki.o(((Integer) list.get(i4)).intValue());
                }
                bkiVar.j(i3);
                while (i2 < list.size()) {
                    bkiVar.j(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                bkiVar.j(i << 3);
                bkiVar.j(intValue);
                i2++;
            }
        }
    }

    public static void d(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bki bkiVar = (bki) ovfVar.b;
            int i2 = 0;
            if (z) {
                bkiVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += bki.p(((Long) list.get(i4)).longValue());
                }
                bkiVar.j(i3);
                while (i2 < list.size()) {
                    bkiVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                bkiVar.k(i, ((Long) list.get(i2)).longValue());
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
        if (list instanceof qki) {
            qki qkiVar = (qki) list;
            int i2 = 0;
            while (i < size) {
                qkiVar.g(i);
                i2 += bki.m(qkiVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += bki.m(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (bki.o(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (bki.o(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof qki) {
            qki qkiVar = (qki) list;
            int i2 = 0;
            while (i < size) {
                qkiVar.g(i);
                i2 += bki.m(qkiVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += bki.m(((Integer) list.get(i)).intValue());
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
        if (list instanceof tli) {
            tli tliVar = (tli) list;
            int i2 = 0;
            while (i < size) {
                tliVar.g(i);
                i2 += bki.p(tliVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += bki.p(((Long) list.get(i)).longValue());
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
        if (list instanceof qki) {
            qki qkiVar = (qki) list;
            int i2 = 0;
            while (i < size) {
                qkiVar.g(i);
                int i3 = qkiVar.b[i];
                i2 += bki.o((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += bki.o((intValue << 1) ^ (intValue >> 31));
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
        if (list instanceof tli) {
            tli tliVar = (tli) list;
            int i2 = 0;
            while (i < size) {
                tliVar.g(i);
                long j = tliVar.b[i];
                i2 += bki.p((j << 1) ^ (j >> 63));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            long longValue = ((Long) list.get(i)).longValue();
            i3 += bki.p((longValue << 1) ^ (longValue >> 63));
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
        if (list instanceof qki) {
            qki qkiVar = (qki) list;
            int i2 = 0;
            while (i < size) {
                qkiVar.g(i);
                i2 += bki.o(qkiVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += bki.o(((Integer) list.get(i)).intValue());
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
        if (list instanceof tli) {
            tli tliVar = (tli) list;
            int i2 = 0;
            while (i < size) {
                tliVar.g(i);
                i2 += bki.p(tliVar.b[i]);
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += bki.p(((Long) list.get(i)).longValue());
            i++;
        }
        return i3;
    }

    public static void o(xmi xmiVar, Object obj, Object obj2) {
        xmiVar.getClass();
        pki pkiVar = (pki) obj;
        wmi wmiVar = pkiVar.zzc;
        wmi wmiVar2 = ((pki) obj2).zzc;
        wmi wmiVar3 = wmi.e;
        if (!wmiVar3.equals(wmiVar2)) {
            if (wmiVar3.equals(wmiVar)) {
                wmiVar.getClass();
                wmiVar2.getClass();
                int[] copyOf = Arrays.copyOf(wmiVar.a, 0);
                System.arraycopy(wmiVar2.a, 0, copyOf, 0, 0);
                Object[] copyOf2 = Arrays.copyOf(wmiVar.b, 0);
                System.arraycopy(wmiVar2.b, 0, copyOf2, 0, 0);
                wmiVar = new wmi(copyOf, copyOf2, true);
            } else {
                wmiVar.getClass();
                if (!wmiVar2.equals(wmiVar3)) {
                    if (wmiVar.d) {
                        System.arraycopy(wmiVar2.a, 0, wmiVar.a, 0, 0);
                        System.arraycopy(wmiVar2.b, 0, wmiVar.b, 0, 0);
                    } else {
                        i3g.b();
                        return;
                    }
                }
            }
        }
        pkiVar.zzc = wmiVar;
    }

    public static void p(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bki bkiVar = (bki) ovfVar.b;
            int i2 = 0;
            if (z) {
                bkiVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Boolean) list.get(i4)).getClass();
                    i3++;
                }
                bkiVar.j(i3);
                while (i2 < list.size()) {
                    bkiVar.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                bkiVar.j(i << 3);
                bkiVar.a(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
        }
    }

    public static void q(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bki bkiVar = (bki) ovfVar.b;
            int i2 = 0;
            if (z) {
                bkiVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Double) list.get(i4)).getClass();
                    i3 += 8;
                }
                bkiVar.j(i3);
                while (i2 < list.size()) {
                    bkiVar.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                bkiVar.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
        }
    }

    public static void r(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bki bkiVar = (bki) ovfVar.b;
            int i2 = 0;
            if (z) {
                bkiVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += bki.m(((Integer) list.get(i4)).intValue());
                }
                bkiVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        bkiVar.j(intValue);
                    } else {
                        bkiVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                bkiVar.j(i << 3);
                if (intValue2 >= 0) {
                    bkiVar.j(intValue2);
                } else {
                    bkiVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void s(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bki bkiVar = (bki) ovfVar.b;
            int i2 = 0;
            if (z) {
                bkiVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                bkiVar.j(i3);
                while (i2 < list.size()) {
                    bkiVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                bkiVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void t(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bki bkiVar = (bki) ovfVar.b;
            int i2 = 0;
            if (z) {
                bkiVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                bkiVar.j(i3);
                while (i2 < list.size()) {
                    bkiVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                bkiVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void u(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bki bkiVar = (bki) ovfVar.b;
            int i2 = 0;
            if (z) {
                bkiVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Float) list.get(i4)).getClass();
                    i3 += 4;
                }
                bkiVar.j(i3);
                while (i2 < list.size()) {
                    bkiVar.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                bkiVar.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
        }
    }

    public static void v(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bki bkiVar = (bki) ovfVar.b;
            int i2 = 0;
            if (z) {
                bkiVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += bki.m(((Integer) list.get(i4)).intValue());
                }
                bkiVar.j(i3);
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    if (intValue >= 0) {
                        bkiVar.j(intValue);
                    } else {
                        bkiVar.l(intValue);
                    }
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                int intValue2 = ((Integer) list.get(i2)).intValue();
                bkiVar.j(i << 3);
                if (intValue2 >= 0) {
                    bkiVar.j(intValue2);
                } else {
                    bkiVar.l(intValue2);
                }
                i2++;
            }
        }
    }

    public static void w(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bki bkiVar = (bki) ovfVar.b;
            int i2 = 0;
            if (z) {
                bkiVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    i3 += bki.p(((Long) list.get(i4)).longValue());
                }
                bkiVar.j(i3);
                while (i2 < list.size()) {
                    bkiVar.l(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                bkiVar.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }

    public static void x(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bki bkiVar = (bki) ovfVar.b;
            int i2 = 0;
            if (z) {
                bkiVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Integer) list.get(i4)).getClass();
                    i3 += 4;
                }
                bkiVar.j(i3);
                while (i2 < list.size()) {
                    bkiVar.e(((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                bkiVar.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
    }

    public static void y(int i, List list, ovf ovfVar, boolean z) {
        if (list != null && !list.isEmpty()) {
            bki bkiVar = (bki) ovfVar.b;
            int i2 = 0;
            if (z) {
                bkiVar.i(i, 2);
                int i3 = 0;
                for (int i4 = 0; i4 < list.size(); i4++) {
                    ((Long) list.get(i4)).getClass();
                    i3 += 8;
                }
                bkiVar.j(i3);
                while (i2 < list.size()) {
                    bkiVar.g(((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            while (i2 < list.size()) {
                bkiVar.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
        }
    }
}
