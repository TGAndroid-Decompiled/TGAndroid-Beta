package defpackage;

import android.view.MenuItem;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;
public final class v23 implements Comparator {
    public final byte a;

    @Override
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        long j;
        long j2;
        long j3;
        s28 s28Var;
        s28 a;
        int i;
        int i2;
        int i3;
        int i4 = -1;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = w23.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                kt3 kt3Var = (kt3) obj;
                kt3 kt3Var2 = (kt3) obj2;
                int x = lt3.x(8);
                int i5 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = kt3Var.a;
                    jArr = kt3Var.b;
                    if (i5 < iArr.length) {
                        int i6 = iArr[i5];
                        z = z;
                        if ((i6 & 4) != 0) {
                            z = true;
                        }
                        z2 = z2;
                        if ((i6 & 8) != 0) {
                            z2 = true;
                        }
                        if (!z || !z2) {
                            i5++;
                            z = z;
                            z2 = z2;
                        }
                    }
                }
                int i7 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (true) {
                    int[] iArr2 = kt3Var2.a;
                    jArr2 = kt3Var2.b;
                    if (i7 < iArr2.length) {
                        int i8 = iArr2[i7];
                        z3 = z3;
                        if ((i8 & 4) != 0) {
                            z3 = true;
                        }
                        z4 = z4;
                        if ((i8 & 8) != 0) {
                            z4 = true;
                        }
                        if (!z3 || !z4) {
                            i7++;
                            z3 = z3;
                            z4 = z4;
                        }
                    }
                }
                long j4 = 0;
                if (z) {
                    j = jArr[1];
                } else {
                    j = 0;
                }
                if (z2) {
                    j2 = jArr[x];
                } else {
                    j2 = 0;
                }
                long j5 = j + j2 + (kt3Var.e ? 1L : 0L);
                if (z3) {
                    j3 = jArr2[1];
                } else {
                    j3 = 0;
                }
                if (z4) {
                    j4 = jArr2[x];
                }
                int i9 = (j5 > (j3 + j4 + (kt3Var2.e ? 1L : 0L)) ? 1 : (j5 == (j3 + j4 + (kt3Var2.e ? 1L : 0L)) ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 3:
                return Long.compare(((rb3) obj2).c, ((rb3) obj).c);
            case 4:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    if (num2.intValue() != -1) {
                        return -1;
                    }
                    return 0;
                } else if (num2.intValue() == -1) {
                    return 1;
                } else {
                    return num.intValue() - num2.intValue();
                }
            case 5:
                return Integer.compare(((zf3) ((List) obj).get(0)).f, ((zf3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                return yr2.f(gg3.c((gg3) Collections.max(list, new v23((byte) 9)), (gg3) Collections.max(list2, new v23((byte) 9)))).a(list.size(), list2.size()).b((gg3) Collections.max(list, new v23((byte) 10)), (gg3) Collections.max(list2, new v23((byte) 10)), new v23((byte) 10)).e();
            case 7:
                return ((yf3) Collections.max((List) obj)).compareTo((yf3) Collections.max((List) obj2));
            case 8:
                return ((dg3) ((List) obj).get(0)).compareTo((dg3) ((List) obj2).get(0));
            case 9:
                return gg3.c((gg3) obj, (gg3) obj2);
            case 10:
                gg3 gg3Var = (gg3) obj;
                gg3 gg3Var2 = (gg3) obj2;
                boolean z5 = gg3Var.e;
                int i10 = gg3Var.s;
                if (z5 && gg3Var.n) {
                    a = hg3.l;
                    s28Var = a;
                } else {
                    s28 s28Var2 = hg3.l;
                    s28Var = s28Var2;
                    a = s28Var2.a();
                }
                boolean z6 = gg3Var.f.F;
                as2 as2Var = as2.a;
                if (z6) {
                    as2Var = as2Var.b(Integer.valueOf(i10), Integer.valueOf(gg3Var2.s), s28Var.a());
                }
                as2 b2 = as2Var.c(gg3Var.P, gg3Var2.P).b(Integer.valueOf(gg3Var.w), Integer.valueOf(gg3Var2.w), a);
                if (gg3Var.L && gg3Var.N) {
                    b2 = b2.a(gg3Var.O, gg3Var2.O);
                }
                return b2.c(gg3Var.M, gg3Var2.M).b(Integer.valueOf(i10), Integer.valueOf(gg3Var2.s), a).e();
            case 11:
                i = ((kj3) obj2).b;
                i2 = ((kj3) obj).b;
                break;
            case 12:
                int i11 = (glc.h(((Integer) obj).intValue()).Z > glc.h(((Integer) obj2).intValue()).Z ? 1 : (glc.h(((Integer) obj).intValue()).Z == glc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i11 > 0) {
                    return 1;
                }
                if (i11 < 0) {
                    return -1;
                }
                return 0;
            case 13:
                int i12 = ((ko3) obj).b;
                int i13 = ((ko3) obj2).b;
                if (i12 < i13) {
                    return 1;
                }
                if (i12 > i13) {
                    return -1;
                }
                return 0;
            case 14:
                Integer num3 = 0;
                HashMap hashMap = ry3.h;
                Integer num4 = (Integer) hashMap.get((String) obj);
                Integer num5 = (Integer) hashMap.get((String) obj2);
                if (num4 == null) {
                    num4 = num3;
                }
                if (num5 != null) {
                    num3 = num5;
                }
                if (num4.intValue() > num3.intValue()) {
                    return -1;
                }
                if (num4.intValue() < num3.intValue()) {
                    return 1;
                }
                return 0;
            case 15:
                yd9 yd9Var = (yd9) obj2;
                String str = ((yd9) obj).f;
                if (str != null && str.equals("❤")) {
                    i3 = -1;
                } else {
                    i3 = 0;
                }
                String str2 = yd9Var.f;
                return i3 - ((str2 == null || !str2.equals("❤")) ? 0 : 0);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                int i14 = (((ff4) obj).a > ((ff4) obj2).a ? 1 : (((ff4) obj).a == ((ff4) obj2).a ? 0 : -1));
                if (i14 > 0) {
                    return 1;
                }
                if (i14 < 0) {
                    return -1;
                }
                return 0;
            case 18:
                return ((MenuItem) obj).getOrder() - ((MenuItem) obj2).getOrder();
            case 19:
                List list3 = jq4.r;
                return (list3.contains(Integer.valueOf(((MenuItem) obj).getItemId())) ? 1 : 0) - (list3.contains(Integer.valueOf(((MenuItem) obj2).getItemId())) ? 1 : 0);
            case 20:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i15 = 0; i15 < bArr.length; i15++) {
                    byte b3 = bArr[i15];
                    byte b4 = bArr2[i15];
                    if (b3 != b4) {
                        return b3 - b4;
                    }
                }
                return 0;
            case 21:
                return lx4.a((lx4) obj, (lx4) obj2);
            case 22:
                return Long.compare(((lx4) obj).b(), ((lx4) obj2).b());
            case 23:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                int compare = Integer.compare(((Integer) entry2.getValue()).intValue(), ((Integer) entry.getValue()).intValue());
                if (compare == 0) {
                    return Long.compare(((Long) entry2.getKey()).longValue(), ((Long) entry.getKey()).longValue());
                }
                return compare;
            case 24:
                return Integer.compare(((y85) obj2).b, ((y85) obj).b);
            case 25:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 26:
                return ((hn5) obj).a.compareTo(((hn5) obj2).a);
            case 27:
                int i16 = ((yx2) obj).l;
                int i17 = ((yx2) obj2).l;
                if (i16 > i17) {
                    return -1;
                }
                if (i16 < i17) {
                    return 1;
                }
                return 0;
            case 28:
                i = ((hg6) obj2).c;
                i2 = ((hg6) obj).c;
                break;
            default:
                return (int) (((TL_phone.groupCallDonor) obj2).stars - ((TL_phone.groupCallDonor) obj).stars);
        }
        return i - i2;
    }

    public v23(byte b) {
        this.a = b;
    }
}
