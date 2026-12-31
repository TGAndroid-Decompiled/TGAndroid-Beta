package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class q67 implements px6, ox6 {
    public final px6[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public ox6 f;
    public j8f h;
    public px6[] n;
    public qr2 r;

    public q67(fk7 fk7Var, long[] jArr, px6... px6VarArr) {
        this.a = px6VarArr;
        mp4 mp4Var = vr5.b;
        wd9 wd9Var = wd9.e;
        this.r = new qr2(wd9Var, wd9Var);
        this.c = new IdentityHashMap();
        this.n = new px6[0];
        this.b = new boolean[px6VarArr.length];
        for (int i = 0; i < px6VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new pye(px6VarArr[i], j);
            }
        }
    }

    @Override
    public final long b(long j) {
        boolean z;
        px6[] px6VarArr = this.a;
        int length = px6VarArr.length;
        boolean z2 = true;
        for (int i = 0; i < length; i++) {
            if (px6VarArr[i].b(j) == j) {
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
    public final boolean d() {
        return this.r.d();
    }

    @Override
    public final long f(r84[] r84VarArr, boolean[] zArr, ax9[] ax9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        ax9 ax9Var;
        int[] iArr;
        Integer num;
        int intValue;
        int[] iArr2 = new int[r84VarArr.length];
        int[] iArr3 = new int[r84VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = r84VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            ax9 ax9Var2 = ax9VarArr[i2];
            if (ax9Var2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(ax9Var2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr2[i2] = intValue;
            r84 r84Var = r84VarArr[i2];
            if (r84Var != null) {
                String str = r84Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = r84VarArr.length;
        ax9[] ax9VarArr2 = new ax9[length2];
        ax9[] ax9VarArr3 = new ax9[r84VarArr.length];
        r84[] r84VarArr2 = new r84[r84VarArr.length];
        px6[] px6VarArr = this.a;
        ArrayList arrayList = new ArrayList(px6VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < px6VarArr.length) {
            int i4 = i;
            while (i4 < r84VarArr.length) {
                if (iArr2[i4] == i3) {
                    ax9Var = ax9VarArr[i4];
                } else {
                    ax9Var = null;
                }
                ax9VarArr3[i4] = ax9Var;
                if (iArr3[i4] == i3) {
                    r84 r84Var2 = r84VarArr[i4];
                    r84Var2.getClass();
                    iArr = iArr2;
                    i8f i8fVar = (i8f) this.e.get(r84Var2.c());
                    i8fVar.getClass();
                    r84VarArr2[i4] = new p67(r84Var2, i8fVar);
                } else {
                    iArr = iArr2;
                    r84VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            px6[] px6VarArr2 = px6VarArr;
            int i5 = i3;
            long f = px6VarArr2[i3].f(r84VarArr2, zArr, ax9VarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = f;
            } else if (f != j2) {
                une.b("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < r84VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    ax9 ax9Var3 = ax9VarArr3[i6];
                    ax9Var3.getClass();
                    ax9VarArr2[i6] = ax9VarArr3[i6];
                    identityHashMap.put(ax9Var3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (ax9VarArr3[i6] != null) {
                        z2 = false;
                    }
                    a7i.q(z2);
                }
            }
            if (z) {
                arrayList.add(px6VarArr2[i5]);
            }
            i3 = i5 + 1;
            px6VarArr = px6VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(ax9VarArr2, i7, ax9VarArr, i7, length2);
        this.n = (px6[]) arrayList.toArray(new px6[i7]);
        this.r = new qr2(arrayList, w2i.b(arrayList, new v41((byte) 16)));
        return j2;
    }

    @Override
    public final void g() {
        for (px6 px6Var : this.a) {
            px6Var.g();
        }
    }

    @Override
    public final long h() {
        return this.r.h();
    }

    @Override
    public final long i(long j, b3a b3aVar) {
        px6 px6Var;
        px6[] px6VarArr = this.n;
        if (px6VarArr.length > 0) {
            px6Var = px6VarArr[0];
        } else {
            px6Var = this.a[0];
        }
        return px6Var.i(j, b3aVar);
    }

    @Override
    public final void k() {
        for (px6 px6Var : this.a) {
            px6Var.k();
        }
    }

    @Override
    public final long l(long j) {
        long l = this.n[0].l(j);
        int i = 1;
        while (true) {
            px6[] px6VarArr = this.n;
            if (i < px6VarArr.length) {
                if (px6VarArr[i].l(l) == l) {
                    i++;
                } else {
                    une.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return l;
            }
        }
    }

    @Override
    public final void m(long j) {
        for (px6 px6Var : this.n) {
            px6Var.m(j);
        }
    }

    @Override
    public final long o() {
        long j;
        px6 px6Var;
        px6[] px6VarArr = this.n;
        int length = px6VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            px6 px6Var2 = px6VarArr[i];
            long o = px6Var2.o();
            if (o != j2) {
                if (j3 == j2) {
                    px6[] px6VarArr2 = this.n;
                    int length2 = px6VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (px6Var = px6VarArr2[i2]) == px6Var2) {
                            break;
                        } else if (px6Var.l(o) == o) {
                            i2++;
                            j2 = j;
                        } else {
                            une.b("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = o;
                } else {
                    j = j2;
                    if (o != j3) {
                        une.b("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && px6Var2.l(j3) != j3) {
                    une.b("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void p(px6 px6Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(px6Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        px6[] px6VarArr = this.a;
        int i = 0;
        for (px6 px6Var2 : px6VarArr) {
            i += px6Var2.s().a;
        }
        i8f[] i8fVarArr = new i8f[i];
        int i2 = 0;
        for (int i3 = 0; i3 < px6VarArr.length; i3++) {
            j8f s = px6VarArr[i3].s();
            int i4 = s.a;
            int i5 = 0;
            while (i5 < i4) {
                i8f a = s.a(i5);
                int i6 = a.a;
                qq4[] qq4VarArr = new qq4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    qq4 qq4Var = a.d[i7];
                    pq4 a2 = qq4Var.a();
                    String str = qq4Var.n;
                    px6[] px6VarArr2 = px6VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = qq4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    qq4VarArr[i7] = new qq4(a2);
                    i7++;
                    px6VarArr = px6VarArr2;
                }
                px6[] px6VarArr3 = px6VarArr;
                i8f i8fVar = new i8f(i3 + ":" + a.b, qq4VarArr);
                this.e.put(i8fVar, a);
                i8fVarArr[i2] = i8fVar;
                i5++;
                i2++;
                px6VarArr = px6VarArr3;
            }
        }
        this.h = new j8f(i8fVarArr);
        ox6 ox6Var = this.f;
        ox6Var.getClass();
        ox6Var.p(this);
    }

    @Override
    public final void q(ox6 ox6Var, long j) {
        this.f = ox6Var;
        ArrayList arrayList = this.d;
        px6[] px6VarArr = this.a;
        Collections.addAll(arrayList, px6VarArr);
        for (px6 px6Var : px6VarArr) {
            px6Var.q(this, j);
        }
    }

    @Override
    public final void r(bca bcaVar) {
        px6 px6Var = (px6) bcaVar;
        ox6 ox6Var = this.f;
        ox6Var.getClass();
        ox6Var.r(this);
    }

    @Override
    public final j8f s() {
        j8f j8fVar = this.h;
        j8fVar.getClass();
        return j8fVar;
    }

    @Override
    public final boolean u(ie6 ie6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((px6) arrayList.get(i)).u(ie6Var);
            }
            return false;
        }
        return this.r.u(ie6Var);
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
