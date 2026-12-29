package defpackage;

import android.view.MenuItem;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.tl.TL_wallet;
public final class b23 implements Comparator {
    public final byte a;

    public b23(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        long j;
        long j2;
        long j3;
        q48 q48Var;
        q48 a;
        int i;
        int i2 = -1;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = c23.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                au3 au3Var = (au3) obj;
                au3 au3Var2 = (au3) obj2;
                int x = bu3.x(8);
                int i3 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = au3Var.a;
                    jArr = au3Var.b;
                    if (i3 < iArr.length) {
                        int i4 = iArr[i3];
                        z = z;
                        if ((i4 & 4) != 0) {
                            z = true;
                        }
                        z2 = z2;
                        if ((i4 & 8) != 0) {
                            z2 = true;
                        }
                        if (!z || !z2) {
                            i3++;
                            z = z;
                            z2 = z2;
                        }
                    }
                }
                int i5 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (true) {
                    int[] iArr2 = au3Var2.a;
                    jArr2 = au3Var2.b;
                    if (i5 < iArr2.length) {
                        int i6 = iArr2[i5];
                        z3 = z3;
                        if ((i6 & 4) != 0) {
                            z3 = true;
                        }
                        z4 = z4;
                        if ((i6 & 8) != 0) {
                            z4 = true;
                        }
                        if (!z3 || !z4) {
                            i5++;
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
                long j5 = j + j2 + (au3Var.e ? 1L : 0L);
                if (z3) {
                    j3 = jArr2[1];
                } else {
                    j3 = 0;
                }
                if (z4) {
                    j4 = jArr2[x];
                }
                int i7 = (j5 > (j3 + j4 + (au3Var2.e ? 1L : 0L)) ? 1 : (j5 == (j3 + j4 + (au3Var2.e ? 1L : 0L)) ? 0 : -1));
                if (i7 > 0) {
                    return 1;
                }
                if (i7 >= 0) {
                    return 0;
                }
                return -1;
            case 3:
                return Long.compare(((xa3) obj2).c, ((xa3) obj).c);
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
                return kr2.g(gg3.c((gg3) Collections.max(list, new b23((byte) 9)), (gg3) Collections.max(list2, new b23((byte) 9)))).a(list.size(), list2.size()).c((gg3) Collections.max(list, new b23((byte) 10)), (gg3) Collections.max(list2, new b23((byte) 10)), new b23((byte) 10)).f();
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
                int i8 = gg3Var.s;
                if (z5 && gg3Var.n) {
                    a = hg3.l;
                    q48Var = a;
                } else {
                    q48 q48Var2 = hg3.l;
                    q48Var = q48Var2;
                    a = q48Var2.a();
                }
                boolean z6 = gg3Var.f.F;
                mr2 mr2Var = mr2.a;
                if (z6) {
                    mr2Var = mr2Var.c(Integer.valueOf(i8), Integer.valueOf(gg3Var2.s), q48Var.a());
                }
                mr2 c = mr2Var.d(gg3Var.S, gg3Var2.S).c(Integer.valueOf(gg3Var.w), Integer.valueOf(gg3Var2.w), a);
                if (gg3Var.O && gg3Var.Q) {
                    c = c.a(gg3Var.R, gg3Var2.R);
                }
                return c.d(gg3Var.P, gg3Var2.P).c(Integer.valueOf(i8), Integer.valueOf(gg3Var2.s), a).f();
            case 11:
                return ((zj3) obj2).b - ((zj3) obj).b;
            case 12:
                int i9 = (t9f.h(((Integer) obj).intValue()).c0 > t9f.h(((Integer) obj2).intValue()).c0 ? 1 : (t9f.h(((Integer) obj).intValue()).c0 == t9f.h(((Integer) obj2).intValue()).c0 ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 < 0) {
                    return -1;
                }
                return 0;
            case 13:
                int i10 = ((xo3) obj).b;
                int i11 = ((xo3) obj2).b;
                if (i10 < i11) {
                    return 1;
                }
                if (i10 > i11) {
                    return -1;
                }
                return 0;
            case 14:
                Integer num3 = 0;
                HashMap hashMap = oz3.h;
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
                af9 af9Var = (af9) obj2;
                String str = ((af9) obj).f;
                if (str != null && str.equals("❤")) {
                    i = -1;
                } else {
                    i = 0;
                }
                String str2 = af9Var.f;
                return i - ((str2 == null || !str2.equals("❤")) ? 0 : 0);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                int i12 = (((yf4) obj).a > ((yf4) obj2).a ? 1 : (((yf4) obj).a == ((yf4) obj2).a ? 0 : -1));
                if (i12 > 0) {
                    return 1;
                }
                if (i12 < 0) {
                    return -1;
                }
                return 0;
            case 18:
                return Long.compare(((yf4) obj).a, ((yf4) obj2).a);
            case 19:
                return ((MenuItem) obj).getOrder() - ((MenuItem) obj2).getOrder();
            case 20:
                List list3 = er4.r;
                return (list3.contains(Integer.valueOf(((MenuItem) obj).getItemId())) ? 1 : 0) - (list3.contains(Integer.valueOf(((MenuItem) obj2).getItemId())) ? 1 : 0);
            case 21:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i13 = 0; i13 < bArr.length; i13++) {
                    byte b2 = bArr[i13];
                    byte b3 = bArr2[i13];
                    if (b2 != b3) {
                        return b2 - b3;
                    }
                }
                return 0;
            case 22:
                return py4.a((py4) obj, (py4) obj2);
            case 23:
                return Long.compare(((py4) obj).b(), ((py4) obj2).b());
            case 24:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                int compare = Integer.compare(((Integer) entry2.getValue()).intValue(), ((Integer) entry.getValue()).intValue());
                if (compare == 0) {
                    return Long.compare(((Long) entry2.getKey()).longValue(), ((Long) entry.getKey()).longValue());
                }
                return compare;
            case 25:
                return Integer.compare(((oa5) obj2).b, ((oa5) obj).b);
            case 26:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 27:
                return ((mn5) obj).a.compareTo(((mn5) obj2).a);
            case 28:
                int i14 = ((gx2) obj).l;
                int i15 = ((gx2) obj2).l;
                if (i14 > i15) {
                    return -1;
                }
                if (i14 < i15) {
                    return 1;
                }
                return 0;
            default:
                return Float.compare(((b66) obj2).b, ((b66) obj).b);
        }
    }
}
