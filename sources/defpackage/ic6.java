package defpackage;

import android.graphics.Typeface;
import android.util.Pair;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Comparator;
import org.telegram.messenger.MediaController;
public final class ic6 implements Comparator {
    public final byte a;

    public ic6(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int compare;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        switch (this.a) {
            case 0:
            case 2:
                return ((zc6) obj2).c - ((zc6) obj).c;
            case 1:
                return (int) (((uyb) obj2).stars - ((uyb) obj).stars);
            case 3:
                return ((Integer) ((Pair) obj).first).intValue() - ((Integer) ((Pair) obj2).first).intValue();
            case 4:
                fec fecVar = (fec) obj;
                fec fecVar2 = (fec) obj2;
                int i7 = fecVar.offset;
                int i8 = fecVar2.offset;
                if (i7 != i8) {
                    return Integer.compare(i7, i8);
                }
                return Integer.compare(fecVar2.length, fecVar.length);
            case 5:
                return Integer.compare(((fec) obj).offset, ((fec) obj2).offset);
            case 6:
                int i9 = (zhf.h(((Integer) obj).intValue()).c0 > zhf.h(((Integer) obj2).intValue()).c0 ? 1 : (zhf.h(((Integer) obj).intValue()).c0 == zhf.h(((Integer) obj2).intValue()).c0 ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 7:
                sl5 sl5Var = (sl5) obj;
                sl5 sl5Var2 = (sl5) obj2;
                int compare2 = Integer.compare(sl5Var.b, sl5Var2.b);
                if (compare2 == 0) {
                    return Integer.compare(sl5Var2.d, sl5Var.d);
                }
                return compare2;
            case 8:
                z77 z77Var = (z77) obj;
                z77 z77Var2 = (z77) obj2;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                int j1 = z77Var.j1();
                int j12 = z77Var2.j1();
                long j = z77Var.k.grouped_id;
                long j2 = z77Var2.k.grouped_id;
                if (j1 < 0 && j12 < 0) {
                    if (j != 0 && j == j2) {
                        compare = Integer.compare(j1, j12);
                    } else {
                        return Integer.compare(j12, j1);
                    }
                } else if (j != 0 && j == j2) {
                    compare = Integer.compare(j12, j1);
                } else {
                    return Integer.compare(j1, j12);
                }
                return -compare;
            case 9:
                int i10 = ((fec) obj).offset;
                int i11 = ((fec) obj2).offset;
                if (i10 > i11) {
                    return 1;
                }
                if (i10 >= i11) {
                    return 0;
                }
                return -1;
            case 10:
                double d = ((v1d) obj).rating;
                double d2 = ((v1d) obj2).rating;
                if (d > d2) {
                    return -1;
                }
                if (d >= d2) {
                    return 0;
                }
                return 1;
            case 11:
                double d3 = ((v1d) obj).rating;
                double d4 = ((v1d) obj2).rating;
                if (d3 > d4) {
                    return -1;
                }
                if (d3 >= d4) {
                    return 0;
                }
                return 1;
            case 12:
                double d5 = ((v1d) obj).rating;
                double d6 = ((v1d) obj2).rating;
                if (d5 > d6) {
                    return -1;
                }
                if (d5 >= d6) {
                    return 0;
                }
                return 1;
            case 13:
                int i12 = ((fec) obj).offset;
                int i13 = ((fec) obj2).offset;
                if (i12 > i13) {
                    return 1;
                }
                if (i12 >= i13) {
                    return 0;
                }
                return -1;
            case 14:
                return Integer.compare(((fec) obj).offset, ((fec) obj2).offset);
            case 15:
                return Double.compare(((v1d) obj2).rating, ((v1d) obj).rating);
            case 16:
                int i14 = ((fec) obj).offset;
                int i15 = ((fec) obj2).offset;
                if (i14 > i15) {
                    return 1;
                }
                if (i14 >= i15) {
                    return 0;
                }
                return -1;
            case 17:
                return ((String) obj2).length() - ((String) obj).length();
            case 18:
                return ((r77) obj).a - ((r77) obj2).a;
            case 19:
                return pm.A(((g8d) obj).pts, ((g8d) obj2).pts);
            case 20:
                a2d a2dVar = (a2d) obj;
                a2d a2dVar2 = (a2d) obj2;
                int Z1 = gg7.Z1(a2dVar);
                int Z12 = gg7.Z1(a2dVar2);
                if (Z1 != Z12) {
                    return pm.A(Z1, Z12);
                }
                if (Z1 == 0) {
                    return pm.A(gg7.X1(a2dVar), gg7.X1(a2dVar2));
                }
                if (Z1 == 1) {
                    if (a2dVar instanceof f5d) {
                        i = ((f5d) a2dVar).qts;
                    } else {
                        i = 0;
                    }
                    if (a2dVar2 instanceof f5d) {
                        i6 = ((f5d) a2dVar2).qts;
                    }
                    return pm.A(i, i6);
                } else if (Z1 != 2) {
                    return 0;
                } else {
                    int i16 = (gg7.W1(a2dVar) > gg7.W1(a2dVar2) ? 1 : (gg7.W1(a2dVar) == gg7.W1(a2dVar2) ? 0 : -1));
                    if (i16 == 0) {
                        return pm.A(gg7.X1(a2dVar), gg7.X1(a2dVar2));
                    }
                    Typeface typeface = pm.a;
                    if (i16 == 0) {
                        return 0;
                    }
                    if (i16 <= 0) {
                        return -1;
                    }
                    return 1;
                }
            case 21:
                return ((z77) obj2).j1() - ((z77) obj).j1();
            case 22:
                z77 z77Var3 = (z77) obj;
                z77 z77Var4 = (z77) obj2;
                if (z77Var3.k.date == z77Var4.k.date && z77Var3.j1() >= 0 && z77Var4.j1() >= 0) {
                    i2 = z77Var4.j1();
                    i3 = z77Var3.j1();
                } else {
                    i2 = z77Var4.k.date;
                    i3 = z77Var3.k.date;
                }
                return i2 - i3;
            case 23:
                return ((z77) obj2).j1() - ((z77) obj).j1();
            case 24:
                dtc dtcVar = (dtc) obj;
                dtc dtcVar2 = (dtc) obj2;
                int i17 = dtcVar.count;
                int i18 = dtcVar2.count;
                if (i17 == i18) {
                    return Long.compare(gg7.T1(dtcVar2.reaction) ^ Long.MIN_VALUE, gg7.T1(dtcVar.reaction) ^ Long.MIN_VALUE);
                }
                return i18 - i17;
            case 25:
                dtc dtcVar3 = (dtc) obj;
                dtc dtcVar4 = (dtc) obj2;
                int i19 = dtcVar3.count;
                int i20 = dtcVar4.count;
                if (i19 == i20) {
                    return Long.compare(gg7.T1(dtcVar4.reaction) ^ Long.MIN_VALUE, gg7.T1(dtcVar3.reaction) ^ Long.MIN_VALUE);
                }
                return i20 - i19;
            case 26:
                int i21 = ((mf7) obj).f;
                int i22 = ((mf7) obj2).f;
                if (i21 > i22) {
                    return 1;
                }
                if (i21 >= i22) {
                    return 0;
                }
                return -1;
            case 27:
                g8d g8dVar = (g8d) obj;
                g8d g8dVar2 = (g8d) obj2;
                if (g8dVar instanceof m8d) {
                    i4 = g8dVar.seq_start;
                } else {
                    i4 = g8dVar.seq;
                }
                if (g8dVar2 instanceof m8d) {
                    i5 = g8dVar2.seq_start;
                } else {
                    i5 = g8dVar2.seq;
                }
                return pm.A(i4, i5);
            case 28:
                return pm.A(((g8d) obj).pts, ((g8d) obj2).pts);
            default:
                return pm.A(((g8d) obj).pts, ((g8d) obj2).pts);
        }
    }

    public ic6(ss7 ss7Var, byte b) {
        this.a = b;
    }
}
