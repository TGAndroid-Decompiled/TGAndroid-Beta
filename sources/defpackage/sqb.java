package defpackage;

import java.util.Arrays;
import java.util.HashMap;
public final class sqb implements xs3 {
    public final jrb a;
    public final int b;
    public final long[] c;
    public final arb d;
    public final long[] e;
    public final long f;
    public final long g;
    public final int h;

    public sqb(jrb jrbVar, int i, long[] jArr, arb arbVar, long[] jArr2, long j, long j2, int i2) {
        this.a = jrbVar;
        this.b = i;
        this.c = jArr;
        this.d = arbVar;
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
        jrb jrbVar = this.a;
        HashMap hashMap = jrbVar.u;
        if (!jrbVar.i) {
            if (this.b == jrbVar.h) {
                jrbVar.v();
                long j3 = this.c[0];
                if (j3 != Long.MAX_VALUE) {
                    jrbVar.v = Math.min(jrbVar.v, Math.max(j3, 1L));
                }
                arb arbVar = this.d;
                if (str == null) {
                    jrbVar.I = null;
                    jrbVar.o = null;
                    jrbVar.A = false;
                    if (!jrbVar.B) {
                        jrbVar.z = false;
                        erb erbVar = jrbVar.E;
                        if (erbVar != null) {
                            erbVar.p();
                            return;
                        }
                        return;
                    }
                    arbVar.c = true;
                    jrbVar.o();
                    return;
                }
                jrbVar.B = true;
                long[] jArr = this.e;
                long j4 = jArr[0];
                if (j4 >= jrbVar.v) {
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
                arbVar.a = sb.toString();
                arbVar.b = Arrays.copyOf(iArr3, i4);
                if (z) {
                    int i10 = (jArr[0] > jrbVar.v ? 1 : (jArr[0] == jrbVar.v ? 0 : -1));
                    int i11 = this.h;
                    if (i10 < 0) {
                        hashMap.put(Integer.valueOf(i11 + 1), Long.valueOf(jArr[0]));
                    }
                    arbVar.c = true;
                    jrbVar.I = null;
                    jrbVar.o = null;
                    jrbVar.A = false;
                    jrbVar.m = -1;
                    if (jrbVar.q != null) {
                        drb drbVar = new drb();
                        drbVar.a = i11;
                        drbVar.b = jrbVar.n();
                        Long l = (Long) hashMap.get(Integer.valueOf(i11));
                        Long l2 = (Long) hashMap.get(Integer.valueOf(i11 + 1));
                        long j7 = -1;
                        if (l != null) {
                            j = l.longValue();
                        } else {
                            j = -1;
                        }
                        drbVar.c = j;
                        if (l2 != null) {
                            j2 = l2.longValue();
                        } else {
                            j2 = -1;
                        }
                        drbVar.d = j2;
                        long j8 = jrbVar.v;
                        if (j8 != Long.MAX_VALUE) {
                            j7 = j8;
                        }
                        drbVar.e = j7;
                        drbVar.f = arbVar.a;
                        drbVar.g = arbVar.b;
                        sle sleVar = jrbVar.q;
                        at7 at7Var = sleVar.a;
                        at7Var.a.b(new kg2(at7Var, sleVar.b, sleVar.c, drbVar, sleVar.d));
                    }
                }
                jrbVar.q();
                if (z) {
                    jrbVar.o();
                }
            }
        }
    }
}
