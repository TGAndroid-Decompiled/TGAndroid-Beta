package defpackage;

import android.view.MenuItem;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.tl.TL_phone;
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
        k08 k08Var;
        k08 a;
        int i;
        int i2;
        int i3;
        int i4 = -1;
        switch (this.a) {
            case 0:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 1:
                String name = ((File) obj).getName();
                byte b = c23.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 2:
                ns3 ns3Var = (ns3) obj;
                ns3 ns3Var2 = (ns3) obj2;
                int x = os3.x(8);
                int i5 = 0;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    int[] iArr = ns3Var.a;
                    jArr = ns3Var.b;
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
                    int[] iArr2 = ns3Var2.a;
                    jArr2 = ns3Var2.b;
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
                long j5 = j + j2 + (ns3Var.e ? 1L : 0L);
                if (z3) {
                    j3 = jArr2[1];
                } else {
                    j3 = 0;
                }
                if (z4) {
                    j4 = jArr2[x];
                }
                int i9 = (j5 > (j3 + j4 + (ns3Var2.e ? 1L : 0L)) ? 1 : (j5 == (j3 + j4 + (ns3Var2.e ? 1L : 0L)) ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 3:
                return Long.compare(((va3) obj2).c, ((va3) obj).c);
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
                return Integer.compare(((df3) ((List) obj).get(0)).f, ((df3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                return er2.f(kf3.c((kf3) Collections.max(list, new b23((byte) 9)), (kf3) Collections.max(list2, new b23((byte) 9)))).a(list.size(), list2.size()).b((kf3) Collections.max(list, new b23((byte) 10)), (kf3) Collections.max(list2, new b23((byte) 10)), new b23((byte) 10)).e();
            case 7:
                return ((cf3) Collections.max((List) obj)).compareTo((cf3) Collections.max((List) obj2));
            case 8:
                return ((hf3) ((List) obj).get(0)).compareTo((hf3) ((List) obj2).get(0));
            case 9:
                return kf3.c((kf3) obj, (kf3) obj2);
            case 10:
                kf3 kf3Var = (kf3) obj;
                kf3 kf3Var2 = (kf3) obj2;
                boolean z5 = kf3Var.e;
                int i10 = kf3Var.s;
                if (z5 && kf3Var.n) {
                    a = lf3.l;
                    k08Var = a;
                } else {
                    k08 k08Var2 = lf3.l;
                    k08Var = k08Var2;
                    a = k08Var2.a();
                }
                boolean z6 = kf3Var.f.F;
                gr2 gr2Var = gr2.a;
                if (z6) {
                    gr2Var = gr2Var.b(Integer.valueOf(i10), Integer.valueOf(kf3Var2.s), k08Var.a());
                }
                gr2 b2 = gr2Var.c(kf3Var.P, kf3Var2.P).b(Integer.valueOf(kf3Var.w), Integer.valueOf(kf3Var2.w), a);
                if (kf3Var.L && kf3Var.N) {
                    b2 = b2.a(kf3Var.O, kf3Var2.O);
                }
                return b2.c(kf3Var.M, kf3Var2.M).b(Integer.valueOf(i10), Integer.valueOf(kf3Var2.s), a).e();
            case 11:
                i = ((mi3) obj2).b;
                i2 = ((mi3) obj).b;
                break;
            case 12:
                int i11 = (nic.h(((Integer) obj).intValue()).Z > nic.h(((Integer) obj2).intValue()).Z ? 1 : (nic.h(((Integer) obj).intValue()).Z == nic.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i11 > 0) {
                    return 1;
                }
                if (i11 < 0) {
                    return -1;
                }
                return 0;
            case 13:
                int i12 = ((pn3) obj).b;
                int i13 = ((pn3) obj2).b;
                if (i12 < i13) {
                    return 1;
                }
                if (i12 > i13) {
                    return -1;
                }
                return 0;
            case 14:
                Integer num3 = 0;
                HashMap hashMap = ux3.h;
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
                nb9 nb9Var = (nb9) obj2;
                String str = ((nb9) obj).f;
                if (str != null && str.equals("❤")) {
                    i3 = -1;
                } else {
                    i3 = 0;
                }
                String str2 = nb9Var.f;
                return i3 - ((str2 == null || !str2.equals("❤")) ? 0 : 0);
            case 16:
                return Float.compare(((float[]) obj)[0], ((float[]) obj2)[0]);
            case 17:
                int i14 = (((he4) obj).a > ((he4) obj2).a ? 1 : (((he4) obj).a == ((he4) obj2).a ? 0 : -1));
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
                List list3 = np4.r;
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
                return nw4.a((nw4) obj, (nw4) obj2);
            case 22:
                return Long.compare(((nw4) obj).b(), ((nw4) obj2).b());
            case 23:
                return Integer.compare(((u65) obj2).b, ((u65) obj).b);
            case 24:
                return Integer.compare(((TL_wallet.walletTransaction) obj2).date, ((TL_wallet.walletTransaction) obj).date);
            case 25:
                return ((al5) obj).a.compareTo(((al5) obj2).a);
            case 26:
                int i16 = ((fx2) obj).l;
                int i17 = ((fx2) obj2).l;
                if (i16 > i17) {
                    return -1;
                }
                if (i16 < i17) {
                    return 1;
                }
                return 0;
            case 27:
            default:
                i = ((zd6) obj2).c;
                i2 = ((zd6) obj).c;
                break;
            case 28:
                return (int) (((TL_phone.groupCallDonor) obj2).stars - ((TL_phone.groupCallDonor) obj).stars);
        }
        return i - i2;
    }

    public b23(ae6 ae6Var, byte b) {
        this.a = b;
    }
}
