package defpackage;

import android.view.MenuItem;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.tl.TL_wallet;
public final class a23 implements Comparator {
    public final byte a;

    @Override
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        long j;
        long j2;
        long j3;
        z28 z28Var;
        z28 a;
        int i;
        int i2;
        int i3;
        int i4 = -1;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = b23.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                zt3 zt3Var = (zt3) obj;
                zt3 zt3Var2 = (zt3) obj2;
                int x = au3.x(8);
                int i5 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = zt3Var.a;
                    jArr = zt3Var.b;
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
                    int[] iArr2 = zt3Var2.a;
                    jArr2 = zt3Var2.b;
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
                long j5 = j + j2 + (zt3Var.e ? 1L : 0L);
                if (z3) {
                    j3 = jArr2[1];
                } else {
                    j3 = 0;
                }
                if (z4) {
                    j4 = jArr2[x];
                }
                int i9 = (j5 > (j3 + j4 + (zt3Var2.e ? 1L : 0L)) ? 1 : (j5 == (j3 + j4 + (zt3Var2.e ? 1L : 0L)) ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 3:
                return Long.compare(((wa3) obj2).c, ((wa3) obj).c);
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
                return Integer.compare(((yf3) ((List) obj).get(0)).f, ((yf3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                return jr2.g(fg3.c((fg3) Collections.max(list, new a23((byte) 9)), (fg3) Collections.max(list2, new a23((byte) 9)))).a(list.size(), list2.size()).c((fg3) Collections.max(list, new a23((byte) 10)), (fg3) Collections.max(list2, new a23((byte) 10)), new a23((byte) 10)).f();
            case 7:
                return ((xf3) Collections.max((List) obj)).compareTo((xf3) Collections.max((List) obj2));
            case 8:
                return ((cg3) ((List) obj).get(0)).compareTo((cg3) ((List) obj2).get(0));
            case 9:
                return fg3.c((fg3) obj, (fg3) obj2);
            case 10:
                fg3 fg3Var = (fg3) obj;
                fg3 fg3Var2 = (fg3) obj2;
                boolean z5 = fg3Var.e;
                int i10 = fg3Var.s;
                if (z5 && fg3Var.n) {
                    a = gg3.l;
                    z28Var = a;
                } else {
                    z28 z28Var2 = gg3.l;
                    z28Var = z28Var2;
                    a = z28Var2.a();
                }
                boolean z6 = fg3Var.f.F;
                lr2 lr2Var = lr2.a;
                if (z6) {
                    lr2Var = lr2Var.c(Integer.valueOf(i10), Integer.valueOf(fg3Var2.s), z28Var.a());
                }
                lr2 c = lr2Var.d(fg3Var.S, fg3Var2.S).c(Integer.valueOf(fg3Var.w), Integer.valueOf(fg3Var2.w), a);
                if (fg3Var.O && fg3Var.Q) {
                    c = c.a(fg3Var.R, fg3Var2.R);
                }
                return c.d(fg3Var.P, fg3Var2.P).c(Integer.valueOf(i10), Integer.valueOf(fg3Var2.s), a).f();
            case 11:
                i = ((yj3) obj2).b;
                i2 = ((yj3) obj).b;
                break;
            case 12:
                int i11 = (b6f.h(((Integer) obj).intValue()).c0 > b6f.h(((Integer) obj2).intValue()).c0 ? 1 : (b6f.h(((Integer) obj).intValue()).c0 == b6f.h(((Integer) obj2).intValue()).c0 ? 0 : -1));
                if (i11 > 0) {
                    return 1;
                }
                if (i11 < 0) {
                    return -1;
                }
                return 0;
            case 13:
                int i12 = ((wo3) obj).b;
                int i13 = ((wo3) obj2).b;
                if (i12 < i13) {
                    return 1;
                }
                if (i12 > i13) {
                    return -1;
                }
                return 0;
            case 14:
                Integer num3 = 0;
                HashMap hashMap = nz3.h;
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
                id9 id9Var = (id9) obj2;
                String str = ((id9) obj).f;
                if (str != null && str.equals("❤")) {
                    i3 = -1;
                } else {
                    i3 = 0;
                }
                String str2 = id9Var.f;
                return i3 - ((str2 == null || !str2.equals("❤")) ? 0 : 0);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                int i14 = (((xf4) obj).a > ((xf4) obj2).a ? 1 : (((xf4) obj).a == ((xf4) obj2).a ? 0 : -1));
                if (i14 > 0) {
                    return 1;
                }
                if (i14 < 0) {
                    return -1;
                }
                return 0;
            case 18:
                return Long.compare(((xf4) obj).a, ((xf4) obj2).a);
            case 19:
                return ((MenuItem) obj).getOrder() - ((MenuItem) obj2).getOrder();
            case 20:
                List list3 = dr4.r;
                return (list3.contains(Integer.valueOf(((MenuItem) obj).getItemId())) ? 1 : 0) - (list3.contains(Integer.valueOf(((MenuItem) obj2).getItemId())) ? 1 : 0);
            case 21:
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
            case 22:
                return oy4.a((oy4) obj, (oy4) obj2);
            case 23:
                return Long.compare(((oy4) obj).b(), ((oy4) obj2).b());
            case 24:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                int compare = Integer.compare(((Integer) entry2.getValue()).intValue(), ((Integer) entry.getValue()).intValue());
                if (compare == 0) {
                    return Long.compare(((Long) entry2.getKey()).longValue(), ((Long) entry.getKey()).longValue());
                }
                return compare;
            case 25:
                return Integer.compare(((na5) obj2).b, ((na5) obj).b);
            case 26:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 27:
                return ((kn5) obj).a.compareTo(((kn5) obj2).a);
            case 28:
                int i16 = ((ex2) obj).l;
                int i17 = ((ex2) obj2).l;
                if (i16 > i17) {
                    return -1;
                }
                if (i16 < i17) {
                    return 1;
                }
                return 0;
            default:
                i = ((jg6) obj2).c;
                i2 = ((jg6) obj).c;
                break;
        }
        return i - i2;
    }

    public a23(byte b) {
        this.a = b;
    }
}
