package defpackage;

import java.util.Arrays;
import java.util.HashMap;
public final class bhb implements xp3 {
    public final uhb a;
    public final int b;
    public final long[] c;
    public final khb d;
    public final long[] e;
    public final long f;
    public final long g;
    public final int h;

    public bhb(uhb uhbVar, int i, long[] jArr, khb khbVar, long[] jArr2, long j, long j2, int i2) {
        this.a = uhbVar;
        this.b = i;
        this.c = jArr;
        this.d = khbVar;
        this.e = jArr2;
        this.f = j;
        this.g = j2;
        this.h = i2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        int length;
        String str2;
        long j;
        long j2;
        int i;
        String str3;
        int i2;
        int i3;
        int[] iArr2 = iArr;
        uhb uhbVar = this.a;
        HashMap hashMap = uhbVar.u;
        if (!uhbVar.i) {
            if (this.b == uhbVar.h) {
                uhbVar.B();
                long j3 = this.c[0];
                if (j3 != Long.MAX_VALUE) {
                    uhbVar.v = Math.min(uhbVar.v, Math.max(j3, 1L));
                }
                khb khbVar = this.d;
                if (str == null) {
                    uhbVar.I = null;
                    uhbVar.o = null;
                    uhbVar.A = false;
                    if (!uhbVar.B) {
                        uhbVar.z = false;
                        ohb ohbVar = uhbVar.E;
                        if (ohbVar != null) {
                            ohbVar.t();
                            return;
                        }
                        return;
                    }
                    khbVar.c = true;
                    uhbVar.q();
                    return;
                }
                uhbVar.B = true;
                long[] jArr = this.e;
                long j4 = jArr[0];
                if (j4 >= uhbVar.v) {
                    j4 = Long.MAX_VALUE;
                }
                StringBuilder sb = new StringBuilder();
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
                    if (i5 + 3 >= iArr2.length) {
                        break;
                    }
                    int i7 = i5 + 2;
                    long j5 = this.f;
                    long j6 = j5 + ((iArr2[i7] + iArr2[i]) / 2);
                    if (j6 >= this.g && j6 < j4 && iArr[i5] >= 0) {
                        int i8 = i5 + 1;
                        if (iArr[i8] <= str.length() && iArr[i5] < iArr[i8]) {
                            if (sb.length() > 0) {
                                if (i6 == i5 - 4 && (i2 = iArr[i5 - 3]) <= (i3 = iArr[i5])) {
                                    str3 = str.substring(i2, i3);
                                } else {
                                    str3 = " ";
                                }
                                sb.append(str3);
                            }
                            iArr3[i4] = sb.length();
                            sb.append((CharSequence) str, iArr[i5], iArr[i8]);
                            iArr3[i4 + 1] = sb.length();
                            int i9 = i4 + 3;
                            iArr3[i4 + 2] = (int) (j5 + iArr[i7]);
                            i4 += 4;
                            iArr3[i9] = (int) (j5 + iArr[i]);
                            i6 = i5;
                        }
                    }
                    i5 += 4;
                    iArr2 = iArr;
                }
                khbVar.a = sb.toString();
                khbVar.b = Arrays.copyOf(iArr3, i4);
                int i10 = this.h;
                if (z) {
                    if (jArr[0] < uhbVar.v) {
                        hashMap.put(Integer.valueOf(i10 + 1), Long.valueOf(jArr[0]));
                    }
                    khbVar.c = true;
                    uhbVar.I = null;
                    uhbVar.o = null;
                    uhbVar.A = false;
                    uhbVar.m = -1;
                    if (uhbVar.q != null) {
                        nhb nhbVar = new nhb();
                        nhbVar.a = i10;
                        nhbVar.b = uhbVar.p();
                        Long l = (Long) hashMap.get(Integer.valueOf(i10));
                        Long l2 = (Long) hashMap.get(Integer.valueOf(i10 + 1));
                        long j7 = -1;
                        if (l != null) {
                            j = l.longValue();
                        } else {
                            j = -1;
                        }
                        nhbVar.c = j;
                        if (l2 != null) {
                            j2 = l2.longValue();
                        } else {
                            j2 = -1;
                        }
                        nhbVar.d = j2;
                        long j8 = uhbVar.v;
                        if (j8 != Long.MAX_VALUE) {
                            j7 = j8;
                        }
                        nhbVar.e = j7;
                        nhbVar.f = khbVar.a;
                        nhbVar.g = khbVar.b;
                        nhbVar.h = true;
                        nhbVar.i = uhbVar.f.o();
                        agf agfVar = uhbVar.q;
                        cn7 cn7Var = agfVar.a;
                        cn7Var.a.b(new de2(cn7Var, agfVar.b, agfVar.c, nhbVar, agfVar.d));
                    }
                }
                if (z && (str2 = uhbVar.L) != null) {
                    thb thbVar = (thb) uhbVar.D(str2).get(Integer.valueOf(i10));
                    khb khbVar2 = (khb) uhbVar.t.get(Integer.valueOf(i10));
                    if (thbVar != null && khbVar2 != null) {
                        uhbVar.b(i10, khbVar2, thbVar);
                    }
                    uhbVar.r();
                }
                uhbVar.t();
                if (z) {
                    uhbVar.q();
                }
            }
        }
    }
}
