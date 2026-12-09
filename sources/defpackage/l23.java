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
public final class l23 implements Comparator {
    public final byte a;

    @Override
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        long j;
        long j2;
        long j3;
        w18 w18Var;
        w18 a;
        int i;
        int i2;
        int i3;
        int i4 = -1;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = m23.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                vs3 vs3Var = (vs3) obj;
                vs3 vs3Var2 = (vs3) obj2;
                int x = ws3.x(8);
                int i5 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = vs3Var.a;
                    jArr = vs3Var.b;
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
                    int[] iArr2 = vs3Var2.a;
                    jArr2 = vs3Var2.b;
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
                long j5 = j + j2 + (vs3Var.e ? 1L : 0L);
                if (z3) {
                    j3 = jArr2[1];
                } else {
                    j3 = 0;
                }
                if (z4) {
                    j4 = jArr2[x];
                }
                int i9 = (j5 > (j3 + j4 + (vs3Var2.e ? 1L : 0L)) ? 1 : (j5 == (j3 + j4 + (vs3Var2.e ? 1L : 0L)) ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 3:
                return Long.compare(((fb3) obj2).c, ((fb3) obj).c);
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
                return Integer.compare(((nf3) ((List) obj).get(0)).f, ((nf3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                return nr2.f(uf3.c((uf3) Collections.max(list, new l23((byte) 9)), (uf3) Collections.max(list2, new l23((byte) 9)))).a(list.size(), list2.size()).b((uf3) Collections.max(list, new l23((byte) 10)), (uf3) Collections.max(list2, new l23((byte) 10)), new l23((byte) 10)).e();
            case 7:
                return ((mf3) Collections.max((List) obj)).compareTo((mf3) Collections.max((List) obj2));
            case 8:
                return ((rf3) ((List) obj).get(0)).compareTo((rf3) ((List) obj2).get(0));
            case 9:
                return uf3.c((uf3) obj, (uf3) obj2);
            case 10:
                uf3 uf3Var = (uf3) obj;
                uf3 uf3Var2 = (uf3) obj2;
                boolean z5 = uf3Var.e;
                int i10 = uf3Var.s;
                if (z5 && uf3Var.n) {
                    a = vf3.l;
                    w18Var = a;
                } else {
                    w18 w18Var2 = vf3.l;
                    w18Var = w18Var2;
                    a = w18Var2.a();
                }
                boolean z6 = uf3Var.f.F;
                pr2 pr2Var = pr2.a;
                if (z6) {
                    pr2Var = pr2Var.b(Integer.valueOf(i10), Integer.valueOf(uf3Var2.s), w18Var.a());
                }
                pr2 b2 = pr2Var.c(uf3Var.P, uf3Var2.P).b(Integer.valueOf(uf3Var.w), Integer.valueOf(uf3Var2.w), a);
                if (uf3Var.L && uf3Var.N) {
                    b2 = b2.a(uf3Var.O, uf3Var2.O);
                }
                return b2.c(uf3Var.M, uf3Var2.M).b(Integer.valueOf(i10), Integer.valueOf(uf3Var2.s), a).e();
            case 11:
                i = ((yi3) obj2).b;
                i2 = ((yi3) obj).b;
                break;
            case 12:
                int i11 = (njc.h(((Integer) obj).intValue()).Z > njc.h(((Integer) obj2).intValue()).Z ? 1 : (njc.h(((Integer) obj).intValue()).Z == njc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i11 > 0) {
                    return 1;
                }
                if (i11 < 0) {
                    return -1;
                }
                return 0;
            case 13:
                int i12 = ((yn3) obj).b;
                int i13 = ((yn3) obj2).b;
                if (i12 < i13) {
                    return 1;
                }
                if (i12 > i13) {
                    return -1;
                }
                return 0;
            case 14:
                Integer num3 = 0;
                HashMap hashMap = dy3.h;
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
                bd9 bd9Var = (bd9) obj2;
                String str = ((bd9) obj).f;
                if (str != null && str.equals("❤")) {
                    i3 = -1;
                } else {
                    i3 = 0;
                }
                String str2 = bd9Var.f;
                return i3 - ((str2 == null || !str2.equals("❤")) ? 0 : 0);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                int i14 = (((pe4) obj).a > ((pe4) obj2).a ? 1 : (((pe4) obj).a == ((pe4) obj2).a ? 0 : -1));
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
                List list3 = vp4.r;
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
                return xw4.a((xw4) obj, (xw4) obj2);
            case 22:
                return Long.compare(((xw4) obj).b(), ((xw4) obj2).b());
            case 23:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                int compare = Integer.compare(((Integer) entry2.getValue()).intValue(), ((Integer) entry.getValue()).intValue());
                if (compare == 0) {
                    return Long.compare(((Long) entry2.getKey()).longValue(), ((Long) entry.getKey()).longValue());
                }
                return compare;
            case 24:
                return Integer.compare(((g85) obj2).b, ((g85) obj).b);
            case 25:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 26:
                return ((km5) obj).a.compareTo(((km5) obj2).a);
            case 27:
                int i16 = ((px2) obj).l;
                int i17 = ((px2) obj2).l;
                if (i16 > i17) {
                    return -1;
                }
                if (i16 < i17) {
                    return 1;
                }
                return 0;
            case 28:
                i = ((jf6) obj2).c;
                i2 = ((jf6) obj).c;
                break;
            default:
                return (int) (((TL_phone.groupCallDonor) obj2).stars - ((TL_phone.groupCallDonor) obj).stars);
        }
        return i - i2;
    }

    public l23(byte b) {
        this.a = b;
    }
}
