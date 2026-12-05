package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class p77 implements gy6, fy6 {
    public final gy6[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public fy6 f;
    public g9c h;
    public gy6[] n;
    public at2 r;

    public p77(il7 il7Var, long[] jArr, gy6... gy6VarArr) {
        this.a = gy6VarArr;
        ps5 ps5Var = rs5.b;
        yf9 yf9Var = yf9.e;
        this.r = new at2(yf9Var, yf9Var);
        this.c = new IdentityHashMap();
        this.n = new gy6[0];
        this.b = new boolean[gy6VarArr.length];
        for (int i = 0; i < gy6VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new ezb(gy6VarArr[i], j);
            }
        }
    }

    @Override
    public final void a(gy6 gy6Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(gy6Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        gy6[] gy6VarArr = this.a;
        int i = 0;
        for (gy6 gy6Var2 : gy6VarArr) {
            i += gy6Var2.q().a;
        }
        f9c[] f9cVarArr = new f9c[i];
        int i2 = 0;
        for (int i3 = 0; i3 < gy6VarArr.length; i3++) {
            g9c q = gy6VarArr[i3].q();
            int i4 = q.a;
            int i5 = 0;
            while (i5 < i4) {
                f9c a = q.a(i5);
                int i6 = a.a;
                mr4[] mr4VarArr = new mr4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    mr4 mr4Var = a.d[i7];
                    lr4 a2 = mr4Var.a();
                    String str = mr4Var.n;
                    gy6[] gy6VarArr2 = gy6VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = mr4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    mr4VarArr[i7] = new mr4(a2);
                    i7++;
                    gy6VarArr = gy6VarArr2;
                }
                gy6[] gy6VarArr3 = gy6VarArr;
                f9c f9cVar = new f9c(i3 + ":" + a.b, mr4VarArr);
                this.e.put(f9cVar, a);
                f9cVarArr[i2] = f9cVar;
                i5++;
                i2++;
                gy6VarArr = gy6VarArr3;
            }
        }
        this.h = new g9c(f9cVarArr);
        fy6 fy6Var = this.f;
        fy6Var.getClass();
        fy6Var.a(this);
    }

    @Override
    public final long c(f94[] f94VarArr, boolean[] zArr, rz9[] rz9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        rz9 rz9Var;
        int[] iArr;
        Integer num;
        int intValue;
        int[] iArr2 = new int[f94VarArr.length];
        int[] iArr3 = new int[f94VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = f94VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            rz9 rz9Var2 = rz9VarArr[i2];
            if (rz9Var2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(rz9Var2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr2[i2] = intValue;
            f94 f94Var = f94VarArr[i2];
            if (f94Var != null) {
                String str = f94Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = f94VarArr.length;
        rz9[] rz9VarArr2 = new rz9[length2];
        rz9[] rz9VarArr3 = new rz9[f94VarArr.length];
        f94[] f94VarArr2 = new f94[f94VarArr.length];
        gy6[] gy6VarArr = this.a;
        ArrayList arrayList = new ArrayList(gy6VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < gy6VarArr.length) {
            int i4 = i;
            while (i4 < f94VarArr.length) {
                if (iArr2[i4] == i3) {
                    rz9Var = rz9VarArr[i4];
                } else {
                    rz9Var = null;
                }
                rz9VarArr3[i4] = rz9Var;
                if (iArr3[i4] == i3) {
                    f94 f94Var2 = f94VarArr[i4];
                    f94Var2.getClass();
                    iArr = iArr2;
                    f9c f9cVar = (f9c) this.e.get(f94Var2.c());
                    f9cVar.getClass();
                    f94VarArr2[i4] = new o77(f94Var2, f9cVar);
                } else {
                    iArr = iArr2;
                    f94VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            gy6[] gy6VarArr2 = gy6VarArr;
            int i5 = i3;
            long c = gy6VarArr2[i3].c(f94VarArr2, zArr, rz9VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = c;
            } else if (c != j2) {
                xob.c("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < f94VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    rz9 rz9Var3 = rz9VarArr3[i6];
                    rz9Var3.getClass();
                    rz9VarArr2[i6] = rz9VarArr3[i6];
                    identityHashMap.put(rz9Var3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (rz9VarArr3[i6] != null) {
                        z2 = false;
                    }
                    q4f.p(z2);
                }
            }
            if (z) {
                arrayList.add(gy6VarArr2[i5]);
            }
            i3 = i5 + 1;
            gy6VarArr = gy6VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(rz9VarArr2, i7, rz9VarArr, i7, length2);
        this.n = (gy6[]) arrayList.toArray(new gy6[i7]);
        this.r = new at2(arrayList, a1f.b(arrayList, new o41((byte) 16)));
        return j2;
    }

    @Override
    public final void d() {
        for (gy6 gy6Var : this.a) {
            gy6Var.d();
        }
    }

    @Override
    public final long e() {
        return this.r.e();
    }

    @Override
    public final boolean f() {
        return this.r.f();
    }

    @Override
    public final void g(cfa cfaVar) {
        gy6 gy6Var = (gy6) cfaVar;
        fy6 fy6Var = this.f;
        fy6Var.getClass();
        fy6Var.g(this);
    }

    @Override
    public final long h(long j, t5a t5aVar) {
        gy6 gy6Var;
        gy6[] gy6VarArr = this.n;
        if (gy6VarArr.length > 0) {
            gy6Var = gy6VarArr[0];
        } else {
            gy6Var = this.a[0];
        }
        return gy6Var.h(j, t5aVar);
    }

    @Override
    public final void j() {
        for (gy6 gy6Var : this.a) {
            gy6Var.j();
        }
    }

    @Override
    public final long k(long j) {
        long k = this.n[0].k(j);
        int i = 1;
        while (true) {
            gy6[] gy6VarArr = this.n;
            if (i < gy6VarArr.length) {
                if (gy6VarArr[i].k(k) == k) {
                    i++;
                } else {
                    xob.c("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return k;
            }
        }
    }

    @Override
    public final void l(long j) {
        for (gy6 gy6Var : this.n) {
            gy6Var.l(j);
        }
    }

    @Override
    public final long n() {
        long j;
        gy6 gy6Var;
        gy6[] gy6VarArr = this.n;
        int length = gy6VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            gy6 gy6Var2 = gy6VarArr[i];
            long n = gy6Var2.n();
            if (n != j2) {
                if (j3 == j2) {
                    gy6[] gy6VarArr2 = this.n;
                    int length2 = gy6VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (gy6Var = gy6VarArr2[i2]) == gy6Var2) {
                            break;
                        } else if (gy6Var.k(n) == n) {
                            i2++;
                            j2 = j;
                        } else {
                            xob.c("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = n;
                } else {
                    j = j2;
                    if (n != j3) {
                        xob.c("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && gy6Var2.k(j3) != j3) {
                    xob.c("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void o(fy6 fy6Var, long j) {
        this.f = fy6Var;
        ArrayList arrayList = this.d;
        gy6[] gy6VarArr = this.a;
        Collections.addAll(arrayList, gy6VarArr);
        for (gy6 gy6Var : gy6VarArr) {
            gy6Var.o(this, j);
        }
    }

    @Override
    public final g9c q() {
        g9c g9cVar = this.h;
        g9cVar.getClass();
        return g9cVar;
    }

    @Override
    public final boolean r(if6 if6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((gy6) arrayList.get(i)).r(if6Var);
            }
            return false;
        }
        return this.r.r(if6Var);
    }

    @Override
    public final long s() {
        return this.r.s();
    }

    @Override
    public final void t(long j) {
        this.r.t(j);
    }
}
