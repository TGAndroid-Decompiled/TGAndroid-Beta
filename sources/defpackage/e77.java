package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class e77 implements ux6, tx6 {
    public final ux6[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public tx6 f;
    public s7c h;
    public ux6[] n;
    public zs2 r;

    public e77(xk7 xk7Var, long[] jArr, ux6... ux6VarArr) {
        this.a = ux6VarArr;
        hs5 hs5Var = js5.b;
        te9 te9Var = te9.e;
        this.r = new zs2(te9Var, te9Var);
        this.c = new IdentityHashMap();
        this.n = new ux6[0];
        this.b = new boolean[ux6VarArr.length];
        for (int i = 0; i < ux6VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new oxb(ux6VarArr[i], j);
            }
        }
    }

    @Override
    public final void a(ux6 ux6Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(ux6Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        ux6[] ux6VarArr = this.a;
        int i = 0;
        for (ux6 ux6Var2 : ux6VarArr) {
            i += ux6Var2.q().a;
        }
        r7c[] r7cVarArr = new r7c[i];
        int i2 = 0;
        for (int i3 = 0; i3 < ux6VarArr.length; i3++) {
            s7c q = ux6VarArr[i3].q();
            int i4 = q.a;
            int i5 = 0;
            while (i5 < i4) {
                r7c a = q.a(i5);
                int i6 = a.a;
                dr4[] dr4VarArr = new dr4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    dr4 dr4Var = a.d[i7];
                    cr4 a2 = dr4Var.a();
                    String str = dr4Var.n;
                    ux6[] ux6VarArr2 = ux6VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = dr4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    dr4VarArr[i7] = new dr4(a2);
                    i7++;
                    ux6VarArr = ux6VarArr2;
                }
                ux6[] ux6VarArr3 = ux6VarArr;
                r7c r7cVar = new r7c(i3 + ":" + a.b, dr4VarArr);
                this.e.put(r7cVar, a);
                r7cVarArr[i2] = r7cVar;
                i5++;
                i2++;
                ux6VarArr = ux6VarArr3;
            }
        }
        this.h = new s7c(r7cVarArr);
        tx6 tx6Var = this.f;
        tx6Var.getClass();
        tx6Var.a(this);
    }

    @Override
    public final long c(f94[] f94VarArr, boolean[] zArr, ky9[] ky9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        ky9 ky9Var;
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
            ky9 ky9Var2 = ky9VarArr[i2];
            if (ky9Var2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(ky9Var2);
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
        ky9[] ky9VarArr2 = new ky9[length2];
        ky9[] ky9VarArr3 = new ky9[f94VarArr.length];
        f94[] f94VarArr2 = new f94[f94VarArr.length];
        ux6[] ux6VarArr = this.a;
        ArrayList arrayList = new ArrayList(ux6VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < ux6VarArr.length) {
            int i4 = i;
            while (i4 < f94VarArr.length) {
                if (iArr2[i4] == i3) {
                    ky9Var = ky9VarArr[i4];
                } else {
                    ky9Var = null;
                }
                ky9VarArr3[i4] = ky9Var;
                if (iArr3[i4] == i3) {
                    f94 f94Var2 = f94VarArr[i4];
                    f94Var2.getClass();
                    iArr = iArr2;
                    r7c r7cVar = (r7c) this.e.get(f94Var2.c());
                    r7cVar.getClass();
                    f94VarArr2[i4] = new d77(f94Var2, r7cVar);
                } else {
                    iArr = iArr2;
                    f94VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            ux6[] ux6VarArr2 = ux6VarArr;
            int i5 = i3;
            long c = ux6VarArr2[i3].c(f94VarArr2, zArr, ky9VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = c;
            } else if (c != j2) {
                knb.g("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < f94VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    ky9 ky9Var3 = ky9VarArr3[i6];
                    ky9Var3.getClass();
                    ky9VarArr2[i6] = ky9VarArr3[i6];
                    identityHashMap.put(ky9Var3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (ky9VarArr3[i6] != null) {
                        z2 = false;
                    }
                    w2f.p(z2);
                }
            }
            if (z) {
                arrayList.add(ux6VarArr2[i5]);
            }
            i3 = i5 + 1;
            ux6VarArr = ux6VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(ky9VarArr2, i7, ky9VarArr, i7, length2);
        this.n = (ux6[]) arrayList.toArray(new ux6[i7]);
        this.r = new zs2(arrayList, kze.b(arrayList, new n41((byte) 16)));
        return j2;
    }

    @Override
    public final void d() {
        for (ux6 ux6Var : this.a) {
            ux6Var.d();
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
    public final long h(long j, l4a l4aVar) {
        ux6 ux6Var;
        ux6[] ux6VarArr = this.n;
        if (ux6VarArr.length > 0) {
            ux6Var = ux6VarArr[0];
        } else {
            ux6Var = this.a[0];
        }
        return ux6Var.h(j, l4aVar);
    }

    @Override
    public final void j() {
        for (ux6 ux6Var : this.a) {
            ux6Var.j();
        }
    }

    @Override
    public final long k(long j) {
        long k = this.n[0].k(j);
        int i = 1;
        while (true) {
            ux6[] ux6VarArr = this.n;
            if (i < ux6VarArr.length) {
                if (ux6VarArr[i].k(k) == k) {
                    i++;
                } else {
                    knb.g("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return k;
            }
        }
    }

    @Override
    public final void l(long j) {
        for (ux6 ux6Var : this.n) {
            ux6Var.l(j);
        }
    }

    @Override
    public final long n() {
        long j;
        ux6 ux6Var;
        ux6[] ux6VarArr = this.n;
        int length = ux6VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            ux6 ux6Var2 = ux6VarArr[i];
            long n = ux6Var2.n();
            if (n != j2) {
                if (j3 == j2) {
                    ux6[] ux6VarArr2 = this.n;
                    int length2 = ux6VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (ux6Var = ux6VarArr2[i2]) == ux6Var2) {
                            break;
                        } else if (ux6Var.k(n) == n) {
                            i2++;
                            j2 = j;
                        } else {
                            knb.g("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = n;
                } else {
                    j = j2;
                    if (n != j3) {
                        knb.g("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && ux6Var2.k(j3) != j3) {
                    knb.g("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void o(tx6 tx6Var, long j) {
        this.f = tx6Var;
        ArrayList arrayList = this.d;
        ux6[] ux6VarArr = this.a;
        Collections.addAll(arrayList, ux6VarArr);
        for (ux6 ux6Var : ux6VarArr) {
            ux6Var.o(this, j);
        }
    }

    @Override
    public final s7c q() {
        s7c s7cVar = this.h;
        s7cVar.getClass();
        return s7cVar;
    }

    @Override
    public final boolean r(xe6 xe6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((ux6) arrayList.get(i)).r(xe6Var);
            }
            return false;
        }
        return this.r.r(xe6Var);
    }

    @Override
    public final long s() {
        return this.r.s();
    }

    @Override
    public final void t(vda vdaVar) {
        ux6 ux6Var = (ux6) vdaVar;
        tx6 tx6Var = this.f;
        tx6Var.getClass();
        tx6Var.t(this);
    }

    @Override
    public final void u(long j) {
        this.r.u(j);
    }
}
