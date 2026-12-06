package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class v77 implements ly6, ky6 {
    public final ly6[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public ky6 f;
    public m9c h;
    public ly6[] n;
    public et2 r;

    public v77(ol7 ol7Var, long[] jArr, ly6... ly6VarArr) {
        this.a = ly6VarArr;
        ws5 ws5Var = ys5.b;
        ig9 ig9Var = ig9.e;
        this.r = new et2(ig9Var, ig9Var);
        this.c = new IdentityHashMap();
        this.n = new ly6[0];
        this.b = new boolean[ly6VarArr.length];
        for (int i = 0; i < ly6VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new lzb(ly6VarArr[i], j);
            }
        }
    }

    @Override
    public final void a(ly6 ly6Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(ly6Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        ly6[] ly6VarArr = this.a;
        int i = 0;
        for (ly6 ly6Var2 : ly6VarArr) {
            i += ly6Var2.p().a;
        }
        l9c[] l9cVarArr = new l9c[i];
        int i2 = 0;
        for (int i3 = 0; i3 < ly6VarArr.length; i3++) {
            m9c p = ly6VarArr[i3].p();
            int i4 = p.a;
            int i5 = 0;
            while (i5 < i4) {
                l9c a = p.a(i5);
                int i6 = a.a;
                or4[] or4VarArr = new or4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    or4 or4Var = a.d[i7];
                    nr4 a2 = or4Var.a();
                    String str = or4Var.n;
                    ly6[] ly6VarArr2 = ly6VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = or4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    or4VarArr[i7] = new or4(a2);
                    i7++;
                    ly6VarArr = ly6VarArr2;
                }
                ly6[] ly6VarArr3 = ly6VarArr;
                l9c l9cVar = new l9c(i3 + ":" + a.b, or4VarArr);
                this.e.put(l9cVar, a);
                l9cVarArr[i2] = l9cVar;
                i5++;
                i2++;
                ly6VarArr = ly6VarArr3;
            }
        }
        this.h = new m9c(l9cVarArr);
        ky6 ky6Var = this.f;
        ky6Var.getClass();
        ky6Var.a(this);
    }

    @Override
    public final long c(j94[] j94VarArr, boolean[] zArr, c0a[] c0aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        c0a c0aVar;
        int[] iArr;
        Integer num;
        int intValue;
        int[] iArr2 = new int[j94VarArr.length];
        int[] iArr3 = new int[j94VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = j94VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            c0a c0aVar2 = c0aVarArr[i2];
            if (c0aVar2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(c0aVar2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr2[i2] = intValue;
            j94 j94Var = j94VarArr[i2];
            if (j94Var != null) {
                String str = j94Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = j94VarArr.length;
        c0a[] c0aVarArr2 = new c0a[length2];
        c0a[] c0aVarArr3 = new c0a[j94VarArr.length];
        j94[] j94VarArr2 = new j94[j94VarArr.length];
        ly6[] ly6VarArr = this.a;
        ArrayList arrayList = new ArrayList(ly6VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < ly6VarArr.length) {
            int i4 = i;
            while (i4 < j94VarArr.length) {
                if (iArr2[i4] == i3) {
                    c0aVar = c0aVarArr[i4];
                } else {
                    c0aVar = null;
                }
                c0aVarArr3[i4] = c0aVar;
                if (iArr3[i4] == i3) {
                    j94 j94Var2 = j94VarArr[i4];
                    j94Var2.getClass();
                    iArr = iArr2;
                    l9c l9cVar = (l9c) this.e.get(j94Var2.c());
                    l9cVar.getClass();
                    j94VarArr2[i4] = new u77(j94Var2, l9cVar);
                } else {
                    iArr = iArr2;
                    j94VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            ly6[] ly6VarArr2 = ly6VarArr;
            int i5 = i3;
            long c = ly6VarArr2[i3].c(j94VarArr2, zArr, c0aVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = c;
            } else if (c != j2) {
                fpb.c("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < j94VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    c0a c0aVar3 = c0aVarArr3[i6];
                    c0aVar3.getClass();
                    c0aVarArr2[i6] = c0aVarArr3[i6];
                    identityHashMap.put(c0aVar3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (c0aVarArr3[i6] != null) {
                        z2 = false;
                    }
                    u4f.p(z2);
                }
            }
            if (z) {
                arrayList.add(ly6VarArr2[i5]);
            }
            i3 = i5 + 1;
            ly6VarArr = ly6VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(c0aVarArr2, i7, c0aVarArr, i7, length2);
        this.n = (ly6[]) arrayList.toArray(new ly6[i7]);
        this.r = new et2(arrayList, e1f.b(arrayList, new t41((byte) 16)));
        return j2;
    }

    @Override
    public final void d() {
        for (ly6 ly6Var : this.a) {
            ly6Var.d();
        }
    }

    @Override
    public final boolean e() {
        return this.r.e();
    }

    @Override
    public final long g() {
        return this.r.g();
    }

    @Override
    public final long h(long j, d6a d6aVar) {
        ly6 ly6Var;
        ly6[] ly6VarArr = this.n;
        if (ly6VarArr.length > 0) {
            ly6Var = ly6VarArr[0];
        } else {
            ly6Var = this.a[0];
        }
        return ly6Var.h(j, d6aVar);
    }

    @Override
    public final void j() {
        for (ly6 ly6Var : this.a) {
            ly6Var.j();
        }
    }

    @Override
    public final long k(long j) {
        long k = this.n[0].k(j);
        int i = 1;
        while (true) {
            ly6[] ly6VarArr = this.n;
            if (i < ly6VarArr.length) {
                if (ly6VarArr[i].k(k) == k) {
                    i++;
                } else {
                    fpb.c("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return k;
            }
        }
    }

    @Override
    public final void l(long j) {
        for (ly6 ly6Var : this.n) {
            ly6Var.l(j);
        }
    }

    @Override
    public final long n() {
        long j;
        ly6 ly6Var;
        ly6[] ly6VarArr = this.n;
        int length = ly6VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            ly6 ly6Var2 = ly6VarArr[i];
            long n = ly6Var2.n();
            if (n != j2) {
                if (j3 == j2) {
                    ly6[] ly6VarArr2 = this.n;
                    int length2 = ly6VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (ly6Var = ly6VarArr2[i2]) == ly6Var2) {
                            break;
                        } else if (ly6Var.k(n) == n) {
                            i2++;
                            j2 = j;
                        } else {
                            fpb.c("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = n;
                } else {
                    j = j2;
                    if (n != j3) {
                        fpb.c("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && ly6Var2.k(j3) != j3) {
                    fpb.c("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void o(ky6 ky6Var, long j) {
        this.f = ky6Var;
        ArrayList arrayList = this.d;
        ly6[] ly6VarArr = this.a;
        Collections.addAll(arrayList, ly6VarArr);
        for (ly6 ly6Var : ly6VarArr) {
            ly6Var.o(this, j);
        }
    }

    @Override
    public final m9c p() {
        m9c m9cVar = this.h;
        m9cVar.getClass();
        return m9cVar;
    }

    @Override
    public final void q(nfa nfaVar) {
        ly6 ly6Var = (ly6) nfaVar;
        ky6 ky6Var = this.f;
        ky6Var.getClass();
        ky6Var.q(this);
    }

    @Override
    public final boolean r(nf6 nf6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((ly6) arrayList.get(i)).r(nf6Var);
            }
            return false;
        }
        return this.r.r(nf6Var);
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
