package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class vqe {
    public static final ild a;

    static {
        ppe ppeVar = ppe.c;
        a = new Object();
    }

    public static void a(int i, List list, o89 o89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jbe jbeVar = (jbe) o89Var.b;
            int i2 = 0;
            if (list instanceof ohe) {
                ohe oheVar = (ohe) list;
                if (z) {
                    jbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < oheVar.c; i4++) {
                        int i5 = oheVar.i(i4);
                        i3 += jbe.b((i5 << 1) ^ (i5 >> 31));
                    }
                    jbeVar.o(i3);
                    while (i2 < oheVar.c) {
                        int i6 = oheVar.i(i2);
                        jbeVar.o((i6 << 1) ^ (i6 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < oheVar.c) {
                    int i7 = oheVar.i(i2);
                    jbeVar.n(i, (i7 << 1) ^ (i7 >> 31));
                    i2++;
                }
            } else if (z) {
                jbeVar.m(i, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    int intValue = ((Integer) list.get(i9)).intValue();
                    i8 += jbe.b((intValue << 1) ^ (intValue >> 31));
                }
                jbeVar.o(i8);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    jbeVar.o((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    jbeVar.n(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
            }
        }
    }

    public static void b(int i, List list, o89 o89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jbe jbeVar = (jbe) o89Var.b;
            if (!(list instanceof tle)) {
                int i2 = 0;
                if (z) {
                    jbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += jbe.c((longValue << 1) ^ (longValue >> 63));
                    }
                    jbeVar.o(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        jbeVar.q((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    jbeVar.p(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            gfc.e();
        }
    }

    public static void c(int i, List list, o89 o89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jbe jbeVar = (jbe) o89Var.b;
            int i2 = 0;
            if (list instanceof ohe) {
                ohe oheVar = (ohe) list;
                if (z) {
                    jbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < oheVar.c; i4++) {
                        i3 += jbe.b(oheVar.i(i4));
                    }
                    jbeVar.o(i3);
                    while (i2 < oheVar.c) {
                        jbeVar.o(oheVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < oheVar.c) {
                    jbeVar.n(i, oheVar.i(i2));
                    i2++;
                }
            } else if (z) {
                jbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += jbe.b(((Integer) list.get(i6)).intValue());
                }
                jbeVar.o(i5);
                while (i2 < list.size()) {
                    jbeVar.o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    jbeVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void d(int i, List list, o89 o89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jbe jbeVar = (jbe) o89Var.b;
            if (!(list instanceof tle)) {
                int i2 = 0;
                if (z) {
                    jbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += jbe.c(((Long) list.get(i4)).longValue());
                    }
                    jbeVar.o(i3);
                    while (i2 < list.size()) {
                        jbeVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jbeVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            gfc.e();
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
        if (list instanceof ohe) {
            ohe oheVar = (ohe) list;
            int i2 = 0;
            while (i < size) {
                i2 += jbe.c(oheVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += jbe.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (jbe.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (jbe.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ohe) {
            ohe oheVar = (ohe) list;
            int i2 = 0;
            while (i < size) {
                i2 += jbe.c(oheVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += jbe.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof tle) {
            tle tleVar = (tle) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jbe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ohe) {
            ohe oheVar = (ohe) list;
            int i2 = 0;
            while (i < size) {
                int i3 = oheVar.i(i);
                i2 += jbe.b((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += jbe.b((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof tle) {
            tle tleVar = (tle) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += jbe.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof ohe) {
            ohe oheVar = (ohe) list;
            int i2 = 0;
            while (i < size) {
                i2 += jbe.b(oheVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += jbe.b(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof tle) {
            tle tleVar = (tle) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += jbe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        jhe jheVar = (jhe) obj;
        ote oteVar = jheVar.zzc;
        ote oteVar2 = ((jhe) obj2).zzc;
        ote oteVar3 = ote.f;
        if (!oteVar3.equals(oteVar2)) {
            if (oteVar3.equals(oteVar)) {
                int i = oteVar.a + oteVar2.a;
                int[] copyOf = Arrays.copyOf(oteVar.b, i);
                System.arraycopy(oteVar2.b, 0, copyOf, oteVar.a, oteVar2.a);
                Object[] copyOf2 = Arrays.copyOf(oteVar.c, i);
                System.arraycopy(oteVar2.c, 0, copyOf2, oteVar.a, oteVar2.a);
                oteVar = new ote(i, copyOf, copyOf2, true);
            } else {
                oteVar.getClass();
                if (!oteVar2.equals(oteVar3)) {
                    if (oteVar.e) {
                        int i2 = oteVar.a + oteVar2.a;
                        oteVar.e(i2);
                        System.arraycopy(oteVar2.b, 0, oteVar.b, oteVar.a, oteVar2.a);
                        System.arraycopy(oteVar2.c, 0, oteVar.c, oteVar.a, oteVar2.a);
                        oteVar.a = i2;
                    } else {
                        oad.b();
                        return;
                    }
                }
            }
        }
        jheVar.zzc = oteVar;
    }

    public static void p(int i, List list, o89 o89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jbe jbeVar = (jbe) o89Var.b;
            int i2 = jbeVar.c;
            byte[] bArr = jbeVar.b;
            if (!(list instanceof a8e)) {
                int i3 = 0;
                if (z) {
                    jbeVar.m(i, 2);
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        ((Boolean) list.get(i5)).getClass();
                        i4++;
                    }
                    jbeVar.o(i4);
                    while (i3 < list.size()) {
                        byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                        int i6 = jbeVar.d;
                        int i7 = i6 + 1;
                        try {
                            bArr[i6] = booleanValue;
                            jbeVar.d = i7;
                            i3++;
                        } catch (IndexOutOfBoundsException e) {
                            throw new in2(i7, i2, 1, e);
                        }
                    }
                    return;
                }
                while (i3 < list.size()) {
                    byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
                    jbeVar.o(i << 3);
                    int i8 = jbeVar.d;
                    int i9 = i8 + 1;
                    try {
                        bArr[i8] = booleanValue2;
                        jbeVar.d = i9;
                        i3++;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new in2(i9, i2, 1, e2);
                    }
                }
                return;
            }
            gfc.e();
        }
    }

    public static void q(int i, List list, o89 o89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jbe jbeVar = (jbe) o89Var.b;
            if (!(list instanceof gce)) {
                int i2 = 0;
                if (z) {
                    jbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    jbeVar.o(i3);
                    while (i2 < list.size()) {
                        jbeVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jbeVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            gfc.e();
        }
    }

    public static void r(int i, List list, o89 o89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jbe jbeVar = (jbe) o89Var.b;
            int i2 = 0;
            if (list instanceof ohe) {
                ohe oheVar = (ohe) list;
                if (z) {
                    jbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < oheVar.c; i4++) {
                        i3 += jbe.c(oheVar.i(i4));
                    }
                    jbeVar.o(i3);
                    while (i2 < oheVar.c) {
                        jbeVar.k(oheVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < oheVar.c) {
                    jbeVar.j(i, oheVar.i(i2));
                    i2++;
                }
            } else if (z) {
                jbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += jbe.c(((Integer) list.get(i6)).intValue());
                }
                jbeVar.o(i5);
                while (i2 < list.size()) {
                    jbeVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    jbeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, o89 o89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jbe jbeVar = (jbe) o89Var.b;
            int i2 = 0;
            if (list instanceof ohe) {
                ohe oheVar = (ohe) list;
                if (z) {
                    jbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < oheVar.c; i4++) {
                        oheVar.i(i4);
                        i3 += 4;
                    }
                    jbeVar.o(i3);
                    while (i2 < oheVar.c) {
                        jbeVar.g(oheVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < oheVar.c) {
                    jbeVar.f(i, oheVar.i(i2));
                    i2++;
                }
            } else if (z) {
                jbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                jbeVar.o(i5);
                while (i2 < list.size()) {
                    jbeVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    jbeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, o89 o89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jbe jbeVar = (jbe) o89Var.b;
            if (!(list instanceof tle)) {
                int i2 = 0;
                if (z) {
                    jbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    jbeVar.o(i3);
                    while (i2 < list.size()) {
                        jbeVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jbeVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            gfc.e();
        }
    }

    public static void u(int i, List list, o89 o89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jbe jbeVar = (jbe) o89Var.b;
            if (!(list instanceof ree)) {
                int i2 = 0;
                if (z) {
                    jbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    jbeVar.o(i3);
                    while (i2 < list.size()) {
                        jbeVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jbeVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            gfc.e();
        }
    }

    public static void v(int i, List list, o89 o89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jbe jbeVar = (jbe) o89Var.b;
            int i2 = 0;
            if (list instanceof ohe) {
                ohe oheVar = (ohe) list;
                if (z) {
                    jbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < oheVar.c; i4++) {
                        i3 += jbe.c(oheVar.i(i4));
                    }
                    jbeVar.o(i3);
                    while (i2 < oheVar.c) {
                        jbeVar.k(oheVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < oheVar.c) {
                    jbeVar.j(i, oheVar.i(i2));
                    i2++;
                }
            } else if (z) {
                jbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += jbe.c(((Integer) list.get(i6)).intValue());
                }
                jbeVar.o(i5);
                while (i2 < list.size()) {
                    jbeVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    jbeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void w(int i, List list, o89 o89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jbe jbeVar = (jbe) o89Var.b;
            if (!(list instanceof tle)) {
                int i2 = 0;
                if (z) {
                    jbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += jbe.c(((Long) list.get(i4)).longValue());
                    }
                    jbeVar.o(i3);
                    while (i2 < list.size()) {
                        jbeVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jbeVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            gfc.e();
        }
    }

    public static void x(int i, List list, o89 o89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jbe jbeVar = (jbe) o89Var.b;
            int i2 = 0;
            if (list instanceof ohe) {
                ohe oheVar = (ohe) list;
                if (z) {
                    jbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < oheVar.c; i4++) {
                        oheVar.i(i4);
                        i3 += 4;
                    }
                    jbeVar.o(i3);
                    while (i2 < oheVar.c) {
                        jbeVar.g(oheVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < oheVar.c) {
                    jbeVar.f(i, oheVar.i(i2));
                    i2++;
                }
            } else if (z) {
                jbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                jbeVar.o(i5);
                while (i2 < list.size()) {
                    jbeVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    jbeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, o89 o89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            jbe jbeVar = (jbe) o89Var.b;
            if (!(list instanceof tle)) {
                int i2 = 0;
                if (z) {
                    jbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    jbeVar.o(i3);
                    while (i2 < list.size()) {
                        jbeVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    jbeVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            gfc.e();
        }
    }
}
