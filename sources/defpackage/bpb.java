package defpackage;

import java.util.Arrays;
import java.util.HashMap;
public final class bpb implements xr3 {
    public final ppb a;
    public final int b;
    public final gpb c;
    public final long d;
    public final long e;
    public final long f;
    public final int g;

    public bpb(ppb ppbVar, int i, gpb gpbVar, long j, long j2, long j3, int i2) {
        this.a = ppbVar;
        this.b = i;
        this.c = gpbVar;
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
        ppb ppbVar = this.a;
        if (!ppbVar.h) {
            if (this.b == ppbVar.g) {
                ppbVar.s();
                gpb gpbVar = this.c;
                if (str3 == null) {
                    ppbVar.H = null;
                    ppbVar.z = false;
                    if (!ppbVar.A) {
                        ppbVar.y = false;
                        kpb kpbVar = ppbVar.D;
                        if (kpbVar != null) {
                            kpbVar.r();
                            return;
                        }
                        return;
                    }
                    gpbVar.c = true;
                    ppbVar.m();
                    return;
                }
                ppbVar.A = true;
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
                gpbVar.a = sb2.toString();
                gpbVar.b = Arrays.copyOf(iArr3, i5);
                if (z) {
                    gpbVar.c = true;
                    ppbVar.H = null;
                    ppbVar.z = false;
                    ppbVar.l = -1;
                    HashMap hashMap = ppbVar.t;
                    if (ppbVar.p != null) {
                        jpb jpbVar = new jpb();
                        int i11 = this.g;
                        jpbVar.a = i11;
                        jpbVar.b = ppbVar.l();
                        Long l = (Long) hashMap.get(Integer.valueOf(i11));
                        Long l2 = (Long) hashMap.get(Integer.valueOf(i11 + 1));
                        long j5 = -1;
                        if (l != null) {
                            j = l.longValue();
                        } else {
                            j = -1;
                        }
                        jpbVar.c = j;
                        if (l2 != null) {
                            j2 = l2.longValue();
                        } else {
                            j2 = -1;
                        }
                        jpbVar.d = j2;
                        long j6 = ppbVar.u;
                        if (j6 != Long.MAX_VALUE) {
                            j5 = j6;
                        }
                        jpbVar.e = j5;
                        jpbVar.f = gpbVar.a;
                        jpbVar.g = gpbVar.b;
                        c0d c0dVar = ppbVar.p;
                        sr7 sr7Var = c0dVar.a;
                        sr7Var.a.b(new pf2(sr7Var, c0dVar.b, c0dVar.c, jpbVar, c0dVar.d));
                    }
                }
                ppbVar.o();
                if (z) {
                    ppbVar.m();
                }
            }
        }
    }
}
