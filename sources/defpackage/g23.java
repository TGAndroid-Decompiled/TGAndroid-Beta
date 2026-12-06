package defpackage;

import android.view.MenuItem;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;
public final class g23 implements Comparator {
    public final byte a;

    public g23(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        long[] jArr;
        long[] jArr2;
        long j;
        long j2;
        long j3;
        r08 r08Var;
        r08 a;
        int i;
        int i2;
        int i3;
        int i4 = -1;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = h23.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                rs3 rs3Var = (rs3) obj;
                rs3 rs3Var2 = (rs3) obj2;
                int x = ss3.x(8);
                int i5 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = rs3Var.a;
                    jArr = rs3Var.b;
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
                    int[] iArr2 = rs3Var2.a;
                    jArr2 = rs3Var2.b;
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
                long j5 = j + j2 + (rs3Var.e ? 1L : 0L);
                if (z3) {
                    j3 = jArr2[1];
                } else {
                    j3 = 0;
                }
                if (z4) {
                    j4 = jArr2[x];
                }
                int i9 = (j5 > (j3 + j4 + (rs3Var2.e ? 1L : 0L)) ? 1 : (j5 == (j3 + j4 + (rs3Var2.e ? 1L : 0L)) ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 3:
                return Long.compare(((ab3) obj2).c, ((ab3) obj).c);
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
                return Integer.compare(((jf3) ((List) obj).get(0)).f, ((jf3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                return ir2.f(qf3.c((qf3) Collections.max(list, new g23((byte) 9)), (qf3) Collections.max(list2, new g23((byte) 9)))).a(list.size(), list2.size()).b((qf3) Collections.max(list, new g23((byte) 10)), (qf3) Collections.max(list2, new g23((byte) 10)), new g23((byte) 10)).e();
            case 7:
                return ((if3) Collections.max((List) obj)).compareTo((if3) Collections.max((List) obj2));
            case 8:
                return ((nf3) ((List) obj).get(0)).compareTo((nf3) ((List) obj2).get(0));
            case 9:
                return qf3.c((qf3) obj, (qf3) obj2);
            case 10:
                qf3 qf3Var = (qf3) obj;
                qf3 qf3Var2 = (qf3) obj2;
                boolean z5 = qf3Var.e;
                int i10 = qf3Var.s;
                if (z5 && qf3Var.n) {
                    a = rf3.l;
                    r08Var = a;
                } else {
                    r08 r08Var2 = rf3.l;
                    r08Var = r08Var2;
                    a = r08Var2.a();
                }
                boolean z6 = qf3Var.f.F;
                kr2 kr2Var = kr2.a;
                if (z6) {
                    kr2Var = kr2Var.b(Integer.valueOf(i10), Integer.valueOf(qf3Var2.s), r08Var.a());
                }
                kr2 b2 = kr2Var.c(qf3Var.P, qf3Var2.P).b(Integer.valueOf(qf3Var.w), Integer.valueOf(qf3Var2.w), a);
                if (qf3Var.L && qf3Var.N) {
                    b2 = b2.a(qf3Var.O, qf3Var2.O);
                }
                return b2.c(qf3Var.M, qf3Var2.M).b(Integer.valueOf(i10), Integer.valueOf(qf3Var2.s), a).e();
            case 11:
                i = ((si3) obj2).b;
                i2 = ((si3) obj).b;
                break;
            case 12:
                int i11 = (uic.h(((Integer) obj).intValue()).Z > uic.h(((Integer) obj2).intValue()).Z ? 1 : (uic.h(((Integer) obj).intValue()).Z == uic.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i11 > 0) {
                    return 1;
                }
                if (i11 < 0) {
                    return -1;
                }
                return 0;
            case 13:
                int i12 = ((vn3) obj).b;
                int i13 = ((vn3) obj2).b;
                if (i12 < i13) {
                    return 1;
                }
                if (i12 > i13) {
                    return -1;
                }
                return 0;
            case 14:
                Integer num3 = 0;
                HashMap hashMap = yx3.h;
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
                wb9 wb9Var = (wb9) obj2;
                String str = ((wb9) obj).f;
                if (str != null && str.equals("❤")) {
                    i3 = -1;
                } else {
                    i3 = 0;
                }
                String str2 = wb9Var.f;
                return i3 - ((str2 == null || !str2.equals("❤")) ? 0 : 0);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                int i14 = (((le4) obj).a > ((le4) obj2).a ? 1 : (((le4) obj).a == ((le4) obj2).a ? 0 : -1));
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
                List list3 = pp4.r;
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
                return sw4.a((sw4) obj, (sw4) obj2);
            case 22:
                return Long.compare(((sw4) obj).b(), ((sw4) obj2).b());
            case 23:
                return Integer.compare(((a75) obj2).b, ((a75) obj).b);
            case 24:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 25:
                return ((gl5) obj).a.compareTo(((gl5) obj2).a);
            case 26:
                int i16 = ((kx2) obj).l;
                int i17 = ((kx2) obj2).l;
                if (i16 > i17) {
                    return -1;
                }
                if (i16 < i17) {
                    return 1;
                }
                return 0;
            case 27:
            default:
                i = ((ee6) obj2).c;
                i2 = ((ee6) obj).c;
                break;
            case 28:
                return (int) (((TL_phone.groupCallDonor) obj2).stars - ((TL_phone.groupCallDonor) obj).stars);
        }
        return i - i2;
    }

    public g23(fe6 fe6Var, byte b) {
        this.a = b;
    }
}
