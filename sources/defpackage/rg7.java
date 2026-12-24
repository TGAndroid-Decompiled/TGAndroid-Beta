package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class rg7 implements j77, i77 {
    public final j77[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public i77 f;
    public smc h;
    public j77[] n;
    public cw2 r;

    public rg7(ho2 ho2Var, long[] jArr, j77... j77VarArr) {
        this.a = j77VarArr;
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        this.r = new cw2(zq9Var, zq9Var);
        this.c = new IdentityHashMap();
        this.n = new j77[0];
        this.b = new boolean[j77VarArr.length];
        for (int i = 0; i < j77VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new mcc(j77VarArr[i], j);
            }
        }
    }

    @Override
    public final void R(zqa zqaVar) {
        j77 j77Var = (j77) zqaVar;
        i77 i77Var = this.f;
        i77Var.getClass();
        i77Var.R(this);
    }

    @Override
    public final long b(long j) {
        boolean z;
        j77[] j77VarArr = this.a;
        int length = j77VarArr.length;
        boolean z2 = true;
        for (int i = 0; i < length; i++) {
            if (j77VarArr[i].b(j) == j) {
                z = true;
            } else {
                z = false;
            }
            z2 &= z;
        }
        if (z2) {
            return j;
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final long d(ne4[] ne4VarArr, boolean[] zArr, cba[] cbaVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        cba cbaVar;
        int[] iArr;
        Integer num;
        int intValue;
        int[] iArr2 = new int[ne4VarArr.length];
        int[] iArr3 = new int[ne4VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = ne4VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            cba cbaVar2 = cbaVarArr[i2];
            if (cbaVar2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(cbaVar2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr2[i2] = intValue;
            ne4 ne4Var = ne4VarArr[i2];
            if (ne4Var != null) {
                String str = ne4Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = ne4VarArr.length;
        cba[] cbaVarArr2 = new cba[length2];
        cba[] cbaVarArr3 = new cba[ne4VarArr.length];
        ne4[] ne4VarArr2 = new ne4[ne4VarArr.length];
        j77[] j77VarArr = this.a;
        ArrayList arrayList = new ArrayList(j77VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < j77VarArr.length) {
            int i4 = i;
            while (i4 < ne4VarArr.length) {
                if (iArr2[i4] == i3) {
                    cbaVar = cbaVarArr[i4];
                } else {
                    cbaVar = null;
                }
                cbaVarArr3[i4] = cbaVar;
                if (iArr3[i4] == i3) {
                    ne4 ne4Var2 = ne4VarArr[i4];
                    ne4Var2.getClass();
                    iArr = iArr2;
                    rmc rmcVar = (rmc) this.e.get(ne4Var2.c());
                    rmcVar.getClass();
                    ne4VarArr2[i4] = new qg7(ne4Var2, rmcVar);
                } else {
                    iArr = iArr2;
                    ne4VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            j77[] j77VarArr2 = j77VarArr;
            int i5 = i3;
            long d = j77VarArr2[i3].d(ne4VarArr2, zArr, cbaVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = d;
            } else if (d != j2) {
                w5c.h("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < ne4VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    cba cbaVar3 = cbaVarArr3[i6];
                    cbaVar3.getClass();
                    cbaVarArr2[i6] = cbaVarArr3[i6];
                    identityHashMap.put(cbaVar3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (cbaVarArr3[i6] != null) {
                        z2 = false;
                    }
                    alf.q(z2);
                }
            }
            if (z) {
                arrayList.add(j77VarArr2[i5]);
            }
            i3 = i5 + 1;
            j77VarArr = j77VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(cbaVarArr2, i7, cbaVarArr, i7, length2);
        this.n = (j77[]) arrayList.toArray(new j77[i7]);
        this.r = new cw2(arrayList, chf.b(arrayList, new p61((byte) 16)));
        return j2;
    }

    @Override
    public final void e() {
        for (j77 j77Var : this.a) {
            j77Var.e();
        }
    }

    @Override
    public final boolean f() {
        return this.r.f();
    }

    @Override
    public final long h() {
        return this.r.h();
    }

    @Override
    public final long i(long j, jha jhaVar) {
        j77 j77Var;
        j77[] j77VarArr = this.n;
        if (j77VarArr.length > 0) {
            j77Var = j77VarArr[0];
        } else {
            j77Var = this.a[0];
        }
        return j77Var.i(j, jhaVar);
    }

    @Override
    public final void k() {
        for (j77 j77Var : this.a) {
            j77Var.k();
        }
    }

    @Override
    public final long m(long j) {
        long m = this.n[0].m(j);
        int i = 1;
        while (true) {
            j77[] j77VarArr = this.n;
            if (i < j77VarArr.length) {
                if (j77VarArr[i].m(m) == m) {
                    i++;
                } else {
                    w5c.h("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return m;
            }
        }
    }

    @Override
    public final void n(long j) {
        for (j77 j77Var : this.n) {
            j77Var.n(j);
        }
    }

    @Override
    public final long p() {
        long j;
        j77 j77Var;
        j77[] j77VarArr = this.n;
        int length = j77VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            j77 j77Var2 = j77VarArr[i];
            long p = j77Var2.p();
            if (p != j2) {
                if (j3 == j2) {
                    j77[] j77VarArr2 = this.n;
                    int length2 = j77VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (j77Var = j77VarArr2[i2]) == j77Var2) {
                            break;
                        } else if (j77Var.m(p) == p) {
                            i2++;
                            j2 = j;
                        } else {
                            w5c.h("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = p;
                } else {
                    j = j2;
                    if (p != j3) {
                        w5c.h("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && j77Var2.m(j3) != j3) {
                    w5c.h("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void q(i77 i77Var, long j) {
        this.f = i77Var;
        ArrayList arrayList = this.d;
        j77[] j77VarArr = this.a;
        Collections.addAll(arrayList, j77VarArr);
        for (j77 j77Var : j77VarArr) {
            j77Var.q(this, j);
        }
    }

    @Override
    public final void r(j77 j77Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(j77Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        j77[] j77VarArr = this.a;
        int i = 0;
        for (j77 j77Var2 : j77VarArr) {
            i += j77Var2.s().a;
        }
        rmc[] rmcVarArr = new rmc[i];
        int i2 = 0;
        for (int i3 = 0; i3 < j77VarArr.length; i3++) {
            smc s = j77VarArr[i3].s();
            int i4 = s.a;
            int i5 = 0;
            while (i5 < i4) {
                rmc a = s.a(i5);
                int i6 = a.a;
                ix4[] ix4VarArr = new ix4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    ix4 ix4Var = a.d[i7];
                    hx4 a2 = ix4Var.a();
                    String str = ix4Var.n;
                    j77[] j77VarArr2 = j77VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = ix4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    ix4VarArr[i7] = new ix4(a2);
                    i7++;
                    j77VarArr = j77VarArr2;
                }
                j77[] j77VarArr3 = j77VarArr;
                rmc rmcVar = new rmc(i3 + ":" + a.b, ix4VarArr);
                this.e.put(rmcVar, a);
                rmcVarArr[i2] = rmcVar;
                i5++;
                i2++;
                j77VarArr = j77VarArr3;
            }
        }
        this.h = new smc(rmcVarArr);
        i77 i77Var = this.f;
        i77Var.getClass();
        i77Var.r(this);
    }

    @Override
    public final smc s() {
        smc smcVar = this.h;
        smcVar.getClass();
        return smcVar;
    }

    @Override
    public final boolean t(fo6 fo6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((j77) arrayList.get(i)).t(fo6Var);
            }
            return false;
        }
        return this.r.t(fo6Var);
    }

    @Override
    public final long v() {
        return this.r.v();
    }

    @Override
    public final void w(long j) {
        this.r.w(j);
    }
}
