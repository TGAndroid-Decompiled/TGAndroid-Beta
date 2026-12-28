package defpackage;

import android.graphics.Typeface;
import android.util.Pair;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Comparator;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class uf6 implements Comparator {
    public final byte a;

    public uf6(byte b) {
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
                return (int) (((TL_phone.groupCallDonor) obj2).stars - ((TL_phone.groupCallDonor) obj).stars);
            case 1:
                return ((jg6) obj2).c - ((jg6) obj).c;
            case 2:
                return ((Integer) ((Pair) obj).first).intValue() - ((Integer) ((Pair) obj2).first).intValue();
            case 3:
                int i7 = (b6f.h(((Integer) obj).intValue()).c0 > b6f.h(((Integer) obj2).intValue()).c0 ? 1 : (b6f.h(((Integer) obj).intValue()).c0 == b6f.h(((Integer) obj2).intValue()).c0 ? 0 : -1));
                if (i7 > 0) {
                    return 1;
                }
                if (i7 >= 0) {
                    return 0;
                }
                return -1;
            case 4:
                uo5 uo5Var = (uo5) obj;
                uo5 uo5Var2 = (uo5) obj2;
                int compare2 = Integer.compare(uo5Var.b, uo5Var2.b);
                if (compare2 == 0) {
                    return Integer.compare(uo5Var2.d, uo5Var.d);
                }
                return compare2;
            case 5:
                xa7 xa7Var = (xa7) obj;
                xa7 xa7Var2 = (xa7) obj2;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                int j1 = xa7Var.j1();
                int j12 = xa7Var2.j1();
                long j = xa7Var.k.grouped_id;
                long j2 = xa7Var2.k.grouped_id;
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
            case 6:
                int i8 = ((TLRPC.MessageEntity) obj).offset;
                int i9 = ((TLRPC.MessageEntity) obj2).offset;
                if (i8 > i9) {
                    return 1;
                }
                if (i8 >= i9) {
                    return 0;
                }
                return -1;
            case 7:
                double d = ((tsc) obj).rating;
                double d2 = ((tsc) obj2).rating;
                if (d > d2) {
                    return -1;
                }
                if (d >= d2) {
                    return 0;
                }
                return 1;
            case 8:
                double d3 = ((tsc) obj).rating;
                double d4 = ((tsc) obj2).rating;
                if (d3 > d4) {
                    return -1;
                }
                if (d3 >= d4) {
                    return 0;
                }
                return 1;
            case 9:
                double d5 = ((tsc) obj).rating;
                double d6 = ((tsc) obj2).rating;
                if (d5 > d6) {
                    return -1;
                }
                if (d5 >= d6) {
                    return 0;
                }
                return 1;
            case 10:
                int i10 = ((TLRPC.MessageEntity) obj).offset;
                int i11 = ((TLRPC.MessageEntity) obj2).offset;
                if (i10 > i11) {
                    return 1;
                }
                if (i10 >= i11) {
                    return 0;
                }
                return -1;
            case 11:
                return Integer.compare(((TLRPC.MessageEntity) obj).offset, ((TLRPC.MessageEntity) obj2).offset);
            case 12:
                return Double.compare(((tsc) obj2).rating, ((tsc) obj).rating);
            case 13:
                int i12 = ((TLRPC.MessageEntity) obj).offset;
                int i13 = ((TLRPC.MessageEntity) obj2).offset;
                if (i12 > i13) {
                    return 1;
                }
                if (i12 >= i13) {
                    return 0;
                }
                return -1;
            case 14:
                return ((String) obj2).length() - ((String) obj).length();
            case 15:
                return ((oa7) obj).a - ((oa7) obj2).a;
            case 16:
                return nm.A(((ezc) obj).pts, ((ezc) obj2).pts);
            case 17:
                zsc zscVar = (zsc) obj;
                zsc zscVar2 = (zsc) obj2;
                int Z1 = gj7.Z1(zscVar);
                int Z12 = gj7.Z1(zscVar2);
                if (Z1 != Z12) {
                    return nm.A(Z1, Z12);
                }
                if (Z1 == 0) {
                    return nm.A(gj7.X1(zscVar), gj7.X1(zscVar2));
                }
                if (Z1 == 1) {
                    if (zscVar instanceof ewc) {
                        i = ((ewc) zscVar).qts;
                    } else {
                        i = 0;
                    }
                    if (zscVar2 instanceof ewc) {
                        i6 = ((ewc) zscVar2).qts;
                    }
                    return nm.A(i, i6);
                } else if (Z1 != 2) {
                    return 0;
                } else {
                    int i14 = (gj7.W1(zscVar) > gj7.W1(zscVar2) ? 1 : (gj7.W1(zscVar) == gj7.W1(zscVar2) ? 0 : -1));
                    if (i14 == 0) {
                        return nm.A(gj7.X1(zscVar), gj7.X1(zscVar2));
                    }
                    Typeface typeface = nm.a;
                    if (i14 == 0) {
                        return 0;
                    }
                    if (i14 <= 0) {
                        return -1;
                    }
                    return 1;
                }
            case 18:
                return ((xa7) obj2).j1() - ((xa7) obj).j1();
            case 19:
                xa7 xa7Var3 = (xa7) obj;
                xa7 xa7Var4 = (xa7) obj2;
                if (xa7Var3.k.date == xa7Var4.k.date && xa7Var3.j1() >= 0 && xa7Var4.j1() >= 0) {
                    i2 = xa7Var4.j1();
                    i3 = xa7Var3.j1();
                } else {
                    i2 = xa7Var4.k.date;
                    i3 = xa7Var3.k.date;
                }
                return i2 - i3;
            case 20:
                return ((xa7) obj2).j1() - ((xa7) obj).j1();
            case 21:
                cmc cmcVar = (cmc) obj;
                cmc cmcVar2 = (cmc) obj2;
                int i15 = cmcVar.count;
                int i16 = cmcVar2.count;
                if (i15 == i16) {
                    return Long.compare(gj7.T1(cmcVar2.reaction) ^ Long.MIN_VALUE, gj7.T1(cmcVar.reaction) ^ Long.MIN_VALUE);
                }
                return i16 - i15;
            case 22:
                cmc cmcVar3 = (cmc) obj;
                cmc cmcVar4 = (cmc) obj2;
                int i17 = cmcVar3.count;
                int i18 = cmcVar4.count;
                if (i17 == i18) {
                    return Long.compare(gj7.T1(cmcVar4.reaction) ^ Long.MIN_VALUE, gj7.T1(cmcVar3.reaction) ^ Long.MIN_VALUE);
                }
                return i18 - i17;
            case 23:
                int i19 = ((ni7) obj).f;
                int i20 = ((ni7) obj2).f;
                if (i19 > i20) {
                    return 1;
                }
                if (i19 >= i20) {
                    return 0;
                }
                return -1;
            case 24:
                ezc ezcVar = (ezc) obj;
                ezc ezcVar2 = (ezc) obj2;
                if (ezcVar instanceof kzc) {
                    i4 = ezcVar.seq_start;
                } else {
                    i4 = ezcVar.seq;
                }
                if (ezcVar2 instanceof kzc) {
                    i5 = ezcVar2.seq_start;
                } else {
                    i5 = ezcVar2.seq;
                }
                return nm.A(i4, i5);
            case 25:
                return nm.A(((ezc) obj).pts, ((ezc) obj2).pts);
            case 26:
                return nm.A(((ezc) obj).pts, ((ezc) obj2).pts);
            case 27:
                int i21 = ((ni7) obj).f;
                int i22 = ((ni7) obj2).f;
                if (i21 > i22) {
                    return 1;
                }
                if (i21 >= i22) {
                    return 0;
                }
                return -1;
            case 28:
                int i23 = ((ni7) obj).f;
                int i24 = ((ni7) obj2).f;
                if (i23 > i24) {
                    return 1;
                }
                if (i23 >= i24) {
                    return 0;
                }
                return -1;
            default:
                int i25 = ((to3) obj).b;
                int i26 = ((to3) obj2).b;
                if (i25 < i26) {
                    return 1;
                }
                if (i25 <= i26) {
                    return 0;
                }
                return -1;
        }
    }

    public uf6(uv7 uv7Var, byte b) {
        this.a = b;
    }
}
