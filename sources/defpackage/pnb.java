package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class pnb {
    public final boolean a;
    public ds9 d;
    public ds9 f;
    public ds9 h;
    public int[] j;
    public int[] l;
    public nnb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final znb x;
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
    public final vnb v = new vnb(0);
    public final vnb w = new vnb(-100000);

    public pnb(znb znbVar, boolean z) {
        this.x = znbVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, tnb tnbVar, vnb vnbVar, boolean z) {
        if (tnbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((nnb) obj).a.equals(tnbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new nnb(tnbVar, vnbVar));
        }
    }

    public static boolean m(int[] iArr, nnb nnbVar) {
        if (nnbVar.c) {
            tnb tnbVar = nnbVar.a;
            int i = tnbVar.a;
            int i2 = tnbVar.b;
            int i3 = iArr[i] + nnbVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(ds9 ds9Var, boolean z) {
        for (vnb vnbVar : (vnb[]) ((Object[]) ds9Var.d)) {
            vnbVar.a = Integer.MIN_VALUE;
        }
        qnb[] qnbVarArr = (qnb[]) ((Object[]) f().d);
        for (int i = 0; i < qnbVarArr.length; i++) {
            int d = qnbVarArr[i].d(z);
            vnb vnbVar2 = (vnb) ((Object[]) ds9Var.d)[((int[]) ds9Var.b)[i]];
            int i2 = vnbVar2.a;
            if (!z) {
                d = -d;
            }
            vnbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        wnb wnbVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        znb znbVar = this.x;
        int childCount = znbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            snb e = znbVar.e(i2);
            unb unbVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                wnbVar = unbVar.b;
            } else {
                wnbVar = unbVar.a;
            }
            tnb tnbVar = wnbVar.b;
            if (z) {
                i = tnbVar.a;
            } else {
                i = tnbVar.b;
            }
            iArr[i] = Math.max(iArr[i], znbVar.g(e, z2, z));
        }
    }

    public final ds9 c(boolean z) {
        tnb tnbVar;
        onb onbVar = new onb(tnb.class, vnb.class);
        wnb[] wnbVarArr = (wnb[]) ((Object[]) f().c);
        int length = wnbVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                tnbVar = wnbVarArr[i].b;
            } else {
                tnb tnbVar2 = wnbVarArr[i].b;
                tnbVar = new tnb(tnbVar2.b, tnbVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            onbVar.add(Pair.create(tnbVar, obj));
        }
        return onbVar.h();
    }

    public final nnb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ds9 ds9Var = this.f;
            if (ds9Var == null) {
                ds9Var = c(true);
                this.f = ds9Var;
            }
            if (!this.g) {
                a(ds9Var, true);
                this.g = true;
            }
            ds9 ds9Var2 = this.f;
            int i = 0;
            while (true) {
                tnb[] tnbVarArr = (tnb[]) ((Object[]) ds9Var2.c);
                if (i >= tnbVarArr.length) {
                    break;
                }
                j(arrayList, tnbVarArr[i], ((vnb[]) ((Object[]) ds9Var2.d))[i], false);
                i++;
            }
            ds9 ds9Var3 = this.h;
            if (ds9Var3 == null) {
                ds9Var3 = c(false);
                this.h = ds9Var3;
            }
            if (!this.i) {
                a(ds9Var3, false);
                this.i = true;
            }
            ds9 ds9Var4 = this.h;
            int i2 = 0;
            while (true) {
                tnb[] tnbVarArr2 = (tnb[]) ((Object[]) ds9Var4.c);
                if (i2 >= tnbVarArr2.length) {
                    break;
                }
                j(arrayList2, tnbVarArr2[i2], ((vnb[]) ((Object[]) ds9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new tnb(i3, i4), new vnb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new tnb(0, e), this.v, false);
            j(arrayList2, new tnb(e, 0), this.w, false);
            nnb[] q = q(arrayList);
            nnb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(nnb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (nnb[]) objArr;
        }
        if (!this.o) {
            ds9 ds9Var5 = this.f;
            if (ds9Var5 == null) {
                ds9Var5 = c(true);
                this.f = ds9Var5;
            }
            if (!this.g) {
                a(ds9Var5, true);
                this.g = true;
            }
            ds9 ds9Var6 = this.h;
            if (ds9Var6 == null) {
                ds9Var6 = c(false);
                this.h = ds9Var6;
            }
            if (!this.i) {
                a(ds9Var6, false);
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
        znb.h("Table grid count out of bounds");
        throw null;
    }

    public final ds9 f() {
        wnb wnbVar;
        int i;
        int i2;
        int i3;
        wnb wnbVar2;
        qnb qnbVar;
        ds9 ds9Var = this.d;
        boolean z = this.a;
        znb znbVar = this.x;
        if (ds9Var == null) {
            onb onbVar = new onb(wnb.class, qnb.class);
            int childCount = znbVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                unb unbVar = znbVar.e(i4).a;
                if (z) {
                    wnbVar2 = unbVar.b;
                } else {
                    wnbVar2 = unbVar.a;
                }
                wnb wnbVar3 = wnb.e;
                switch (wnbVar2.a(z).a) {
                    case 3:
                        qnbVar = new qnb();
                        break;
                    default:
                        qnbVar = new qnb();
                        break;
                }
                onbVar.add(Pair.create(wnbVar2, qnbVar));
            }
            ds9Var = onbVar.h();
            this.d = ds9Var;
        }
        if (!this.e) {
            for (qnb qnbVar2 : (qnb[]) ((Object[]) ds9Var.d)) {
                qnbVar2.c();
            }
            int childCount2 = znbVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                snb e = znbVar.e(i5);
                unb unbVar2 = e.a;
                if (z) {
                    wnbVar = unbVar2.b;
                    i = e.k;
                } else {
                    wnbVar = unbVar2.a;
                    i = e.l;
                }
                int f = znbVar.f(e, z, false) + znbVar.f(e, z, true) + i;
                float f2 = wnbVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                ds9 ds9Var2 = this.d;
                qnb qnbVar3 = (qnb) ((Object[]) ds9Var2.d)[((int[]) ds9Var2.b)[i5]];
                int i7 = qnbVar3.c;
                if (wnbVar.c == znb.U && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                qnbVar3.c = i7 & i3;
                int a = wnbVar.a(z).a(e, i6);
                qnbVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        wnb wnbVar;
        boolean z;
        wnb wnbVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            znb znbVar = this.x;
            if (!z2) {
                int childCount = znbVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        unb unbVar = znbVar.e(i).a;
                        if (z3) {
                            wnbVar2 = unbVar.b;
                        } else {
                            wnbVar2 = unbVar.a;
                        }
                        if (wnbVar2.d != 0.0f) {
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
                    iArr2 = new int[znbVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (znbVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = znbVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        unb unbVar2 = znbVar.e(i2).a;
                        if (z3) {
                            wnbVar = unbVar2.b;
                        } else {
                            wnbVar = unbVar2.a;
                        }
                        f += wnbVar.d;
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
        wnb wnbVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            znb znbVar = this.x;
            int childCount = znbVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                unb unbVar = znbVar.e(i4).a;
                if (this.a) {
                    wnbVar = unbVar.b;
                } else {
                    wnbVar = unbVar.a;
                }
                tnb tnbVar = wnbVar.b;
                i3 = Math.max(Math.max(Math.max(i3, tnbVar.a), tnbVar.b), tnbVar.a());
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
        vnb vnbVar = this.w;
        vnb vnbVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                vnbVar2.a = size;
                vnbVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            vnbVar2.a = 0;
            vnbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        vnbVar2.a = 0;
        vnbVar.a = -size;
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
            znb.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        wnb wnbVar;
        Arrays.fill(this.t, 0);
        znb znbVar = this.x;
        int childCount = znbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            unb unbVar = znbVar.e(i2).a;
            if (this.a) {
                wnbVar = unbVar.b;
            } else {
                wnbVar = unbVar.a;
            }
            float f2 = wnbVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(nnb[] nnbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < nnbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (nnb nnbVar : nnbVarArr) {
                    z2 |= m(iArr, nnbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[nnbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = nnbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, nnbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= nnbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    nnb nnbVar2 = nnbVarArr[i5];
                    tnb tnbVar = nnbVar2.a;
                    if (tnbVar.a >= tnbVar.b) {
                        nnbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final nnb[] q(ArrayList arrayList) {
        d7c d7cVar = new d7c(this, (nnb[]) arrayList.toArray(new nnb[0]));
        int length = ((nnb[][]) d7cVar.d).length;
        for (int i = 0; i < length; i++) {
            d7cVar.w(i);
        }
        return (nnb[]) d7cVar.c;
    }
}
