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
public final class d53 implements Comparator {
    public final byte a;

    @Override
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        long j;
        long j2;
        long j3;
        ua8 ua8Var;
        ua8 a;
        int i;
        int i2;
        int i3;
        int i4 = -1;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = e53.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                hx3 hx3Var = (hx3) obj;
                hx3 hx3Var2 = (hx3) obj2;
                int x = ix3.x(8);
                int i5 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = hx3Var.a;
                    jArr = hx3Var.b;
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
                    int[] iArr2 = hx3Var2.a;
                    jArr2 = hx3Var2.b;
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
                long j5 = j + j2 + (hx3Var.e ? 1L : 0L);
                if (z3) {
                    j3 = jArr2[1];
                } else {
                    j3 = 0;
                }
                if (z4) {
                    j4 = jArr2[x];
                }
                int i9 = (j5 > (j3 + j4 + (hx3Var2.e ? 1L : 0L)) ? 1 : (j5 == (j3 + j4 + (hx3Var2.e ? 1L : 0L)) ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 3:
                return Long.compare(((be3) obj2).c, ((be3) obj).c);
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
                return Integer.compare(((cj3) ((List) obj).get(0)).f, ((cj3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                return gu2.g(jj3.c((jj3) Collections.max(list, new d53((byte) 9)), (jj3) Collections.max(list2, new d53((byte) 9)))).a(list.size(), list2.size()).c((jj3) Collections.max(list, new d53((byte) 10)), (jj3) Collections.max(list2, new d53((byte) 10)), new d53((byte) 10)).f();
            case 7:
                return ((bj3) Collections.max((List) obj)).compareTo((bj3) Collections.max((List) obj2));
            case 8:
                return ((gj3) ((List) obj).get(0)).compareTo((gj3) ((List) obj2).get(0));
            case 9:
                return jj3.c((jj3) obj, (jj3) obj2);
            case 10:
                jj3 jj3Var = (jj3) obj;
                jj3 jj3Var2 = (jj3) obj2;
                boolean z5 = jj3Var.e;
                int i10 = jj3Var.s;
                if (z5 && jj3Var.n) {
                    a = kj3.l;
                    ua8Var = a;
                } else {
                    ua8 ua8Var2 = kj3.l;
                    ua8Var = ua8Var2;
                    a = ua8Var2.a();
                }
                boolean z6 = jj3Var.f.F;
                iu2 iu2Var = iu2.a;
                if (z6) {
                    iu2Var = iu2Var.c(Integer.valueOf(i10), Integer.valueOf(jj3Var2.s), ua8Var.a());
                }
                iu2 c = iu2Var.d(jj3Var.S, jj3Var2.S).c(Integer.valueOf(jj3Var.w), Integer.valueOf(jj3Var2.w), a);
                if (jj3Var.O && jj3Var.Q) {
                    c = c.a(jj3Var.R, jj3Var2.R);
                }
                return c.d(jj3Var.P, jj3Var2.P).c(Integer.valueOf(i10), Integer.valueOf(jj3Var2.s), a).f();
            case 11:
                i = ((dn3) obj2).b;
                i2 = ((dn3) obj).b;
                break;
            case 12:
                int i11 = (hwc.h(((Integer) obj).intValue()).c0 > hwc.h(((Integer) obj2).intValue()).c0 ? 1 : (hwc.h(((Integer) obj).intValue()).c0 == hwc.h(((Integer) obj2).intValue()).c0 ? 0 : -1));
                if (i11 > 0) {
                    return 1;
                }
                if (i11 < 0) {
                    return -1;
                }
                return 0;
            case 13:
                int i12 = ((ds3) obj).b;
                int i13 = ((ds3) obj2).b;
                if (i12 < i13) {
                    return 1;
                }
                if (i12 > i13) {
                    return -1;
                }
                return 0;
            case 14:
                Integer num3 = 0;
                HashMap hashMap = u24.h;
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
                pm9 pm9Var = (pm9) obj2;
                String str = ((pm9) obj).f;
                if (str != null && str.equals("❤")) {
                    i3 = -1;
                } else {
                    i3 = 0;
                }
                String str2 = pm9Var.f;
                return i3 - ((str2 == null || !str2.equals("❤")) ? 0 : 0);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                int i14 = (((wj4) obj).a > ((wj4) obj2).a ? 1 : (((wj4) obj).a == ((wj4) obj2).a ? 0 : -1));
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
                List list3 = hv4.r;
                return (list3.contains(Integer.valueOf(((MenuItem) obj).getItemId())) ? 1 : 0) - (list3.contains(Integer.valueOf(((MenuItem) obj2).getItemId())) ? 1 : 0);
            case 20:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i15 = 0; i15 < bArr.length; i15++) {
                    byte b2 = bArr[i15];
                    byte b3 = bArr2[i15];
                    if (b2 != b3) {
                        return b2 - b3;
                    }
                }
                return 0;
            case 21:
                return u25.a((u25) obj, (u25) obj2);
            case 22:
                return Long.compare(((u25) obj).b(), ((u25) obj2).b());
            case 23:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                int compare = Integer.compare(((Integer) entry2.getValue()).intValue(), ((Integer) entry.getValue()).intValue());
                if (compare == 0) {
                    return Long.compare(((Long) entry2.getKey()).longValue(), ((Long) entry.getKey()).longValue());
                }
                return compare;
            case 24:
                return Integer.compare(((xe5) obj2).b, ((xe5) obj).b);
            case 25:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 26:
                return ((it5) obj).a.compareTo(((it5) obj2).a);
            case 27:
                int i16 = ((g03) obj).l;
                int i17 = ((g03) obj2).l;
                if (i16 > i17) {
                    return -1;
                }
                if (i16 < i17) {
                    return 1;
                }
                return 0;
            case 28:
                i = ((wm6) obj2).c;
                i2 = ((wm6) obj).c;
                break;
            default:
                return (int) (((TL_phone.groupCallDonor) obj2).stars - ((TL_phone.groupCallDonor) obj).stars);
        }
        return i - i2;
    }

    public d53(byte b) {
        this.a = b;
    }
}
