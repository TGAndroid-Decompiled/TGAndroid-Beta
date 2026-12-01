package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class snb {
    public final boolean a;
    public gs9 d;
    public gs9 f;
    public gs9 h;
    public int[] j;
    public int[] l;
    public qnb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final cob x;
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
    public final ynb v = new ynb(0);
    public final ynb w = new ynb(-100000);

    public snb(cob cobVar, boolean z) {
        this.x = cobVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, wnb wnbVar, ynb ynbVar, boolean z) {
        if (wnbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((qnb) obj).a.equals(wnbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new qnb(wnbVar, ynbVar));
        }
    }

    public static boolean m(int[] iArr, qnb qnbVar) {
        if (qnbVar.c) {
            wnb wnbVar = qnbVar.a;
            int i = wnbVar.a;
            int i2 = wnbVar.b;
            int i3 = iArr[i] + qnbVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(gs9 gs9Var, boolean z) {
        for (ynb ynbVar : (ynb[]) ((Object[]) gs9Var.d)) {
            ynbVar.a = Integer.MIN_VALUE;
        }
        tnb[] tnbVarArr = (tnb[]) ((Object[]) f().d);
        for (int i = 0; i < tnbVarArr.length; i++) {
            int d = tnbVarArr[i].d(z);
            ynb ynbVar2 = (ynb) ((Object[]) gs9Var.d)[((int[]) gs9Var.b)[i]];
            int i2 = ynbVar2.a;
            if (!z) {
                d = -d;
            }
            ynbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        znb znbVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        cob cobVar = this.x;
        int childCount = cobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            vnb e = cobVar.e(i2);
            xnb xnbVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                znbVar = xnbVar.b;
            } else {
                znbVar = xnbVar.a;
            }
            wnb wnbVar = znbVar.b;
            if (z) {
                i = wnbVar.a;
            } else {
                i = wnbVar.b;
            }
            iArr[i] = Math.max(iArr[i], cobVar.g(e, z2, z));
        }
    }

    public final gs9 c(boolean z) {
        wnb wnbVar;
        rnb rnbVar = new rnb(wnb.class, ynb.class);
        znb[] znbVarArr = (znb[]) ((Object[]) f().c);
        int length = znbVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                wnbVar = znbVarArr[i].b;
            } else {
                wnb wnbVar2 = znbVarArr[i].b;
                wnbVar = new wnb(wnbVar2.b, wnbVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            rnbVar.add(Pair.create(wnbVar, obj));
        }
        return rnbVar.h();
    }

    public final qnb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            gs9 gs9Var = this.f;
            if (gs9Var == null) {
                gs9Var = c(true);
                this.f = gs9Var;
            }
            if (!this.g) {
                a(gs9Var, true);
                this.g = true;
            }
            gs9 gs9Var2 = this.f;
            int i = 0;
            while (true) {
                wnb[] wnbVarArr = (wnb[]) ((Object[]) gs9Var2.c);
                if (i >= wnbVarArr.length) {
                    break;
                }
                j(arrayList, wnbVarArr[i], ((ynb[]) ((Object[]) gs9Var2.d))[i], false);
                i++;
            }
            gs9 gs9Var3 = this.h;
            if (gs9Var3 == null) {
                gs9Var3 = c(false);
                this.h = gs9Var3;
            }
            if (!this.i) {
                a(gs9Var3, false);
                this.i = true;
            }
            gs9 gs9Var4 = this.h;
            int i2 = 0;
            while (true) {
                wnb[] wnbVarArr2 = (wnb[]) ((Object[]) gs9Var4.c);
                if (i2 >= wnbVarArr2.length) {
                    break;
                }
                j(arrayList2, wnbVarArr2[i2], ((ynb[]) ((Object[]) gs9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new wnb(i3, i4), new ynb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new wnb(0, e), this.v, false);
            j(arrayList2, new wnb(e, 0), this.w, false);
            qnb[] q = q(arrayList);
            qnb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(qnb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (qnb[]) objArr;
        }
        if (!this.o) {
            gs9 gs9Var5 = this.f;
            if (gs9Var5 == null) {
                gs9Var5 = c(true);
                this.f = gs9Var5;
            }
            if (!this.g) {
                a(gs9Var5, true);
                this.g = true;
            }
            gs9 gs9Var6 = this.h;
            if (gs9Var6 == null) {
                gs9Var6 = c(false);
                this.h = gs9Var6;
            }
            if (!this.i) {
                a(gs9Var6, false);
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
        cob.h("Table grid count out of bounds");
        throw null;
    }

    public final gs9 f() {
        znb znbVar;
        int i;
        int i2;
        int i3;
        znb znbVar2;
        tnb tnbVar;
        gs9 gs9Var = this.d;
        boolean z = this.a;
        cob cobVar = this.x;
        if (gs9Var == null) {
            rnb rnbVar = new rnb(znb.class, tnb.class);
            int childCount = cobVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                xnb xnbVar = cobVar.e(i4).a;
                if (z) {
                    znbVar2 = xnbVar.b;
                } else {
                    znbVar2 = xnbVar.a;
                }
                znb znbVar3 = znb.e;
                switch (znbVar2.a(z).a) {
                    case 3:
                        tnbVar = new tnb();
                        break;
                    default:
                        tnbVar = new tnb();
                        break;
                }
                rnbVar.add(Pair.create(znbVar2, tnbVar));
            }
            gs9Var = rnbVar.h();
            this.d = gs9Var;
        }
        if (!this.e) {
            for (tnb tnbVar2 : (tnb[]) ((Object[]) gs9Var.d)) {
                tnbVar2.c();
            }
            int childCount2 = cobVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                vnb e = cobVar.e(i5);
                xnb xnbVar2 = e.a;
                if (z) {
                    znbVar = xnbVar2.b;
                    i = e.k;
                } else {
                    znbVar = xnbVar2.a;
                    i = e.l;
                }
                int f = cobVar.f(e, z, false) + cobVar.f(e, z, true) + i;
                float f2 = znbVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                gs9 gs9Var2 = this.d;
                tnb tnbVar3 = (tnb) ((Object[]) gs9Var2.d)[((int[]) gs9Var2.b)[i5]];
                int i7 = tnbVar3.c;
                if (znbVar.c == cob.U && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                tnbVar3.c = i7 & i3;
                int a = znbVar.a(z).a(e, i6);
                tnbVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        znb znbVar;
        boolean z;
        znb znbVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            cob cobVar = this.x;
            if (!z2) {
                int childCount = cobVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        xnb xnbVar = cobVar.e(i).a;
                        if (z3) {
                            znbVar2 = xnbVar.b;
                        } else {
                            znbVar2 = xnbVar.a;
                        }
                        if (znbVar2.d != 0.0f) {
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
                    iArr2 = new int[cobVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (cobVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = cobVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        xnb xnbVar2 = cobVar.e(i2).a;
                        if (z3) {
                            znbVar = xnbVar2.b;
                        } else {
                            znbVar = xnbVar2.a;
                        }
                        f += znbVar.d;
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
        znb znbVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            cob cobVar = this.x;
            int childCount = cobVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                xnb xnbVar = cobVar.e(i4).a;
                if (this.a) {
                    znbVar = xnbVar.b;
                } else {
                    znbVar = xnbVar.a;
                }
                wnb wnbVar = znbVar.b;
                i3 = Math.max(Math.max(Math.max(i3, wnbVar.a), wnbVar.b), wnbVar.a());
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
        ynb ynbVar = this.w;
        ynb ynbVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                ynbVar2.a = size;
                ynbVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            ynbVar2.a = 0;
            ynbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        ynbVar2.a = 0;
        ynbVar.a = -size;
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
            cob.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        znb znbVar;
        Arrays.fill(this.t, 0);
        cob cobVar = this.x;
        int childCount = cobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            xnb xnbVar = cobVar.e(i2).a;
            if (this.a) {
                znbVar = xnbVar.b;
            } else {
                znbVar = xnbVar.a;
            }
            float f2 = znbVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(qnb[] qnbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < qnbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (qnb qnbVar : qnbVarArr) {
                    z2 |= m(iArr, qnbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[qnbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = qnbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, qnbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= qnbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    qnb qnbVar2 = qnbVarArr[i5];
                    wnb wnbVar = qnbVar2.a;
                    if (wnbVar.a >= wnbVar.b) {
                        qnbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final qnb[] q(ArrayList arrayList) {
        g7c g7cVar = new g7c(this, (qnb[]) arrayList.toArray(new qnb[0]));
        int length = ((qnb[][]) g7cVar.d).length;
        for (int i = 0; i < length; i++) {
            g7cVar.w(i);
        }
        return (qnb[]) g7cVar.c;
    }
}
