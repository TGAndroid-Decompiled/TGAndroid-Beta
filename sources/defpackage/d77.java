package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class d77 implements tx6, sx6 {
    public final tx6[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public sx6 f;
    public r7c h;
    public tx6[] n;
    public zs2 r;

    public d77(wk7 wk7Var, long[] jArr, tx6... tx6VarArr) {
        this.a = tx6VarArr;
        gs5 gs5Var = is5.b;
        se9 se9Var = se9.e;
        this.r = new zs2(se9Var, se9Var);
        this.c = new IdentityHashMap();
        this.n = new tx6[0];
        this.b = new boolean[tx6VarArr.length];
        for (int i = 0; i < tx6VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new nxb(tx6VarArr[i], j);
            }
        }
    }

    @Override
    public final void a(tx6 tx6Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(tx6Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        tx6[] tx6VarArr = this.a;
        int i = 0;
        for (tx6 tx6Var2 : tx6VarArr) {
            i += tx6Var2.q().a;
        }
        q7c[] q7cVarArr = new q7c[i];
        int i2 = 0;
        for (int i3 = 0; i3 < tx6VarArr.length; i3++) {
            r7c q = tx6VarArr[i3].q();
            int i4 = q.a;
            int i5 = 0;
            while (i5 < i4) {
                q7c a = q.a(i5);
                int i6 = a.a;
                cr4[] cr4VarArr = new cr4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    cr4 cr4Var = a.d[i7];
                    br4 a2 = cr4Var.a();
                    String str = cr4Var.n;
                    tx6[] tx6VarArr2 = tx6VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = cr4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    cr4VarArr[i7] = new cr4(a2);
                    i7++;
                    tx6VarArr = tx6VarArr2;
                }
                tx6[] tx6VarArr3 = tx6VarArr;
                q7c q7cVar = new q7c(i3 + ":" + a.b, cr4VarArr);
                this.e.put(q7cVar, a);
                q7cVarArr[i2] = q7cVar;
                i5++;
                i2++;
                tx6VarArr = tx6VarArr3;
            }
        }
        this.h = new r7c(q7cVarArr);
        sx6 sx6Var = this.f;
        sx6Var.getClass();
        sx6Var.a(this);
    }

    @Override
    public final long c(f94[] f94VarArr, boolean[] zArr, jy9[] jy9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        jy9 jy9Var;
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
            jy9 jy9Var2 = jy9VarArr[i2];
            if (jy9Var2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(jy9Var2);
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
        jy9[] jy9VarArr2 = new jy9[length2];
        jy9[] jy9VarArr3 = new jy9[f94VarArr.length];
        f94[] f94VarArr2 = new f94[f94VarArr.length];
        tx6[] tx6VarArr = this.a;
        ArrayList arrayList = new ArrayList(tx6VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < tx6VarArr.length) {
            int i4 = i;
            while (i4 < f94VarArr.length) {
                if (iArr2[i4] == i3) {
                    jy9Var = jy9VarArr[i4];
                } else {
                    jy9Var = null;
                }
                jy9VarArr3[i4] = jy9Var;
                if (iArr3[i4] == i3) {
                    f94 f94Var2 = f94VarArr[i4];
                    f94Var2.getClass();
                    iArr = iArr2;
                    q7c q7cVar = (q7c) this.e.get(f94Var2.c());
                    q7cVar.getClass();
                    f94VarArr2[i4] = new c77(f94Var2, q7cVar);
                } else {
                    iArr = iArr2;
                    f94VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            tx6[] tx6VarArr2 = tx6VarArr;
            int i5 = i3;
            long c = tx6VarArr2[i3].c(f94VarArr2, zArr, jy9VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = c;
            } else if (c != j2) {
                jnb.g("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < f94VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    jy9 jy9Var3 = jy9VarArr3[i6];
                    jy9Var3.getClass();
                    jy9VarArr2[i6] = jy9VarArr3[i6];
                    identityHashMap.put(jy9Var3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (jy9VarArr3[i6] != null) {
                        z2 = false;
                    }
                    v2f.p(z2);
                }
            }
            if (z) {
                arrayList.add(tx6VarArr2[i5]);
            }
            i3 = i5 + 1;
            tx6VarArr = tx6VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(jy9VarArr2, i7, jy9VarArr, i7, length2);
        this.n = (tx6[]) arrayList.toArray(new tx6[i7]);
        this.r = new zs2(arrayList, jze.b(arrayList, new n41((byte) 16)));
        return j2;
    }

    @Override
    public final void d() {
        for (tx6 tx6Var : this.a) {
            tx6Var.d();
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
    public final long h(long j, k4a k4aVar) {
        tx6 tx6Var;
        tx6[] tx6VarArr = this.n;
        if (tx6VarArr.length > 0) {
            tx6Var = tx6VarArr[0];
        } else {
            tx6Var = this.a[0];
        }
        return tx6Var.h(j, k4aVar);
    }

    @Override
    public final void j() {
        for (tx6 tx6Var : this.a) {
            tx6Var.j();
        }
    }

    @Override
    public final long k(long j) {
        long k = this.n[0].k(j);
        int i = 1;
        while (true) {
            tx6[] tx6VarArr = this.n;
            if (i < tx6VarArr.length) {
                if (tx6VarArr[i].k(k) == k) {
                    i++;
                } else {
                    jnb.g("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return k;
            }
        }
    }

    @Override
    public final void l(long j) {
        for (tx6 tx6Var : this.n) {
            tx6Var.l(j);
        }
    }

    @Override
    public final long n() {
        long j;
        tx6 tx6Var;
        tx6[] tx6VarArr = this.n;
        int length = tx6VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            tx6 tx6Var2 = tx6VarArr[i];
            long n = tx6Var2.n();
            if (n != j2) {
                if (j3 == j2) {
                    tx6[] tx6VarArr2 = this.n;
                    int length2 = tx6VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (tx6Var = tx6VarArr2[i2]) == tx6Var2) {
                            break;
                        } else if (tx6Var.k(n) == n) {
                            i2++;
                            j2 = j;
                        } else {
                            jnb.g("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = n;
                } else {
                    j = j2;
                    if (n != j3) {
                        jnb.g("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && tx6Var2.k(j3) != j3) {
                    jnb.g("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void o(sx6 sx6Var, long j) {
        this.f = sx6Var;
        ArrayList arrayList = this.d;
        tx6[] tx6VarArr = this.a;
        Collections.addAll(arrayList, tx6VarArr);
        for (tx6 tx6Var : tx6VarArr) {
            tx6Var.o(this, j);
        }
    }

    @Override
    public final r7c q() {
        r7c r7cVar = this.h;
        r7cVar.getClass();
        return r7cVar;
    }

    @Override
    public final boolean r(we6 we6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((tx6) arrayList.get(i)).r(we6Var);
            }
            return false;
        }
        return this.r.r(we6Var);
    }

    @Override
    public final long s() {
        return this.r.s();
    }

    @Override
    public final void t(uda udaVar) {
        tx6 tx6Var = (tx6) udaVar;
        sx6 sx6Var = this.f;
        sx6Var.getClass();
        sx6Var.t(this);
    }

    @Override
    public final void u(long j) {
        this.r.u(j);
    }
}
