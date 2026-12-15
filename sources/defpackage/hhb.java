package defpackage;

import java.util.Arrays;
import java.util.HashMap;
public final class hhb implements ip3 {
    public final vhb a;
    public final int b;
    public final mhb c;
    public final long d;
    public final long e;
    public final long f;
    public final int g;

    public hhb(vhb vhbVar, int i, mhb mhbVar, long j, long j2, long j3, int i2) {
        this.a = vhbVar;
        this.b = i;
        this.c = mhbVar;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = i2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        int length;
        long j;
        long j2;
        int i;
        StringBuilder sb;
        String str2;
        int i2;
        int i3;
        String str3 = str;
        int[] iArr2 = iArr;
        vhb vhbVar = this.a;
        if (!vhbVar.h) {
            if (this.b == vhbVar.g) {
                vhbVar.s();
                mhb mhbVar = this.c;
                if (str3 == null) {
                    vhbVar.H = null;
                    vhbVar.z = false;
                    if (!vhbVar.A) {
                        vhbVar.y = false;
                        qhb qhbVar = vhbVar.D;
                        if (qhbVar != null) {
                            qhbVar.f();
                            return;
                        }
                        return;
                    }
                    mhbVar.c = true;
                    vhbVar.m();
                    return;
                }
                vhbVar.A = true;
                StringBuilder sb2 = new StringBuilder();
                if (iArr2 == null) {
                    length = 0;
                } else {
                    length = iArr2.length;
                }
                int[] iArr3 = new int[length];
                int i4 = 0;
                int i5 = 0;
                int i6 = -1;
                while (iArr2 != null) {
                    if (i4 + 3 >= iArr2.length) {
                        break;
                    }
                    int i7 = i4 + 2;
                    StringBuilder sb3 = sb2;
                    long j3 = this.d;
                    long j4 = ((iArr2[i7] + iArr2[i]) / 2) + j3;
                    int i8 = i4;
                    if (j4 >= this.e && j4 < this.f && iArr2[i8] >= 0) {
                        int i9 = i8 + 1;
                        if (iArr2[i9] <= str3.length() && iArr2[i8] < iArr2[i9]) {
                            if (sb3.length() > 0) {
                                if (i6 == i8 - 4 && (i2 = iArr2[i8 - 3]) <= (i3 = iArr2[i8])) {
                                    str2 = str3.substring(i2, i3);
                                } else {
                                    str2 = " ";
                                }
                                sb = sb3;
                                sb.append(str2);
                            } else {
                                sb = sb3;
                            }
                            iArr3[i5] = sb.length();
                            sb.append((CharSequence) str3, iArr2[i8], iArr2[i9]);
                            iArr3[i5 + 1] = sb.length();
                            int i10 = i5 + 3;
                            iArr3[i5 + 2] = (int) (iArr2[i7] + j3);
                            i5 += 4;
                            iArr3[i10] = (int) (j3 + iArr[i]);
                            i6 = i8;
                            i4 = i8 + 4;
                            str3 = str;
                            iArr2 = iArr;
                            sb2 = sb;
                        }
                    }
                    sb = sb3;
                    i4 = i8 + 4;
                    str3 = str;
                    iArr2 = iArr;
                    sb2 = sb;
                }
                mhbVar.a = sb2.toString();
                mhbVar.b = Arrays.copyOf(iArr3, i5);
                if (z) {
                    mhbVar.c = true;
                    vhbVar.H = null;
                    vhbVar.z = false;
                    vhbVar.l = -1;
                    HashMap hashMap = vhbVar.t;
                    if (vhbVar.p != null) {
                        phb phbVar = new phb();
                        int i11 = this.g;
                        phbVar.a = i11;
                        phbVar.b = vhbVar.l();
                        Long l = (Long) hashMap.get(Integer.valueOf(i11));
                        Long l2 = (Long) hashMap.get(Integer.valueOf(i11 + 1));
                        long j5 = -1;
                        if (l != null) {
                            j = l.longValue();
                        } else {
                            j = -1;
                        }
                        phbVar.c = j;
                        if (l2 != null) {
                            j2 = l2.longValue();
                        } else {
                            j2 = -1;
                        }
                        phbVar.d = j2;
                        long j6 = vhbVar.u;
                        if (j6 != Long.MAX_VALUE) {
                            j5 = j6;
                        }
                        phbVar.e = j5;
                        phbVar.f = mhbVar.a;
                        phbVar.g = mhbVar.b;
                        wpc wpcVar = vhbVar.p;
                        am7 am7Var = wpcVar.a;
                        am7Var.a.b(new me2(am7Var, wpcVar.b, wpcVar.c, phbVar, wpcVar.d));
                    }
                }
                vhbVar.o();
                if (z) {
                    vhbVar.m();
                }
            }
        }
    }
}
