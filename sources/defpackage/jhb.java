package defpackage;

import java.util.Arrays;
import java.util.HashMap;
public final class jhb implements ip3 {
    public final xhb a;
    public final int b;
    public final ohb c;
    public final long d;
    public final long e;
    public final long f;
    public final int g;

    public jhb(xhb xhbVar, int i, ohb ohbVar, long j, long j2, long j3, int i2) {
        this.a = xhbVar;
        this.b = i;
        this.c = ohbVar;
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
        xhb xhbVar = this.a;
        if (!xhbVar.h) {
            if (this.b == xhbVar.g) {
                xhbVar.s();
                ohb ohbVar = this.c;
                if (str3 == null) {
                    xhbVar.H = null;
                    xhbVar.z = false;
                    if (!xhbVar.A) {
                        xhbVar.y = false;
                        shb shbVar = xhbVar.D;
                        if (shbVar != null) {
                            shbVar.f();
                            return;
                        }
                        return;
                    }
                    ohbVar.c = true;
                    xhbVar.m();
                    return;
                }
                xhbVar.A = true;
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
                ohbVar.a = sb2.toString();
                ohbVar.b = Arrays.copyOf(iArr3, i5);
                if (z) {
                    ohbVar.c = true;
                    xhbVar.H = null;
                    xhbVar.z = false;
                    xhbVar.l = -1;
                    HashMap hashMap = xhbVar.t;
                    if (xhbVar.p != null) {
                        rhb rhbVar = new rhb();
                        int i11 = this.g;
                        rhbVar.a = i11;
                        rhbVar.b = xhbVar.l();
                        Long l = (Long) hashMap.get(Integer.valueOf(i11));
                        Long l2 = (Long) hashMap.get(Integer.valueOf(i11 + 1));
                        long j5 = -1;
                        if (l != null) {
                            j = l.longValue();
                        } else {
                            j = -1;
                        }
                        rhbVar.c = j;
                        if (l2 != null) {
                            j2 = l2.longValue();
                        } else {
                            j2 = -1;
                        }
                        rhbVar.d = j2;
                        long j6 = xhbVar.u;
                        if (j6 != Long.MAX_VALUE) {
                            j5 = j6;
                        }
                        rhbVar.e = j5;
                        rhbVar.f = ohbVar.a;
                        rhbVar.g = ohbVar.b;
                        ypc ypcVar = xhbVar.p;
                        cm7 cm7Var = ypcVar.a;
                        cm7Var.a.b(new me2(cm7Var, ypcVar.b, ypcVar.c, rhbVar, ypcVar.d));
                    }
                }
                xhbVar.o();
                if (z) {
                    xhbVar.m();
                }
            }
        }
    }
}
