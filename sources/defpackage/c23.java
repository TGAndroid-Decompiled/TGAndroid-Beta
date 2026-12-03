package defpackage;

import android.view.MenuItem;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;
public final class c23 implements Comparator {
    public final byte a;

    public c23(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        long j;
        long j2;
        long j3;
        cz7 cz7Var;
        cz7 a;
        int i;
        int i2;
        int i3;
        int i4 = -1;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = d23.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                ms3 ms3Var = (ms3) obj;
                ms3 ms3Var2 = (ms3) obj2;
                int x = ns3.x(8);
                int i5 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = ms3Var.a;
                    jArr = ms3Var.b;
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
                    int[] iArr2 = ms3Var2.a;
                    jArr2 = ms3Var2.b;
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
                long j5 = j + j2 + (ms3Var.e ? 1L : 0L);
                if (z3) {
                    j3 = jArr2[1];
                } else {
                    j3 = 0;
                }
                if (z4) {
                    j4 = jArr2[x];
                }
                int i9 = (j5 > (j3 + j4 + (ms3Var2.e ? 1L : 0L)) ? 1 : (j5 == (j3 + j4 + (ms3Var2.e ? 1L : 0L)) ? 0 : -1));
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
                return Integer.compare(((ef3) ((List) obj).get(0)).f, ((ef3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                return er2.f(lf3.c((lf3) Collections.max(list, new c23((byte) 9)), (lf3) Collections.max(list2, new c23((byte) 9)))).a(list.size(), list2.size()).b((lf3) Collections.max(list, new c23((byte) 10)), (lf3) Collections.max(list2, new c23((byte) 10)), new c23((byte) 10)).e();
            case 7:
                return ((df3) Collections.max((List) obj)).compareTo((df3) Collections.max((List) obj2));
            case 8:
                return ((if3) ((List) obj).get(0)).compareTo((if3) ((List) obj2).get(0));
            case 9:
                return lf3.c((lf3) obj, (lf3) obj2);
            case 10:
                lf3 lf3Var = (lf3) obj;
                lf3 lf3Var2 = (lf3) obj2;
                boolean z5 = lf3Var.e;
                int i10 = lf3Var.s;
                if (z5 && lf3Var.n) {
                    a = mf3.l;
                    cz7Var = a;
                } else {
                    cz7 cz7Var2 = mf3.l;
                    cz7Var = cz7Var2;
                    a = cz7Var2.a();
                }
                boolean z6 = lf3Var.f.F;
                gr2 gr2Var = gr2.a;
                if (z6) {
                    gr2Var = gr2Var.b(Integer.valueOf(i10), Integer.valueOf(lf3Var2.s), cz7Var.a());
                }
                gr2 b2 = gr2Var.c(lf3Var.P, lf3Var2.P).b(Integer.valueOf(lf3Var.w), Integer.valueOf(lf3Var2.w), a);
                if (lf3Var.L && lf3Var.N) {
                    b2 = b2.a(lf3Var.O, lf3Var2.O);
                }
                return b2.c(lf3Var.M, lf3Var2.M).b(Integer.valueOf(i10), Integer.valueOf(lf3Var2.s), a).e();
            case 11:
                i = ((ni3) obj2).b;
                i2 = ((ni3) obj).b;
                break;
            case 12:
                int i11 = (ygc.h(((Integer) obj).intValue()).Z > ygc.h(((Integer) obj2).intValue()).Z ? 1 : (ygc.h(((Integer) obj).intValue()).Z == ygc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i11 > 0) {
                    return 1;
                }
                if (i11 < 0) {
                    return -1;
                }
                return 0;
            case 13:
                int i12 = ((qn3) obj).b;
                int i13 = ((qn3) obj2).b;
                if (i12 < i13) {
                    return 1;
                }
                if (i12 > i13) {
                    return -1;
                }
                return 0;
            case 14:
                Integer num3 = 0;
                HashMap hashMap = tx3.h;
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
                ga9 ga9Var = (ga9) obj2;
                String str = ((ga9) obj).f;
                if (str != null && str.equals("❤")) {
                    i3 = -1;
                } else {
                    i3 = 0;
                }
                String str2 = ga9Var.f;
                return i3 - ((str2 == null || !str2.equals("❤")) ? 0 : 0);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                int i14 = (((yd4) obj).a > ((yd4) obj2).a ? 1 : (((yd4) obj).a == ((yd4) obj2).a ? 0 : -1));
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
                List list3 = fp4.r;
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
                return fw4.a((fw4) obj, (fw4) obj2);
            case 22:
                return Long.compare(((fw4) obj).b(), ((fw4) obj2).b());
            case 23:
                return Integer.compare(((m65) obj2).b, ((m65) obj).b);
            case 24:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 25:
                return ((tk5) obj).a.compareTo(((tk5) obj2).a);
            case 26:
                int i16 = ((gx2) obj).l;
                int i17 = ((gx2) obj2).l;
                if (i16 > i17) {
                    return -1;
                }
                if (i16 < i17) {
                    return 1;
                }
                return 0;
            case 27:
            default:
                i = ((pd6) obj2).c;
                i2 = ((pd6) obj).c;
                break;
            case 28:
                return (int) (((TL_phone.groupCallDonor) obj2).stars - ((TL_phone.groupCallDonor) obj).stars);
        }
        return i - i2;
    }

    public c23(qd6 qd6Var, byte b) {
        this.a = b;
    }
}
