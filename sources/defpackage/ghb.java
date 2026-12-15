package defpackage;

import java.util.Arrays;
import java.util.HashMap;
public final class ghb implements ip3 {
    public final shb a;
    public final int b;
    public final jhb c;
    public final long d;
    public final long e;
    public final long f;
    public final int g;

    public ghb(shb shbVar, int i, jhb jhbVar, long j, long j2, long j3, int i2) {
        this.a = shbVar;
        this.b = i;
        this.c = jhbVar;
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
        shb shbVar = this.a;
        if (!shbVar.h) {
            if (this.b == shbVar.g) {
                shbVar.p();
                jhb jhbVar = this.c;
                if (str3 == null) {
                    shbVar.G = null;
                    shbVar.y = false;
                    if (!shbVar.z) {
                        shbVar.x = false;
                        nhb nhbVar = shbVar.C;
                        if (nhbVar != null) {
                            nhbVar.f();
                            return;
                        }
                        return;
                    }
                    jhbVar.c = true;
                    shbVar.j();
                    return;
                }
                shbVar.z = true;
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
                jhbVar.a = sb2.toString();
                jhbVar.b = Arrays.copyOf(iArr3, i5);
                if (z) {
                    jhbVar.c = true;
                    shbVar.G = null;
                    shbVar.y = false;
                    shbVar.l = -1;
                    HashMap hashMap = shbVar.s;
                    if (shbVar.o != null) {
                        mhb mhbVar = new mhb();
                        int i11 = this.g;
                        mhbVar.a = i11;
                        mhbVar.b = "1/30000/1500/" + shbVar.f;
                        Long l = (Long) hashMap.get(Integer.valueOf(i11));
                        Long l2 = (Long) hashMap.get(Integer.valueOf(i11 + 1));
                        long j5 = -1;
                        if (l != null) {
                            j = l.longValue();
                        } else {
                            j = -1;
                        }
                        mhbVar.c = j;
                        if (l2 != null) {
                            j2 = l2.longValue();
                        } else {
                            j2 = -1;
                        }
                        mhbVar.d = j2;
                        long j6 = shbVar.t;
                        if (j6 != Long.MAX_VALUE) {
                            j5 = j6;
                        }
                        mhbVar.e = j5;
                        mhbVar.f = jhbVar.a;
                        mhbVar.g = jhbVar.b;
                        upc upcVar = shbVar.o;
                        zl7 zl7Var = upcVar.a;
                        zl7Var.a.b(new me2(zl7Var, upcVar.b, upcVar.c, mhbVar, upcVar.d));
                    }
                }
                shbVar.l();
                if (z) {
                    shbVar.j();
                }
            }
        }
    }
}
