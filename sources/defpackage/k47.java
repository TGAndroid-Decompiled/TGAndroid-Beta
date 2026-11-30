package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class k47 implements bv6, av6 {
    public final bv6[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public av6 f;
    public l4c h;
    public bv6[] n;
    public nr2 r;

    public k47(zh7 zh7Var, long[] jArr, bv6... bv6VarArr) {
        this.a = bv6VarArr;
        mp5 mp5Var = op5.b;
        rb9 rb9Var = rb9.e;
        this.r = new nr2(rb9Var, rb9Var);
        this.c = new IdentityHashMap();
        this.n = new bv6[0];
        this.b = new boolean[bv6VarArr.length];
        for (int i = 0; i < bv6VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new hub(bv6VarArr[i], j);
            }
        }
    }

    @Override
    public final void a(bv6 bv6Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(bv6Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        bv6[] bv6VarArr = this.a;
        int i = 0;
        for (bv6 bv6Var2 : bv6VarArr) {
            i += bv6Var2.r().a;
        }
        k4c[] k4cVarArr = new k4c[i];
        int i2 = 0;
        for (int i3 = 0; i3 < bv6VarArr.length; i3++) {
            l4c r = bv6VarArr[i3].r();
            int i4 = r.a;
            int i5 = 0;
            while (i5 < i4) {
                k4c a = r.a(i5);
                int i6 = a.a;
                ip4[] ip4VarArr = new ip4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    ip4 ip4Var = a.d[i7];
                    hp4 a2 = ip4Var.a();
                    String str = ip4Var.n;
                    bv6[] bv6VarArr2 = bv6VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = ip4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    ip4VarArr[i7] = new ip4(a2);
                    i7++;
                    bv6VarArr = bv6VarArr2;
                }
                bv6[] bv6VarArr3 = bv6VarArr;
                k4c k4cVar = new k4c(i3 + ":" + a.b, ip4VarArr);
                this.e.put(k4cVar, a);
                k4cVarArr[i2] = k4cVar;
                i5++;
                i2++;
                bv6VarArr = bv6VarArr3;
            }
        }
        this.h = new l4c(k4cVarArr);
        av6 av6Var = this.f;
        av6Var.getClass();
        av6Var.a(this);
    }

    @Override
    public final long c(n74[] n74VarArr, boolean[] zArr, jv9[] jv9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        jv9 jv9Var;
        int[] iArr;
        Integer num;
        int intValue;
        int[] iArr2 = new int[n74VarArr.length];
        int[] iArr3 = new int[n74VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = n74VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            jv9 jv9Var2 = jv9VarArr[i2];
            if (jv9Var2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(jv9Var2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr2[i2] = intValue;
            n74 n74Var = n74VarArr[i2];
            if (n74Var != null) {
                String str = n74Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = n74VarArr.length;
        jv9[] jv9VarArr2 = new jv9[length2];
        jv9[] jv9VarArr3 = new jv9[n74VarArr.length];
        n74[] n74VarArr2 = new n74[n74VarArr.length];
        bv6[] bv6VarArr = this.a;
        ArrayList arrayList = new ArrayList(bv6VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < bv6VarArr.length) {
            int i4 = i;
            while (i4 < n74VarArr.length) {
                if (iArr2[i4] == i3) {
                    jv9Var = jv9VarArr[i4];
                } else {
                    jv9Var = null;
                }
                jv9VarArr3[i4] = jv9Var;
                if (iArr3[i4] == i3) {
                    n74 n74Var2 = n74VarArr[i4];
                    n74Var2.getClass();
                    iArr = iArr2;
                    k4c k4cVar = (k4c) this.e.get(n74Var2.c());
                    k4cVar.getClass();
                    n74VarArr2[i4] = new j47(n74Var2, k4cVar);
                } else {
                    iArr = iArr2;
                    n74VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            bv6[] bv6VarArr2 = bv6VarArr;
            int i5 = i3;
            long c = bv6VarArr2[i3].c(n74VarArr2, zArr, jv9VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = c;
            } else if (c != j2) {
                wtb.i("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < n74VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    jv9 jv9Var3 = jv9VarArr3[i6];
                    jv9Var3.getClass();
                    jv9VarArr2[i6] = jv9VarArr3[i6];
                    identityHashMap.put(jv9Var3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (jv9VarArr3[i6] != null) {
                        z2 = false;
                    }
                    yye.p(z2);
                }
            }
            if (z) {
                arrayList.add(bv6VarArr2[i5]);
            }
            i3 = i5 + 1;
            bv6VarArr = bv6VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(jv9VarArr2, i7, jv9VarArr, i7, length2);
        this.n = (bv6[]) arrayList.toArray(new bv6[i7]);
        this.r = new nr2(arrayList, lve.b(arrayList, new q31((byte) 16)));
        return j2;
    }

    @Override
    public final void d() {
        for (bv6 bv6Var : this.a) {
            bv6Var.d();
        }
    }

    @Override
    public final boolean e() {
        return this.r.e();
    }

    @Override
    public final void f(vaa vaaVar) {
        bv6 bv6Var = (bv6) vaaVar;
        av6 av6Var = this.f;
        av6Var.getClass();
        av6Var.f(this);
    }

    @Override
    public final long h() {
        return this.r.h();
    }

    @Override
    public final long j(long j, l1a l1aVar) {
        bv6 bv6Var;
        bv6[] bv6VarArr = this.n;
        if (bv6VarArr.length > 0) {
            bv6Var = bv6VarArr[0];
        } else {
            bv6Var = this.a[0];
        }
        return bv6Var.j(j, l1aVar);
    }

    @Override
    public final void l() {
        for (bv6 bv6Var : this.a) {
            bv6Var.l();
        }
    }

    @Override
    public final long m(long j) {
        long m = this.n[0].m(j);
        int i = 1;
        while (true) {
            bv6[] bv6VarArr = this.n;
            if (i < bv6VarArr.length) {
                if (bv6VarArr[i].m(m) == m) {
                    i++;
                } else {
                    wtb.i("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return m;
            }
        }
    }

    @Override
    public final void n(long j) {
        for (bv6 bv6Var : this.n) {
            bv6Var.n(j);
        }
    }

    @Override
    public final long p() {
        long j;
        bv6 bv6Var;
        bv6[] bv6VarArr = this.n;
        int length = bv6VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            bv6 bv6Var2 = bv6VarArr[i];
            long p = bv6Var2.p();
            if (p != j2) {
                if (j3 == j2) {
                    bv6[] bv6VarArr2 = this.n;
                    int length2 = bv6VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (bv6Var = bv6VarArr2[i2]) == bv6Var2) {
                            break;
                        } else if (bv6Var.m(p) == p) {
                            i2++;
                            j2 = j;
                        } else {
                            wtb.i("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = p;
                } else {
                    j = j2;
                    if (p != j3) {
                        wtb.i("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && bv6Var2.m(j3) != j3) {
                    wtb.i("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void q(av6 av6Var, long j) {
        this.f = av6Var;
        ArrayList arrayList = this.d;
        bv6[] bv6VarArr = this.a;
        Collections.addAll(arrayList, bv6VarArr);
        for (bv6 bv6Var : bv6VarArr) {
            bv6Var.q(this, j);
        }
    }

    @Override
    public final l4c r() {
        l4c l4cVar = this.h;
        l4cVar.getClass();
        return l4cVar;
    }

    @Override
    public final boolean s(bc6 bc6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((bv6) arrayList.get(i)).s(bc6Var);
            }
            return false;
        }
        return this.r.s(bc6Var);
    }

    @Override
    public final long t() {
        return this.r.t();
    }

    @Override
    public final void u(long j) {
        this.r.u(j);
    }
}
