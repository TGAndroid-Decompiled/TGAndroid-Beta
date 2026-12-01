package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class k67 implements bx6, ax6 {
    public final bx6[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public ax6 f;
    public z6c h;
    public bx6[] n;
    public hs2 r;

    public k67(dk7 dk7Var, long[] jArr, bx6... bx6VarArr) {
        this.a = bx6VarArr;
        mr5 mr5Var = or5.b;
        de9 de9Var = de9.e;
        this.r = new hs2(de9Var, de9Var);
        this.c = new IdentityHashMap();
        this.n = new bx6[0];
        this.b = new boolean[bx6VarArr.length];
        for (int i = 0; i < bx6VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new vwb(bx6VarArr[i], j);
            }
        }
    }

    @Override
    public final void a(bx6 bx6Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(bx6Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        bx6[] bx6VarArr = this.a;
        int i = 0;
        for (bx6 bx6Var2 : bx6VarArr) {
            i += bx6Var2.q().a;
        }
        y6c[] y6cVarArr = new y6c[i];
        int i2 = 0;
        for (int i3 = 0; i3 < bx6VarArr.length; i3++) {
            z6c q = bx6VarArr[i3].q();
            int i4 = q.a;
            int i5 = 0;
            while (i5 < i4) {
                y6c a = q.a(i5);
                int i6 = a.a;
                jq4[] jq4VarArr = new jq4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    jq4 jq4Var = a.d[i7];
                    iq4 a2 = jq4Var.a();
                    String str = jq4Var.n;
                    bx6[] bx6VarArr2 = bx6VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = jq4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    jq4VarArr[i7] = new jq4(a2);
                    i7++;
                    bx6VarArr = bx6VarArr2;
                }
                bx6[] bx6VarArr3 = bx6VarArr;
                y6c y6cVar = new y6c(i3 + ":" + a.b, jq4VarArr);
                this.e.put(y6cVar, a);
                y6cVarArr[i2] = y6cVar;
                i5++;
                i2++;
                bx6VarArr = bx6VarArr3;
            }
        }
        this.h = new z6c(y6cVarArr);
        ax6 ax6Var = this.f;
        ax6Var.getClass();
        ax6Var.a(this);
    }

    @Override
    public final long c(k84[] k84VarArr, boolean[] zArr, ux9[] ux9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        ux9 ux9Var;
        int[] iArr;
        Integer num;
        int intValue;
        int[] iArr2 = new int[k84VarArr.length];
        int[] iArr3 = new int[k84VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = k84VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            ux9 ux9Var2 = ux9VarArr[i2];
            if (ux9Var2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(ux9Var2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr2[i2] = intValue;
            k84 k84Var = k84VarArr[i2];
            if (k84Var != null) {
                String str = k84Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = k84VarArr.length;
        ux9[] ux9VarArr2 = new ux9[length2];
        ux9[] ux9VarArr3 = new ux9[k84VarArr.length];
        k84[] k84VarArr2 = new k84[k84VarArr.length];
        bx6[] bx6VarArr = this.a;
        ArrayList arrayList = new ArrayList(bx6VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < bx6VarArr.length) {
            int i4 = i;
            while (i4 < k84VarArr.length) {
                if (iArr2[i4] == i3) {
                    ux9Var = ux9VarArr[i4];
                } else {
                    ux9Var = null;
                }
                ux9VarArr3[i4] = ux9Var;
                if (iArr3[i4] == i3) {
                    k84 k84Var2 = k84VarArr[i4];
                    k84Var2.getClass();
                    iArr = iArr2;
                    y6c y6cVar = (y6c) this.e.get(k84Var2.c());
                    y6cVar.getClass();
                    k84VarArr2[i4] = new j67(k84Var2, y6cVar);
                } else {
                    iArr = iArr2;
                    k84VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            bx6[] bx6VarArr2 = bx6VarArr;
            int i5 = i3;
            long c = bx6VarArr2[i3].c(k84VarArr2, zArr, ux9VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = c;
            } else if (c != j2) {
                rmb.g("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < k84VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    ux9 ux9Var3 = ux9VarArr3[i6];
                    ux9Var3.getClass();
                    ux9VarArr2[i6] = ux9VarArr3[i6];
                    identityHashMap.put(ux9Var3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (ux9VarArr3[i6] != null) {
                        z2 = false;
                    }
                    y1f.p(z2);
                }
            }
            if (z) {
                arrayList.add(bx6VarArr2[i5]);
            }
            i3 = i5 + 1;
            bx6VarArr = bx6VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(ux9VarArr2, i7, ux9VarArr, i7, length2);
        this.n = (bx6[]) arrayList.toArray(new bx6[i7]);
        this.r = new hs2(arrayList, mye.b(arrayList, new b41((byte) 16)));
        return j2;
    }

    @Override
    public final void d() {
        for (bx6 bx6Var : this.a) {
            bx6Var.d();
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
    public final long h(long j, v3a v3aVar) {
        bx6 bx6Var;
        bx6[] bx6VarArr = this.n;
        if (bx6VarArr.length > 0) {
            bx6Var = bx6VarArr[0];
        } else {
            bx6Var = this.a[0];
        }
        return bx6Var.h(j, v3aVar);
    }

    @Override
    public final void j() {
        for (bx6 bx6Var : this.a) {
            bx6Var.j();
        }
    }

    @Override
    public final long k(long j) {
        long k = this.n[0].k(j);
        int i = 1;
        while (true) {
            bx6[] bx6VarArr = this.n;
            if (i < bx6VarArr.length) {
                if (bx6VarArr[i].k(k) == k) {
                    i++;
                } else {
                    rmb.g("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return k;
            }
        }
    }

    @Override
    public final void l(long j) {
        for (bx6 bx6Var : this.n) {
            bx6Var.l(j);
        }
    }

    @Override
    public final long n() {
        long j;
        bx6 bx6Var;
        bx6[] bx6VarArr = this.n;
        int length = bx6VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            bx6 bx6Var2 = bx6VarArr[i];
            long n = bx6Var2.n();
            if (n != j2) {
                if (j3 == j2) {
                    bx6[] bx6VarArr2 = this.n;
                    int length2 = bx6VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (bx6Var = bx6VarArr2[i2]) == bx6Var2) {
                            break;
                        } else if (bx6Var.k(n) == n) {
                            i2++;
                            j2 = j;
                        } else {
                            rmb.g("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = n;
                } else {
                    j = j2;
                    if (n != j3) {
                        rmb.g("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && bx6Var2.k(j3) != j3) {
                    rmb.g("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void o(ax6 ax6Var, long j) {
        this.f = ax6Var;
        ArrayList arrayList = this.d;
        bx6[] bx6VarArr = this.a;
        Collections.addAll(arrayList, bx6VarArr);
        for (bx6 bx6Var : bx6VarArr) {
            bx6Var.o(this, j);
        }
    }

    @Override
    public final z6c q() {
        z6c z6cVar = this.h;
        z6cVar.getClass();
        return z6cVar;
    }

    @Override
    public final boolean r(ce6 ce6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((bx6) arrayList.get(i)).r(ce6Var);
            }
            return false;
        }
        return this.r.r(ce6Var);
    }

    @Override
    public final long s() {
        return this.r.s();
    }

    @Override
    public final void t(long j) {
        this.r.t(j);
    }

    @Override
    public final void z(gda gdaVar) {
        bx6 bx6Var = (bx6) gdaVar;
        ax6 ax6Var = this.f;
        ax6Var.getClass();
        ax6Var.z(this);
    }
}
