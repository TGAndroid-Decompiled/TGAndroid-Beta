package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class e57 implements vv6, uv6 {
    public final vv6[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public uv6 f;
    public v4c h;
    public vv6[] n;
    public ks2 r;

    public e57(vi7 vi7Var, long[] jArr, vv6... vv6VarArr) {
        this.a = vv6VarArr;
        iq5 iq5Var = kq5.b;
        bc9 bc9Var = bc9.e;
        this.r = new ks2(bc9Var, bc9Var);
        this.c = new IdentityHashMap();
        this.n = new vv6[0];
        this.b = new boolean[vv6VarArr.length];
        for (int i = 0; i < vv6VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new tub(vv6VarArr[i], j);
            }
        }
    }

    @Override
    public final void a(vv6 vv6Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(vv6Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        vv6[] vv6VarArr = this.a;
        int i = 0;
        for (vv6 vv6Var2 : vv6VarArr) {
            i += vv6Var2.q().a;
        }
        u4c[] u4cVarArr = new u4c[i];
        int i2 = 0;
        for (int i3 = 0; i3 < vv6VarArr.length; i3++) {
            v4c q = vv6VarArr[i3].q();
            int i4 = q.a;
            int i5 = 0;
            while (i5 < i4) {
                u4c a = q.a(i5);
                int i6 = a.a;
                np4[] np4VarArr = new np4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    np4 np4Var = a.d[i7];
                    mp4 a2 = np4Var.a();
                    String str = np4Var.n;
                    vv6[] vv6VarArr2 = vv6VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = np4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    np4VarArr[i7] = new np4(a2);
                    i7++;
                    vv6VarArr = vv6VarArr2;
                }
                vv6[] vv6VarArr3 = vv6VarArr;
                u4c u4cVar = new u4c(i3 + ":" + a.b, np4VarArr);
                this.e.put(u4cVar, a);
                u4cVarArr[i2] = u4cVar;
                i5++;
                i2++;
                vv6VarArr = vv6VarArr3;
            }
        }
        this.h = new v4c(u4cVarArr);
        uv6 uv6Var = this.f;
        uv6Var.getClass();
        uv6Var.a(this);
    }

    @Override
    public final long c(h84[] h84VarArr, boolean[] zArr, tv9[] tv9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        tv9 tv9Var;
        int[] iArr;
        Integer num;
        int intValue;
        int[] iArr2 = new int[h84VarArr.length];
        int[] iArr3 = new int[h84VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = h84VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            tv9 tv9Var2 = tv9VarArr[i2];
            if (tv9Var2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(tv9Var2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr2[i2] = intValue;
            h84 h84Var = h84VarArr[i2];
            if (h84Var != null) {
                String str = h84Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = h84VarArr.length;
        tv9[] tv9VarArr2 = new tv9[length2];
        tv9[] tv9VarArr3 = new tv9[h84VarArr.length];
        h84[] h84VarArr2 = new h84[h84VarArr.length];
        vv6[] vv6VarArr = this.a;
        ArrayList arrayList = new ArrayList(vv6VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < vv6VarArr.length) {
            int i4 = i;
            while (i4 < h84VarArr.length) {
                if (iArr2[i4] == i3) {
                    tv9Var = tv9VarArr[i4];
                } else {
                    tv9Var = null;
                }
                tv9VarArr3[i4] = tv9Var;
                if (iArr3[i4] == i3) {
                    h84 h84Var2 = h84VarArr[i4];
                    h84Var2.getClass();
                    iArr = iArr2;
                    u4c u4cVar = (u4c) this.e.get(h84Var2.c());
                    u4cVar.getClass();
                    h84VarArr2[i4] = new d57(h84Var2, u4cVar);
                } else {
                    iArr = iArr2;
                    h84VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            vv6[] vv6VarArr2 = vv6VarArr;
            int i5 = i3;
            long c = vv6VarArr2[i3].c(h84VarArr2, zArr, tv9VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = c;
            } else if (c != j2) {
                okb.g("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < h84VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    tv9 tv9Var3 = tv9VarArr3[i6];
                    tv9Var3.getClass();
                    tv9VarArr2[i6] = tv9VarArr3[i6];
                    identityHashMap.put(tv9Var3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (tv9VarArr3[i6] != null) {
                        z2 = false;
                    }
                    kze.p(z2);
                }
            }
            if (z) {
                arrayList.add(vv6VarArr2[i5]);
            }
            i3 = i5 + 1;
            vv6VarArr = vv6VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(tv9VarArr2, i7, tv9VarArr, i7, length2);
        this.n = (vv6[]) arrayList.toArray(new vv6[i7]);
        this.r = new ks2(arrayList, yve.b(arrayList, new p41((byte) 16)));
        return j2;
    }

    @Override
    public final void d() {
        for (vv6 vv6Var : this.a) {
            vv6Var.d();
        }
    }

    @Override
    public final boolean e() {
        return this.r.e();
    }

    @Override
    public final long f() {
        return this.r.f();
    }

    @Override
    public final long h(long j, t1a t1aVar) {
        vv6 vv6Var;
        vv6[] vv6VarArr = this.n;
        if (vv6VarArr.length > 0) {
            vv6Var = vv6VarArr[0];
        } else {
            vv6Var = this.a[0];
        }
        return vv6Var.h(j, t1aVar);
    }

    @Override
    public final void j() {
        for (vv6 vv6Var : this.a) {
            vv6Var.j();
        }
    }

    @Override
    public final long k(long j) {
        long k = this.n[0].k(j);
        int i = 1;
        while (true) {
            vv6[] vv6VarArr = this.n;
            if (i < vv6VarArr.length) {
                if (vv6VarArr[i].k(k) == k) {
                    i++;
                } else {
                    okb.g("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return k;
            }
        }
    }

    @Override
    public final void l(long j) {
        for (vv6 vv6Var : this.n) {
            vv6Var.l(j);
        }
    }

    @Override
    public final long n() {
        long j;
        vv6 vv6Var;
        vv6[] vv6VarArr = this.n;
        int length = vv6VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            vv6 vv6Var2 = vv6VarArr[i];
            long n = vv6Var2.n();
            if (n != j2) {
                if (j3 == j2) {
                    vv6[] vv6VarArr2 = this.n;
                    int length2 = vv6VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (vv6Var = vv6VarArr2[i2]) == vv6Var2) {
                            break;
                        } else if (vv6Var.k(n) == n) {
                            i2++;
                            j2 = j;
                        } else {
                            okb.g("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = n;
                } else {
                    j = j2;
                    if (n != j3) {
                        okb.g("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && vv6Var2.k(j3) != j3) {
                    okb.g("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void o(uv6 uv6Var, long j) {
        this.f = uv6Var;
        ArrayList arrayList = this.d;
        vv6[] vv6VarArr = this.a;
        Collections.addAll(arrayList, vv6VarArr);
        for (vv6 vv6Var : vv6VarArr) {
            vv6Var.o(this, j);
        }
    }

    @Override
    public final v4c q() {
        v4c v4cVar = this.h;
        v4cVar.getClass();
        return v4cVar;
    }

    @Override
    public final void r(bba bbaVar) {
        vv6 vv6Var = (vv6) bbaVar;
        uv6 uv6Var = this.f;
        uv6Var.getClass();
        uv6Var.r(this);
    }

    @Override
    public final boolean s(wc6 wc6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((vv6) arrayList.get(i)).s(wc6Var);
            }
            return false;
        }
        return this.r.s(wc6Var);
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
