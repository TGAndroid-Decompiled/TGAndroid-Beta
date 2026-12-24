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
public final class t23 implements Comparator {
    public final byte a;

    @Override
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        long j;
        long j2;
        long j3;
        h48 h48Var;
        h48 a;
        int i;
        int i2;
        int i3;
        int i4 = -1;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = u23.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                nt3 nt3Var = (nt3) obj;
                nt3 nt3Var2 = (nt3) obj2;
                int x = ot3.x(8);
                int i5 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = nt3Var.a;
                    jArr = nt3Var.b;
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
                    int[] iArr2 = nt3Var2.a;
                    jArr2 = nt3Var2.b;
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
                long j5 = j + j2 + (nt3Var.e ? 1L : 0L);
                if (z3) {
                    j3 = jArr2[1];
                } else {
                    j3 = 0;
                }
                if (z4) {
                    j4 = jArr2[x];
                }
                int i9 = (j5 > (j3 + j4 + (nt3Var2.e ? 1L : 0L)) ? 1 : (j5 == (j3 + j4 + (nt3Var2.e ? 1L : 0L)) ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 3:
                return Long.compare(((mb3) obj2).c, ((mb3) obj).c);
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
                return Integer.compare(((wf3) ((List) obj).get(0)).f, ((wf3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                return wr2.f(dg3.c((dg3) Collections.max(list, new t23((byte) 9)), (dg3) Collections.max(list2, new t23((byte) 9)))).a(list.size(), list2.size()).b((dg3) Collections.max(list, new t23((byte) 10)), (dg3) Collections.max(list2, new t23((byte) 10)), new t23((byte) 10)).e();
            case 7:
                return ((vf3) Collections.max((List) obj)).compareTo((vf3) Collections.max((List) obj2));
            case 8:
                return ((ag3) ((List) obj).get(0)).compareTo((ag3) ((List) obj2).get(0));
            case 9:
                return dg3.c((dg3) obj, (dg3) obj2);
            case 10:
                dg3 dg3Var = (dg3) obj;
                dg3 dg3Var2 = (dg3) obj2;
                boolean z5 = dg3Var.e;
                int i10 = dg3Var.s;
                if (z5 && dg3Var.n) {
                    a = eg3.l;
                    h48Var = a;
                } else {
                    h48 h48Var2 = eg3.l;
                    h48Var = h48Var2;
                    a = h48Var2.a();
                }
                boolean z6 = dg3Var.f.F;
                yr2 yr2Var = yr2.a;
                if (z6) {
                    yr2Var = yr2Var.b(Integer.valueOf(i10), Integer.valueOf(dg3Var2.s), h48Var.a());
                }
                yr2 b2 = yr2Var.c(dg3Var.P, dg3Var2.P).b(Integer.valueOf(dg3Var.w), Integer.valueOf(dg3Var2.w), a);
                if (dg3Var.L && dg3Var.N) {
                    b2 = b2.a(dg3Var.O, dg3Var2.O);
                }
                return b2.c(dg3Var.M, dg3Var2.M).b(Integer.valueOf(i10), Integer.valueOf(dg3Var2.s), a).e();
            case 11:
                i = ((jj3) obj2).b;
                i2 = ((jj3) obj).b;
                break;
            case 12:
                int i11 = (znc.h(((Integer) obj).intValue()).Z > znc.h(((Integer) obj2).intValue()).Z ? 1 : (znc.h(((Integer) obj).intValue()).Z == znc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i11 > 0) {
                    return 1;
                }
                if (i11 < 0) {
                    return -1;
                }
                return 0;
            case 13:
                int i12 = ((lo3) obj).b;
                int i13 = ((lo3) obj2).b;
                if (i12 < i13) {
                    return 1;
                }
                if (i12 > i13) {
                    return -1;
                }
                return 0;
            case 14:
                Integer num3 = 0;
                HashMap hashMap = sy3.h;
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
                vf9 vf9Var = (vf9) obj2;
                String str = ((vf9) obj).f;
                if (str != null && str.equals("❤")) {
                    i3 = -1;
                } else {
                    i3 = 0;
                }
                String str2 = vf9Var.f;
                return i3 - ((str2 == null || !str2.equals("❤")) ? 0 : 0);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                int i14 = (((cf4) obj).a > ((cf4) obj2).a ? 1 : (((cf4) obj).a == ((cf4) obj2).a ? 0 : -1));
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
                List list3 = iq4.r;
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
                return sx4.a((sx4) obj, (sx4) obj2);
            case 22:
                return Long.compare(((sx4) obj).b(), ((sx4) obj2).b());
            case 23:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                int compare = Integer.compare(((Integer) entry2.getValue()).intValue(), ((Integer) entry.getValue()).intValue());
                if (compare == 0) {
                    return Long.compare(((Long) entry2.getKey()).longValue(), ((Long) entry.getKey()).longValue());
                }
                return compare;
            case 24:
                return Integer.compare(((i95) obj2).b, ((i95) obj).b);
            case 25:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 26:
                return ((un5) obj).a.compareTo(((un5) obj2).a);
            case 27:
                int i16 = ((vx2) obj).l;
                int i17 = ((vx2) obj2).l;
                if (i16 > i17) {
                    return -1;
                }
                if (i16 < i17) {
                    return 1;
                }
                return 0;
            case 28:
                i = ((vg6) obj2).c;
                i2 = ((vg6) obj).c;
                break;
            default:
                return (int) (((TL_phone.groupCallDonor) obj2).stars - ((TL_phone.groupCallDonor) obj).stars);
        }
        return i - i2;
    }

    public t23(byte b) {
        this.a = b;
    }
}
