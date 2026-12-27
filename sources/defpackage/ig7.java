package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class ig7 implements c77, b77 {
    public final c77[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public b77 f;
    public w5e h;
    public c77[] n;
    public uv2 r;

    public ig7(zn2 zn2Var, long[] jArr, c77... c77VarArr) {
        this.a = c77VarArr;
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        this.r = new uv2(tq9Var, tq9Var);
        this.c = new IdentityHashMap();
        this.n = new c77[0];
        this.b = new boolean[c77VarArr.length];
        for (int i = 0; i < c77VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new qvd(c77VarArr[i], j);
            }
        }
    }

    @Override
    public final void b0(rqa rqaVar) {
        c77 c77Var = (c77) rqaVar;
        b77 b77Var = this.f;
        b77Var.getClass();
        b77Var.b0(this);
    }

    @Override
    public final long c(long j) {
        boolean z;
        c77[] c77VarArr = this.a;
        int length = c77VarArr.length;
        boolean z2 = true;
        for (int i = 0; i < length; i++) {
            if (c77VarArr[i].c(j) == j) {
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
    public final long e(ge4[] ge4VarArr, boolean[] zArr, uaa[] uaaVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        uaa uaaVar;
        int[] iArr;
        Integer num;
        int intValue;
        int[] iArr2 = new int[ge4VarArr.length];
        int[] iArr3 = new int[ge4VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = ge4VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            uaa uaaVar2 = uaaVarArr[i2];
            if (uaaVar2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(uaaVar2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr2[i2] = intValue;
            ge4 ge4Var = ge4VarArr[i2];
            if (ge4Var != null) {
                String str = ge4Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = ge4VarArr.length;
        uaa[] uaaVarArr2 = new uaa[length2];
        uaa[] uaaVarArr3 = new uaa[ge4VarArr.length];
        ge4[] ge4VarArr2 = new ge4[ge4VarArr.length];
        c77[] c77VarArr = this.a;
        ArrayList arrayList = new ArrayList(c77VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < c77VarArr.length) {
            int i4 = i;
            while (i4 < ge4VarArr.length) {
                if (iArr2[i4] == i3) {
                    uaaVar = uaaVarArr[i4];
                } else {
                    uaaVar = null;
                }
                uaaVarArr3[i4] = uaaVar;
                if (iArr3[i4] == i3) {
                    ge4 ge4Var2 = ge4VarArr[i4];
                    ge4Var2.getClass();
                    iArr = iArr2;
                    v5e v5eVar = (v5e) this.e.get(ge4Var2.c());
                    v5eVar.getClass();
                    ge4VarArr2[i4] = new hg7(ge4Var2, v5eVar);
                } else {
                    iArr = iArr2;
                    ge4VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            c77[] c77VarArr2 = c77VarArr;
            int i5 = i3;
            long e = c77VarArr2[i3].e(ge4VarArr2, zArr, uaaVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = e;
            } else if (e != j2) {
                dld.b("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < ge4VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    uaa uaaVar3 = uaaVarArr3[i6];
                    uaaVar3.getClass();
                    uaaVarArr2[i6] = uaaVarArr3[i6];
                    identityHashMap.put(uaaVar3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (uaaVarArr3[i6] != null) {
                        z2 = false;
                    }
                    i4h.q(z2);
                }
            }
            if (z) {
                arrayList.add(c77VarArr2[i5]);
            }
            i3 = i5 + 1;
            c77VarArr = c77VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(uaaVarArr2, i7, uaaVarArr, i7, length2);
        this.n = (c77[]) arrayList.toArray(new c77[i7]);
        this.r = new uv2(arrayList, j0h.b(arrayList, new j61((byte) 16)));
        return j2;
    }

    @Override
    public final boolean f() {
        return this.r.f();
    }

    @Override
    public final void g() {
        for (c77 c77Var : this.a) {
            c77Var.g();
        }
    }

    @Override
    public final long h() {
        return this.r.h();
    }

    @Override
    public final long i(long j, bha bhaVar) {
        c77 c77Var;
        c77[] c77VarArr = this.n;
        if (c77VarArr.length > 0) {
            c77Var = c77VarArr[0];
        } else {
            c77Var = this.a[0];
        }
        return c77Var.i(j, bhaVar);
    }

    @Override
    public final void k() {
        for (c77 c77Var : this.a) {
            c77Var.k();
        }
    }

    @Override
    public final long l(long j) {
        long l = this.n[0].l(j);
        int i = 1;
        while (true) {
            c77[] c77VarArr = this.n;
            if (i < c77VarArr.length) {
                if (c77VarArr[i].l(l) == l) {
                    i++;
                } else {
                    dld.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return l;
            }
        }
    }

    @Override
    public final void m(long j) {
        for (c77 c77Var : this.n) {
            c77Var.m(j);
        }
    }

    @Override
    public final long o() {
        long j;
        c77 c77Var;
        c77[] c77VarArr = this.n;
        int length = c77VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            c77 c77Var2 = c77VarArr[i];
            long o = c77Var2.o();
            if (o != j2) {
                if (j3 == j2) {
                    c77[] c77VarArr2 = this.n;
                    int length2 = c77VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (c77Var = c77VarArr2[i2]) == c77Var2) {
                            break;
                        } else if (c77Var.l(o) == o) {
                            i2++;
                            j2 = j;
                        } else {
                            dld.b("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = o;
                } else {
                    j = j2;
                    if (o != j3) {
                        dld.b("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && c77Var2.l(j3) != j3) {
                    dld.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void q(b77 b77Var, long j) {
        this.f = b77Var;
        ArrayList arrayList = this.d;
        c77[] c77VarArr = this.a;
        Collections.addAll(arrayList, c77VarArr);
        for (c77 c77Var : c77VarArr) {
            c77Var.q(this, j);
        }
    }

    @Override
    public final w5e r() {
        w5e w5eVar = this.h;
        w5eVar.getClass();
        return w5eVar;
    }

    @Override
    public final boolean s(yn6 yn6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((c77) arrayList.get(i)).s(yn6Var);
            }
            return false;
        }
        return this.r.s(yn6Var);
    }

    @Override
    public final long t() {
        return this.r.t();
    }

    @Override
    public final void v(long j) {
        this.r.v(j);
    }

    @Override
    public final void w(c77 c77Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(c77Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        c77[] c77VarArr = this.a;
        int i = 0;
        for (c77 c77Var2 : c77VarArr) {
            i += c77Var2.r().a;
        }
        v5e[] v5eVarArr = new v5e[i];
        int i2 = 0;
        for (int i3 = 0; i3 < c77VarArr.length; i3++) {
            w5e r = c77VarArr[i3].r();
            int i4 = r.a;
            int i5 = 0;
            while (i5 < i4) {
                v5e a = r.a(i5);
                int i6 = a.a;
                cx4[] cx4VarArr = new cx4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    cx4 cx4Var = a.d[i7];
                    bx4 a2 = cx4Var.a();
                    String str = cx4Var.n;
                    c77[] c77VarArr2 = c77VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = cx4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    cx4VarArr[i7] = new cx4(a2);
                    i7++;
                    c77VarArr = c77VarArr2;
                }
                c77[] c77VarArr3 = c77VarArr;
                v5e v5eVar = new v5e(i3 + ":" + a.b, cx4VarArr);
                this.e.put(v5eVar, a);
                v5eVarArr[i2] = v5eVar;
                i5++;
                i2++;
                c77VarArr = c77VarArr3;
            }
        }
        this.h = new w5e(v5eVarArr);
        b77 b77Var = this.f;
        b77Var.getClass();
        b77Var.w(this);
    }
}
