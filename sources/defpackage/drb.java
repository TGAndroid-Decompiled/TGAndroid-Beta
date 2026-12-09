package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class drb {
    public final boolean a;
    public kv9 d;
    public kv9 f;
    public kv9 h;
    public int[] j;
    public int[] l;
    public brb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final nrb x;
    public int b = Integer.MIN_VALUE;
    public int c = Integer.MIN_VALUE;
    public boolean e = false;
    public boolean g = false;
    public boolean i = false;
    public boolean k = false;
    public boolean m = false;
    public boolean o = false;
    public boolean q = false;
    public boolean s = false;
    public boolean u = true;
    public final jrb v = new jrb(0);
    public final jrb w = new jrb(-100000);

    public drb(nrb nrbVar, boolean z) {
        this.x = nrbVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, hrb hrbVar, jrb jrbVar, boolean z) {
        if (hrbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((brb) obj).a.equals(hrbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new brb(hrbVar, jrbVar));
        }
    }

    public static boolean m(int[] iArr, brb brbVar) {
        if (brbVar.c) {
            hrb hrbVar = brbVar.a;
            int i = hrbVar.a;
            int i2 = hrbVar.b;
            int i3 = iArr[i] + brbVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(kv9 kv9Var, boolean z) {
        for (jrb jrbVar : (jrb[]) ((Object[]) kv9Var.d)) {
            jrbVar.a = Integer.MIN_VALUE;
        }
        erb[] erbVarArr = (erb[]) ((Object[]) f().d);
        for (int i = 0; i < erbVarArr.length; i++) {
            int d = erbVarArr[i].d(z);
            jrb jrbVar2 = (jrb) ((Object[]) kv9Var.d)[((int[]) kv9Var.b)[i]];
            int i2 = jrbVar2.a;
            if (!z) {
                d = -d;
            }
            jrbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        krb krbVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        nrb nrbVar = this.x;
        int childCount = nrbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            grb e = nrbVar.e(i2);
            irb irbVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                krbVar = irbVar.b;
            } else {
                krbVar = irbVar.a;
            }
            hrb hrbVar = krbVar.b;
            if (z) {
                i = hrbVar.a;
            } else {
                i = hrbVar.b;
            }
            iArr[i] = Math.max(iArr[i], nrbVar.g(e, z2, z));
        }
    }

    public final kv9 c(boolean z) {
        hrb hrbVar;
        crb crbVar = new crb(hrb.class, jrb.class);
        krb[] krbVarArr = (krb[]) ((Object[]) f().c);
        int length = krbVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                hrbVar = krbVarArr[i].b;
            } else {
                hrb hrbVar2 = krbVarArr[i].b;
                hrbVar = new hrb(hrbVar2.b, hrbVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            crbVar.add(Pair.create(hrbVar, obj));
        }
        return crbVar.h();
    }

    public final brb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            kv9 kv9Var = this.f;
            if (kv9Var == null) {
                kv9Var = c(true);
                this.f = kv9Var;
            }
            if (!this.g) {
                a(kv9Var, true);
                this.g = true;
            }
            kv9 kv9Var2 = this.f;
            int i = 0;
            while (true) {
                hrb[] hrbVarArr = (hrb[]) ((Object[]) kv9Var2.c);
                if (i >= hrbVarArr.length) {
                    break;
                }
                j(arrayList, hrbVarArr[i], ((jrb[]) ((Object[]) kv9Var2.d))[i], false);
                i++;
            }
            kv9 kv9Var3 = this.h;
            if (kv9Var3 == null) {
                kv9Var3 = c(false);
                this.h = kv9Var3;
            }
            if (!this.i) {
                a(kv9Var3, false);
                this.i = true;
            }
            kv9 kv9Var4 = this.h;
            int i2 = 0;
            while (true) {
                hrb[] hrbVarArr2 = (hrb[]) ((Object[]) kv9Var4.c);
                if (i2 >= hrbVarArr2.length) {
                    break;
                }
                j(arrayList2, hrbVarArr2[i2], ((jrb[]) ((Object[]) kv9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new hrb(i3, i4), new jrb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new hrb(0, e), this.v, false);
            j(arrayList2, new hrb(e, 0), this.w, false);
            brb[] q = q(arrayList);
            brb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(brb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (brb[]) objArr;
        }
        if (!this.o) {
            kv9 kv9Var5 = this.f;
            if (kv9Var5 == null) {
                kv9Var5 = c(true);
                this.f = kv9Var5;
            }
            if (!this.g) {
                a(kv9Var5, true);
                this.g = true;
            }
            kv9 kv9Var6 = this.h;
            if (kv9Var6 == null) {
                kv9Var6 = c(false);
                this.h = kv9Var6;
            }
            if (!this.i) {
                a(kv9Var6, false);
                this.i = true;
            }
            this.o = true;
        }
        return this.n;
    }

    public final int e() {
        int max = Math.max(this.b, h());
        if (max <= 1024) {
            return max;
        }
        nrb.h("Table grid count out of bounds");
        throw null;
    }

    public final kv9 f() {
        krb krbVar;
        int i;
        int i2;
        int i3;
        krb krbVar2;
        erb erbVar;
        kv9 kv9Var = this.d;
        boolean z = this.a;
        nrb nrbVar = this.x;
        if (kv9Var == null) {
            crb crbVar = new crb(krb.class, erb.class);
            int childCount = nrbVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                irb irbVar = nrbVar.e(i4).a;
                if (z) {
                    krbVar2 = irbVar.b;
                } else {
                    krbVar2 = irbVar.a;
                }
                krb krbVar3 = krb.e;
                switch (krbVar2.a(z).a) {
                    case 3:
                        erbVar = new erb();
                        break;
                    default:
                        erbVar = new erb();
                        break;
                }
                crbVar.add(Pair.create(krbVar2, erbVar));
            }
            kv9Var = crbVar.h();
            this.d = kv9Var;
        }
        if (!this.e) {
            for (erb erbVar2 : (erb[]) ((Object[]) kv9Var.d)) {
                erbVar2.c();
            }
            int childCount2 = nrbVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                grb e = nrbVar.e(i5);
                irb irbVar2 = e.a;
                if (z) {
                    krbVar = irbVar2.b;
                    i = e.k;
                } else {
                    krbVar = irbVar2.a;
                    i = e.l;
                }
                int f = nrbVar.f(e, z, false) + nrbVar.f(e, z, true) + i;
                float f2 = krbVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                kv9 kv9Var2 = this.d;
                erb erbVar3 = (erb) ((Object[]) kv9Var2.d)[((int[]) kv9Var2.b)[i5]];
                int i7 = erbVar3.c;
                if (krbVar.c == nrb.U && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                erbVar3.c = i7 & i3;
                int a = krbVar.a(z).a(e, i6);
                erbVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        krb krbVar;
        boolean z;
        krb krbVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            nrb nrbVar = this.x;
            if (!z2) {
                int childCount = nrbVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        irb irbVar = nrbVar.e(i).a;
                        if (z3) {
                            krbVar2 = irbVar.b;
                        } else {
                            krbVar2 = irbVar.a;
                        }
                        if (krbVar2.d != 0.0f) {
                            z = true;
                            break;
                        }
                        i++;
                    } else {
                        z = false;
                        break;
                    }
                }
                this.r = z;
                this.s = true;
            }
            if (!this.r) {
                p(d(), iArr, true);
            } else {
                int[] iArr2 = this.t;
                if (iArr2 == null) {
                    iArr2 = new int[nrbVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (nrbVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = nrbVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        irb irbVar2 = nrbVar.e(i2).a;
                        if (z3) {
                            krbVar = irbVar2.b;
                        } else {
                            krbVar = irbVar2.a;
                        }
                        f += krbVar.d;
                    }
                    int i3 = -1;
                    boolean z4 = true;
                    int i4 = 0;
                    while (i4 < childCount2) {
                        int i5 = (int) ((i4 + childCount2) / 2);
                        l();
                        o(f, i5);
                        boolean p = p(d(), iArr, false);
                        if (p) {
                            i4 = i5 + 1;
                            i3 = i5;
                        } else {
                            childCount2 = i5;
                        }
                        z4 = p;
                    }
                    if (i3 > 0 && !z4) {
                        l();
                        o(f, i3);
                        p(d(), iArr, true);
                    }
                }
            }
            if (!this.u) {
                int i6 = iArr[0];
                int length = iArr.length;
                for (int i7 = 0; i7 < length; i7++) {
                    iArr[i7] = iArr[i7] - i6;
                }
            }
            this.q = true;
        }
        return this.p;
    }

    public final int h() {
        krb krbVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            nrb nrbVar = this.x;
            int childCount = nrbVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                irb irbVar = nrbVar.e(i4).a;
                if (this.a) {
                    krbVar = irbVar.b;
                } else {
                    krbVar = irbVar.a;
                }
                hrb hrbVar = krbVar.b;
                i3 = Math.max(Math.max(Math.max(i3, hrbVar.a), hrbVar.b), hrbVar.a());
            }
            if (i3 != -1) {
                i2 = i3;
            }
            int max = Math.max(0, i2);
            this.c = max;
            return max;
        }
        return i;
    }

    public final int i(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        jrb jrbVar = this.w;
        jrb jrbVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                jrbVar2.a = size;
                jrbVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            jrbVar2.a = 0;
            jrbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        jrbVar2.a = 0;
        jrbVar.a = -size;
        this.q = false;
        return g()[e()];
    }

    public final void k() {
        this.c = Integer.MIN_VALUE;
        this.d = null;
        this.f = null;
        this.h = null;
        this.j = null;
        this.l = null;
        this.n = null;
        this.p = null;
        this.t = null;
        this.s = false;
        l();
    }

    public final void l() {
        this.e = false;
        this.g = false;
        this.i = false;
        this.k = false;
        this.m = false;
        this.o = false;
        this.q = false;
    }

    public final void n(int i) {
        String str;
        if (i != Integer.MIN_VALUE && i < h()) {
            if (this.a) {
                str = "column";
            } else {
                str = "row";
            }
            nrb.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        krb krbVar;
        Arrays.fill(this.t, 0);
        nrb nrbVar = this.x;
        int childCount = nrbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            irb irbVar = nrbVar.e(i2).a;
            if (this.a) {
                krbVar = irbVar.b;
            } else {
                krbVar = irbVar.a;
            }
            float f2 = krbVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(brb[] brbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < brbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (brb brbVar : brbVarArr) {
                    z2 |= m(iArr, brbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[brbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = brbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, brbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= brbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    brb brbVar2 = brbVarArr[i5];
                    hrb hrbVar = brbVar2.a;
                    if (hrbVar.a >= hrbVar.b) {
                        brbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final brb[] q(ArrayList arrayList) {
        pac pacVar = new pac(this, (brb[]) arrayList.toArray(new brb[0]));
        int length = ((brb[][]) pacVar.d).length;
        for (int i = 0; i < length; i++) {
            pacVar.w(i);
        }
        return (brb[]) pacVar.c;
    }
}
