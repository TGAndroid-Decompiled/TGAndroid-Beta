package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class l67 implements cx6, bx6 {
    public final cx6[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public bx6 f;
    public x6c h;
    public cx6[] n;
    public hs2 r;

    public l67(dk7 dk7Var, long[] jArr, cx6... cx6VarArr) {
        this.a = cx6VarArr;
        nr5 nr5Var = pr5.b;
        ce9 ce9Var = ce9.e;
        this.r = new hs2(ce9Var, ce9Var);
        this.c = new IdentityHashMap();
        this.n = new cx6[0];
        this.b = new boolean[cx6VarArr.length];
        for (int i = 0; i < cx6VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new twb(cx6VarArr[i], j);
            }
        }
    }

    @Override
    public final void a(cx6 cx6Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(cx6Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        cx6[] cx6VarArr = this.a;
        int i = 0;
        for (cx6 cx6Var2 : cx6VarArr) {
            i += cx6Var2.q().a;
        }
        w6c[] w6cVarArr = new w6c[i];
        int i2 = 0;
        for (int i3 = 0; i3 < cx6VarArr.length; i3++) {
            x6c q = cx6VarArr[i3].q();
            int i4 = q.a;
            int i5 = 0;
            while (i5 < i4) {
                w6c a = q.a(i5);
                int i6 = a.a;
                kq4[] kq4VarArr = new kq4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    kq4 kq4Var = a.d[i7];
                    jq4 a2 = kq4Var.a();
                    String str = kq4Var.n;
                    cx6[] cx6VarArr2 = cx6VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = kq4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    kq4VarArr[i7] = new kq4(a2);
                    i7++;
                    cx6VarArr = cx6VarArr2;
                }
                cx6[] cx6VarArr3 = cx6VarArr;
                w6c w6cVar = new w6c(i3 + ":" + a.b, kq4VarArr);
                this.e.put(w6cVar, a);
                w6cVarArr[i2] = w6cVar;
                i5++;
                i2++;
                cx6VarArr = cx6VarArr3;
            }
        }
        this.h = new x6c(w6cVarArr);
        bx6 bx6Var = this.f;
        bx6Var.getClass();
        bx6Var.a(this);
    }

    @Override
    public final long c(l84[] l84VarArr, boolean[] zArr, tx9[] tx9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        tx9 tx9Var;
        int[] iArr;
        Integer num;
        int intValue;
        int[] iArr2 = new int[l84VarArr.length];
        int[] iArr3 = new int[l84VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = l84VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            tx9 tx9Var2 = tx9VarArr[i2];
            if (tx9Var2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(tx9Var2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr2[i2] = intValue;
            l84 l84Var = l84VarArr[i2];
            if (l84Var != null) {
                String str = l84Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = l84VarArr.length;
        tx9[] tx9VarArr2 = new tx9[length2];
        tx9[] tx9VarArr3 = new tx9[l84VarArr.length];
        l84[] l84VarArr2 = new l84[l84VarArr.length];
        cx6[] cx6VarArr = this.a;
        ArrayList arrayList = new ArrayList(cx6VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < cx6VarArr.length) {
            int i4 = i;
            while (i4 < l84VarArr.length) {
                if (iArr2[i4] == i3) {
                    tx9Var = tx9VarArr[i4];
                } else {
                    tx9Var = null;
                }
                tx9VarArr3[i4] = tx9Var;
                if (iArr3[i4] == i3) {
                    l84 l84Var2 = l84VarArr[i4];
                    l84Var2.getClass();
                    iArr = iArr2;
                    w6c w6cVar = (w6c) this.e.get(l84Var2.c());
                    w6cVar.getClass();
                    l84VarArr2[i4] = new k67(l84Var2, w6cVar);
                } else {
                    iArr = iArr2;
                    l84VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            cx6[] cx6VarArr2 = cx6VarArr;
            int i5 = i3;
            long c = cx6VarArr2[i3].c(l84VarArr2, zArr, tx9VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = c;
            } else if (c != j2) {
                qmb.g("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < l84VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    tx9 tx9Var3 = tx9VarArr3[i6];
                    tx9Var3.getClass();
                    tx9VarArr2[i6] = tx9VarArr3[i6];
                    identityHashMap.put(tx9Var3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (tx9VarArr3[i6] != null) {
                        z2 = false;
                    }
                    x1f.p(z2);
                }
            }
            if (z) {
                arrayList.add(cx6VarArr2[i5]);
            }
            i3 = i5 + 1;
            cx6VarArr = cx6VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(tx9VarArr2, i7, tx9VarArr, i7, length2);
        this.n = (cx6[]) arrayList.toArray(new cx6[i7]);
        this.r = new hs2(arrayList, lye.b(arrayList, new b41((byte) 16)));
        return j2;
    }

    @Override
    public final void d() {
        for (cx6 cx6Var : this.a) {
            cx6Var.d();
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
    public final long h(long j, u3a u3aVar) {
        cx6 cx6Var;
        cx6[] cx6VarArr = this.n;
        if (cx6VarArr.length > 0) {
            cx6Var = cx6VarArr[0];
        } else {
            cx6Var = this.a[0];
        }
        return cx6Var.h(j, u3aVar);
    }

    @Override
    public final void j() {
        for (cx6 cx6Var : this.a) {
            cx6Var.j();
        }
    }

    @Override
    public final long k(long j) {
        long k = this.n[0].k(j);
        int i = 1;
        while (true) {
            cx6[] cx6VarArr = this.n;
            if (i < cx6VarArr.length) {
                if (cx6VarArr[i].k(k) == k) {
                    i++;
                } else {
                    qmb.g("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return k;
            }
        }
    }

    @Override
    public final void l(long j) {
        for (cx6 cx6Var : this.n) {
            cx6Var.l(j);
        }
    }

    @Override
    public final long n() {
        long j;
        cx6 cx6Var;
        cx6[] cx6VarArr = this.n;
        int length = cx6VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            cx6 cx6Var2 = cx6VarArr[i];
            long n = cx6Var2.n();
            if (n != j2) {
                if (j3 == j2) {
                    cx6[] cx6VarArr2 = this.n;
                    int length2 = cx6VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (cx6Var = cx6VarArr2[i2]) == cx6Var2) {
                            break;
                        } else if (cx6Var.k(n) == n) {
                            i2++;
                            j2 = j;
                        } else {
                            qmb.g("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = n;
                } else {
                    j = j2;
                    if (n != j3) {
                        qmb.g("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && cx6Var2.k(j3) != j3) {
                    qmb.g("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void o(bx6 bx6Var, long j) {
        this.f = bx6Var;
        ArrayList arrayList = this.d;
        cx6[] cx6VarArr = this.a;
        Collections.addAll(arrayList, cx6VarArr);
        for (cx6 cx6Var : cx6VarArr) {
            cx6Var.o(this, j);
        }
    }

    @Override
    public final x6c q() {
        x6c x6cVar = this.h;
        x6cVar.getClass();
        return x6cVar;
    }

    @Override
    public final boolean r(de6 de6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((cx6) arrayList.get(i)).r(de6Var);
            }
            return false;
        }
        return this.r.r(de6Var);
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
    public final void z(fda fdaVar) {
        cx6 cx6Var = (cx6) fdaVar;
        bx6 bx6Var = this.f;
        bx6Var.getClass();
        bx6Var.z(this);
    }
}
