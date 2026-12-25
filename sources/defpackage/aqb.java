package defpackage;

import java.util.Arrays;
import java.util.HashMap;
public final class aqb implements ct3 {
    public final rqb a;
    public final int b;
    public final long[] c;
    public final iqb d;
    public final long[] e;
    public final long f;
    public final long g;
    public final int h;

    public aqb(rqb rqbVar, int i, long[] jArr, iqb iqbVar, long[] jArr2, long j, long j2, int i2) {
        this.a = rqbVar;
        this.b = i;
        this.c = jArr;
        this.d = iqbVar;
        this.e = jArr2;
        this.f = j;
        this.g = j2;
        this.h = i2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        int length;
        long j;
        long j2;
        int i;
        String str2;
        int i2;
        int i3;
        int[] iArr2 = iArr;
        rqb rqbVar = this.a;
        HashMap hashMap = rqbVar.u;
        if (!rqbVar.i) {
            if (this.b == rqbVar.h) {
                rqbVar.v();
                long j3 = this.c[0];
                if (j3 != Long.MAX_VALUE) {
                    rqbVar.v = Math.min(rqbVar.v, Math.max(j3, 1L));
                }
                iqb iqbVar = this.d;
                if (str == null) {
                    rqbVar.I = null;
                    rqbVar.o = null;
                    rqbVar.A = false;
                    if (!rqbVar.B) {
                        rqbVar.z = false;
                        mqb mqbVar = rqbVar.E;
                        if (mqbVar != null) {
                            mqbVar.B();
                            return;
                        }
                        return;
                    }
                    iqbVar.c = true;
                    rqbVar.o();
                    return;
                }
                rqbVar.B = true;
                long[] jArr = this.e;
                long j4 = jArr[0];
                if (j4 >= rqbVar.v) {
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
                                    str2 = str.substring(i2, i3);
                                } else {
                                    str2 = " ";
                                }
                                sb.append(str2);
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
                iqbVar.a = sb.toString();
                iqbVar.b = Arrays.copyOf(iArr3, i4);
                if (z) {
                    int i10 = (jArr[0] > rqbVar.v ? 1 : (jArr[0] == rqbVar.v ? 0 : -1));
                    int i11 = this.h;
                    if (i10 < 0) {
                        hashMap.put(Integer.valueOf(i11 + 1), Long.valueOf(jArr[0]));
                    }
                    iqbVar.c = true;
                    rqbVar.I = null;
                    rqbVar.o = null;
                    rqbVar.A = false;
                    rqbVar.m = -1;
                    if (rqbVar.q != null) {
                        lqb lqbVar = new lqb();
                        lqbVar.a = i11;
                        lqbVar.b = rqbVar.n();
                        Long l = (Long) hashMap.get(Integer.valueOf(i11));
                        Long l2 = (Long) hashMap.get(Integer.valueOf(i11 + 1));
                        long j7 = -1;
                        if (l != null) {
                            j = l.longValue();
                        } else {
                            j = -1;
                        }
                        lqbVar.c = j;
                        if (l2 != null) {
                            j2 = l2.longValue();
                        } else {
                            j2 = -1;
                        }
                        lqbVar.d = j2;
                        long j8 = rqbVar.v;
                        if (j8 != Long.MAX_VALUE) {
                            j7 = j8;
                        }
                        lqbVar.e = j7;
                        lqbVar.f = iqbVar.a;
                        lqbVar.g = iqbVar.b;
                        b1d b1dVar = rqbVar.q;
                        qs7 qs7Var = b1dVar.a;
                        qs7Var.a.b(new rg2(qs7Var, b1dVar.b, b1dVar.c, lqbVar, b1dVar.d));
                    }
                }
                rqbVar.q();
                if (z) {
                    rqbVar.o();
                }
            }
        }
    }
}
