package defpackage;

import java.util.Arrays;
import java.util.List;
public abstract class fre {
    public static final rld a;

    static {
        zpe zpeVar = zpe.c;
        a = new Object();
    }

    public static void a(int i, List list, r89 r89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tbe tbeVar = (tbe) r89Var.b;
            int i2 = 0;
            if (list instanceof yhe) {
                yhe yheVar = (yhe) list;
                if (z) {
                    tbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < yheVar.c; i4++) {
                        int i5 = yheVar.i(i4);
                        i3 += tbe.b((i5 << 1) ^ (i5 >> 31));
                    }
                    tbeVar.o(i3);
                    while (i2 < yheVar.c) {
                        int i6 = yheVar.i(i2);
                        tbeVar.o((i6 << 1) ^ (i6 >> 31));
                        i2++;
                    }
                    return;
                }
                while (i2 < yheVar.c) {
                    int i7 = yheVar.i(i2);
                    tbeVar.n(i, (i7 << 1) ^ (i7 >> 31));
                    i2++;
                }
            } else if (z) {
                tbeVar.m(i, 2);
                int i8 = 0;
                for (int i9 = 0; i9 < list.size(); i9++) {
                    int intValue = ((Integer) list.get(i9)).intValue();
                    i8 += tbe.b((intValue << 1) ^ (intValue >> 31));
                }
                tbeVar.o(i8);
                while (i2 < list.size()) {
                    int intValue2 = ((Integer) list.get(i2)).intValue();
                    tbeVar.o((intValue2 << 1) ^ (intValue2 >> 31));
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    int intValue3 = ((Integer) list.get(i2)).intValue();
                    tbeVar.n(i, (intValue3 << 1) ^ (intValue3 >> 31));
                    i2++;
                }
            }
        }
    }

    public static void b(int i, List list, r89 r89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tbe tbeVar = (tbe) r89Var.b;
            if (!(list instanceof dme)) {
                int i2 = 0;
                if (z) {
                    tbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        long longValue = ((Long) list.get(i4)).longValue();
                        i3 += tbe.c((longValue << 1) ^ (longValue >> 63));
                    }
                    tbeVar.o(i3);
                    while (i2 < list.size()) {
                        long longValue2 = ((Long) list.get(i2)).longValue();
                        tbeVar.q((longValue2 << 1) ^ (longValue2 >> 63));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    long longValue3 = ((Long) list.get(i2)).longValue();
                    tbeVar.p(i, (longValue3 << 1) ^ (longValue3 >> 63));
                    i2++;
                }
                return;
            }
            nfc.e();
        }
    }

    public static void c(int i, List list, r89 r89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tbe tbeVar = (tbe) r89Var.b;
            int i2 = 0;
            if (list instanceof yhe) {
                yhe yheVar = (yhe) list;
                if (z) {
                    tbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < yheVar.c; i4++) {
                        i3 += tbe.b(yheVar.i(i4));
                    }
                    tbeVar.o(i3);
                    while (i2 < yheVar.c) {
                        tbeVar.o(yheVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < yheVar.c) {
                    tbeVar.n(i, yheVar.i(i2));
                    i2++;
                }
            } else if (z) {
                tbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += tbe.b(((Integer) list.get(i6)).intValue());
                }
                tbeVar.o(i5);
                while (i2 < list.size()) {
                    tbeVar.o(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    tbeVar.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void d(int i, List list, r89 r89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tbe tbeVar = (tbe) r89Var.b;
            if (!(list instanceof dme)) {
                int i2 = 0;
                if (z) {
                    tbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += tbe.c(((Long) list.get(i4)).longValue());
                    }
                    tbeVar.o(i3);
                    while (i2 < list.size()) {
                        tbeVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    tbeVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            nfc.e();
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
        if (list instanceof yhe) {
            yhe yheVar = (yhe) list;
            int i2 = 0;
            while (i < size) {
                i2 += tbe.c(yheVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += tbe.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (tbe.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (tbe.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof yhe) {
            yhe yheVar = (yhe) list;
            int i2 = 0;
            while (i < size) {
                i2 += tbe.c(yheVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += tbe.c(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof dme) {
            dme dmeVar = (dme) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += tbe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof yhe) {
            yhe yheVar = (yhe) list;
            int i2 = 0;
            while (i < size) {
                int i3 = yheVar.i(i);
                i2 += tbe.b((i3 << 1) ^ (i3 >> 31));
                i++;
            }
            return i2;
        }
        int i4 = 0;
        while (i < size) {
            int intValue = ((Integer) list.get(i)).intValue();
            i4 += tbe.b((intValue << 1) ^ (intValue >> 31));
            i++;
        }
        return i4;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof dme) {
            dme dmeVar = (dme) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += tbe.c((longValue << 1) ^ (longValue >> 63));
        }
        return i;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof yhe) {
            yhe yheVar = (yhe) list;
            int i2 = 0;
            while (i < size) {
                i2 += tbe.b(yheVar.i(i));
                i++;
            }
            return i2;
        }
        int i3 = 0;
        while (i < size) {
            i3 += tbe.b(((Integer) list.get(i)).intValue());
            i++;
        }
        return i3;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof dme) {
            dme dmeVar = (dme) list;
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += tbe.c(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void o(Object obj, Object obj2) {
        the theVar = (the) obj;
        yte yteVar = theVar.zzc;
        yte yteVar2 = ((the) obj2).zzc;
        yte yteVar3 = yte.f;
        if (!yteVar3.equals(yteVar2)) {
            if (yteVar3.equals(yteVar)) {
                int i = yteVar.a + yteVar2.a;
                int[] copyOf = Arrays.copyOf(yteVar.b, i);
                System.arraycopy(yteVar2.b, 0, copyOf, yteVar.a, yteVar2.a);
                Object[] copyOf2 = Arrays.copyOf(yteVar.c, i);
                System.arraycopy(yteVar2.c, 0, copyOf2, yteVar.a, yteVar2.a);
                yteVar = new yte(i, copyOf, copyOf2, true);
            } else {
                yteVar.getClass();
                if (!yteVar2.equals(yteVar3)) {
                    if (yteVar.e) {
                        int i2 = yteVar.a + yteVar2.a;
                        yteVar.e(i2);
                        System.arraycopy(yteVar2.b, 0, yteVar.b, yteVar.a, yteVar2.a);
                        System.arraycopy(yteVar2.c, 0, yteVar.c, yteVar.a, yteVar2.a);
                        yteVar.a = i2;
                    } else {
                        xad.b();
                        return;
                    }
                }
            }
        }
        theVar.zzc = yteVar;
    }

    public static void p(int i, List list, r89 r89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tbe tbeVar = (tbe) r89Var.b;
            int i2 = tbeVar.c;
            byte[] bArr = tbeVar.b;
            if (!(list instanceof k8e)) {
                int i3 = 0;
                if (z) {
                    tbeVar.m(i, 2);
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        ((Boolean) list.get(i5)).getClass();
                        i4++;
                    }
                    tbeVar.o(i4);
                    while (i3 < list.size()) {
                        byte booleanValue = ((Boolean) list.get(i3)).booleanValue();
                        int i6 = tbeVar.d;
                        int i7 = i6 + 1;
                        try {
                            bArr[i6] = booleanValue;
                            tbeVar.d = i7;
                            i3++;
                        } catch (IndexOutOfBoundsException e) {
                            throw new in2(i7, i2, 1, e);
                        }
                    }
                    return;
                }
                while (i3 < list.size()) {
                    byte booleanValue2 = ((Boolean) list.get(i3)).booleanValue();
                    tbeVar.o(i << 3);
                    int i8 = tbeVar.d;
                    int i9 = i8 + 1;
                    try {
                        bArr[i8] = booleanValue2;
                        tbeVar.d = i9;
                        i3++;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new in2(i9, i2, 1, e2);
                    }
                }
                return;
            }
            nfc.e();
        }
    }

    public static void q(int i, List list, r89 r89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tbe tbeVar = (tbe) r89Var.b;
            if (!(list instanceof qce)) {
                int i2 = 0;
                if (z) {
                    tbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Double) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    tbeVar.o(i3);
                    while (i2 < list.size()) {
                        tbeVar.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    tbeVar.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            nfc.e();
        }
    }

    public static void r(int i, List list, r89 r89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tbe tbeVar = (tbe) r89Var.b;
            int i2 = 0;
            if (list instanceof yhe) {
                yhe yheVar = (yhe) list;
                if (z) {
                    tbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < yheVar.c; i4++) {
                        i3 += tbe.c(yheVar.i(i4));
                    }
                    tbeVar.o(i3);
                    while (i2 < yheVar.c) {
                        tbeVar.k(yheVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < yheVar.c) {
                    tbeVar.j(i, yheVar.i(i2));
                    i2++;
                }
            } else if (z) {
                tbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += tbe.c(((Integer) list.get(i6)).intValue());
                }
                tbeVar.o(i5);
                while (i2 < list.size()) {
                    tbeVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    tbeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void s(int i, List list, r89 r89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tbe tbeVar = (tbe) r89Var.b;
            int i2 = 0;
            if (list instanceof yhe) {
                yhe yheVar = (yhe) list;
                if (z) {
                    tbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < yheVar.c; i4++) {
                        yheVar.i(i4);
                        i3 += 4;
                    }
                    tbeVar.o(i3);
                    while (i2 < yheVar.c) {
                        tbeVar.g(yheVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < yheVar.c) {
                    tbeVar.f(i, yheVar.i(i2));
                    i2++;
                }
            } else if (z) {
                tbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                tbeVar.o(i5);
                while (i2 < list.size()) {
                    tbeVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    tbeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void t(int i, List list, r89 r89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tbe tbeVar = (tbe) r89Var.b;
            if (!(list instanceof dme)) {
                int i2 = 0;
                if (z) {
                    tbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    tbeVar.o(i3);
                    while (i2 < list.size()) {
                        tbeVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    tbeVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            nfc.e();
        }
    }

    public static void u(int i, List list, r89 r89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tbe tbeVar = (tbe) r89Var.b;
            if (!(list instanceof bfe)) {
                int i2 = 0;
                if (z) {
                    tbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Float) list.get(i4)).getClass();
                        i3 += 4;
                    }
                    tbeVar.o(i3);
                    while (i2 < list.size()) {
                        tbeVar.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    tbeVar.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            nfc.e();
        }
    }

    public static void v(int i, List list, r89 r89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tbe tbeVar = (tbe) r89Var.b;
            int i2 = 0;
            if (list instanceof yhe) {
                yhe yheVar = (yhe) list;
                if (z) {
                    tbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < yheVar.c; i4++) {
                        i3 += tbe.c(yheVar.i(i4));
                    }
                    tbeVar.o(i3);
                    while (i2 < yheVar.c) {
                        tbeVar.k(yheVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < yheVar.c) {
                    tbeVar.j(i, yheVar.i(i2));
                    i2++;
                }
            } else if (z) {
                tbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    i5 += tbe.c(((Integer) list.get(i6)).intValue());
                }
                tbeVar.o(i5);
                while (i2 < list.size()) {
                    tbeVar.k(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    tbeVar.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void w(int i, List list, r89 r89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tbe tbeVar = (tbe) r89Var.b;
            if (!(list instanceof dme)) {
                int i2 = 0;
                if (z) {
                    tbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        i3 += tbe.c(((Long) list.get(i4)).longValue());
                    }
                    tbeVar.o(i3);
                    while (i2 < list.size()) {
                        tbeVar.q(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    tbeVar.p(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            nfc.e();
        }
    }

    public static void x(int i, List list, r89 r89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tbe tbeVar = (tbe) r89Var.b;
            int i2 = 0;
            if (list instanceof yhe) {
                yhe yheVar = (yhe) list;
                if (z) {
                    tbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < yheVar.c; i4++) {
                        yheVar.i(i4);
                        i3 += 4;
                    }
                    tbeVar.o(i3);
                    while (i2 < yheVar.c) {
                        tbeVar.g(yheVar.i(i2));
                        i2++;
                    }
                    return;
                }
                while (i2 < yheVar.c) {
                    tbeVar.f(i, yheVar.i(i2));
                    i2++;
                }
            } else if (z) {
                tbeVar.m(i, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < list.size(); i6++) {
                    ((Integer) list.get(i6)).getClass();
                    i5 += 4;
                }
                tbeVar.o(i5);
                while (i2 < list.size()) {
                    tbeVar.g(((Integer) list.get(i2)).intValue());
                    i2++;
                }
            } else {
                while (i2 < list.size()) {
                    tbeVar.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
            }
        }
    }

    public static void y(int i, List list, r89 r89Var, boolean z) {
        if (list != null && !list.isEmpty()) {
            tbe tbeVar = (tbe) r89Var.b;
            if (!(list instanceof dme)) {
                int i2 = 0;
                if (z) {
                    tbeVar.m(i, 2);
                    int i3 = 0;
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        ((Long) list.get(i4)).getClass();
                        i3 += 8;
                    }
                    tbeVar.o(i3);
                    while (i2 < list.size()) {
                        tbeVar.i(((Long) list.get(i2)).longValue());
                        i2++;
                    }
                    return;
                }
                while (i2 < list.size()) {
                    tbeVar.h(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            nfc.e();
        }
    }
}
