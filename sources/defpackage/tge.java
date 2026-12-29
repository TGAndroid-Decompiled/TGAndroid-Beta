package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class tge {
    public final boolean a;
    public cc7 d;
    public cc7 f;
    public cc7 h;
    public int[] j;
    public int[] l;
    public rge[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final che x;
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
    public final zge v = new zge(0);
    public final zge w = new zge(-100000);

    public tge(che cheVar, boolean z) {
        this.x = cheVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, xge xgeVar, zge zgeVar, boolean z) {
        if (xgeVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((rge) obj).a.equals(xgeVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new rge(xgeVar, zgeVar));
        }
    }

    public static boolean m(int[] iArr, rge rgeVar) {
        if (rgeVar.c) {
            xge xgeVar = rgeVar.a;
            int i = xgeVar.a;
            int i2 = xgeVar.b;
            int i3 = iArr[i] + rgeVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(cc7 cc7Var, boolean z) {
        for (zge zgeVar : (zge[]) ((Object[]) cc7Var.d)) {
            zgeVar.a = Integer.MIN_VALUE;
        }
        uge[] ugeVarArr = (uge[]) ((Object[]) f().d);
        for (int i = 0; i < ugeVarArr.length; i++) {
            int d = ugeVarArr[i].d(z);
            zge zgeVar2 = (zge) ((Object[]) cc7Var.d)[((int[]) cc7Var.b)[i]];
            int i2 = zgeVar2.a;
            if (!z) {
                d = -d;
            }
            zgeVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        ahe aheVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        che cheVar = this.x;
        int childCount = cheVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            wge e = cheVar.e(i2);
            yge ygeVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                aheVar = ygeVar.b;
            } else {
                aheVar = ygeVar.a;
            }
            xge xgeVar = aheVar.b;
            if (z) {
                i = xgeVar.a;
            } else {
                i = xgeVar.b;
            }
            iArr[i] = Math.max(iArr[i], cheVar.g(e, z2, z));
        }
    }

    public final cc7 c(boolean z) {
        xge xgeVar;
        sge sgeVar = new sge(xge.class, zge.class);
        ahe[] aheVarArr = (ahe[]) ((Object[]) f().c);
        int length = aheVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                xgeVar = aheVarArr[i].b;
            } else {
                xge xgeVar2 = aheVarArr[i].b;
                xgeVar = new xge(xgeVar2.b, xgeVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            sgeVar.add(Pair.create(xgeVar, obj));
        }
        return sgeVar.c();
    }

    public final rge[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            cc7 cc7Var = this.f;
            if (cc7Var == null) {
                cc7Var = c(true);
                this.f = cc7Var;
            }
            if (!this.g) {
                a(cc7Var, true);
                this.g = true;
            }
            cc7 cc7Var2 = this.f;
            int i = 0;
            while (true) {
                xge[] xgeVarArr = (xge[]) ((Object[]) cc7Var2.c);
                if (i >= xgeVarArr.length) {
                    break;
                }
                j(arrayList, xgeVarArr[i], ((zge[]) ((Object[]) cc7Var2.d))[i], false);
                i++;
            }
            cc7 cc7Var3 = this.h;
            if (cc7Var3 == null) {
                cc7Var3 = c(false);
                this.h = cc7Var3;
            }
            if (!this.i) {
                a(cc7Var3, false);
                this.i = true;
            }
            cc7 cc7Var4 = this.h;
            int i2 = 0;
            while (true) {
                xge[] xgeVarArr2 = (xge[]) ((Object[]) cc7Var4.c);
                if (i2 >= xgeVarArr2.length) {
                    break;
                }
                j(arrayList2, xgeVarArr2[i2], ((zge[]) ((Object[]) cc7Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new xge(i3, i4), new zge(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new xge(0, e), this.v, false);
            j(arrayList2, new xge(e, 0), this.w, false);
            rge[] q = q(arrayList);
            rge[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(rge[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (rge[]) objArr;
        }
        if (!this.o) {
            cc7 cc7Var5 = this.f;
            if (cc7Var5 == null) {
                cc7Var5 = c(true);
                this.f = cc7Var5;
            }
            if (!this.g) {
                a(cc7Var5, true);
                this.g = true;
            }
            cc7 cc7Var6 = this.h;
            if (cc7Var6 == null) {
                cc7Var6 = c(false);
                this.h = cc7Var6;
            }
            if (!this.i) {
                a(cc7Var6, false);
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
        che.h("Table grid count out of bounds");
        throw null;
    }

    public final cc7 f() {
        ahe aheVar;
        int i;
        int i2;
        int i3;
        ahe aheVar2;
        uge ugeVar;
        cc7 cc7Var = this.d;
        boolean z = this.a;
        che cheVar = this.x;
        if (cc7Var == null) {
            sge sgeVar = new sge(ahe.class, uge.class);
            int childCount = cheVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                yge ygeVar = cheVar.e(i4).a;
                if (z) {
                    aheVar2 = ygeVar.b;
                } else {
                    aheVar2 = ygeVar.a;
                }
                ahe aheVar3 = ahe.e;
                switch (aheVar2.a(z).a) {
                    case 3:
                        ugeVar = new uge();
                        break;
                    default:
                        ugeVar = new uge();
                        break;
                }
                sgeVar.add(Pair.create(aheVar2, ugeVar));
            }
            cc7Var = sgeVar.c();
            this.d = cc7Var;
        }
        if (!this.e) {
            for (uge ugeVar2 : (uge[]) ((Object[]) cc7Var.d)) {
                ugeVar2.c();
            }
            int childCount2 = cheVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                wge e = cheVar.e(i5);
                yge ygeVar2 = e.a;
                if (z) {
                    aheVar = ygeVar2.b;
                    i = e.k;
                } else {
                    aheVar = ygeVar2.a;
                    i = e.l;
                }
                int f = cheVar.f(e, z, false) + cheVar.f(e, z, true) + i;
                float f2 = aheVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                cc7 cc7Var2 = this.d;
                uge ugeVar3 = (uge) ((Object[]) cc7Var2.d)[((int[]) cc7Var2.b)[i5]];
                int i7 = ugeVar3.c;
                if (aheVar.c == che.a0 && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                ugeVar3.c = i7 & i3;
                int a = aheVar.a(z).a(e, i6);
                ugeVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        ahe aheVar;
        boolean z;
        ahe aheVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            che cheVar = this.x;
            if (!z2) {
                int childCount = cheVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        yge ygeVar = cheVar.e(i).a;
                        if (z3) {
                            aheVar2 = ygeVar.b;
                        } else {
                            aheVar2 = ygeVar.a;
                        }
                        if (aheVar2.d != 0.0f) {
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
                    iArr2 = new int[cheVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (cheVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = cheVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        yge ygeVar2 = cheVar.e(i2).a;
                        if (z3) {
                            aheVar = ygeVar2.b;
                        } else {
                            aheVar = ygeVar2.a;
                        }
                        f += aheVar.d;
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
        ahe aheVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            che cheVar = this.x;
            int childCount = cheVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                yge ygeVar = cheVar.e(i4).a;
                if (this.a) {
                    aheVar = ygeVar.b;
                } else {
                    aheVar = ygeVar.a;
                }
                xge xgeVar = aheVar.b;
                i3 = Math.max(Math.max(Math.max(i3, xgeVar.a), xgeVar.b), xgeVar.a());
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
        zge zgeVar = this.w;
        zge zgeVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                zgeVar2.a = size;
                zgeVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            zgeVar2.a = 0;
            zgeVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        zgeVar2.a = 0;
        zgeVar.a = -size;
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
            che.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        ahe aheVar;
        Arrays.fill(this.t, 0);
        che cheVar = this.x;
        int childCount = cheVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            yge ygeVar = cheVar.e(i2).a;
            if (this.a) {
                aheVar = ygeVar.b;
            } else {
                aheVar = ygeVar.a;
            }
            float f2 = aheVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(rge[] rgeVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < rgeVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (rge rgeVar : rgeVarArr) {
                    z2 |= m(iArr, rgeVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[rgeVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = rgeVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, rgeVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= rgeVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    rge rgeVar2 = rgeVarArr[i5];
                    xge xgeVar = rgeVar2.a;
                    if (xgeVar.a >= xgeVar.b) {
                        rgeVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final rge[] q(ArrayList arrayList) {
        fs6 fs6Var = new fs6(this, (rge[]) arrayList.toArray(new rge[0]));
        int length = ((rge[][]) fs6Var.d).length;
        for (int i = 0; i < length; i++) {
            fs6Var.D(i);
        }
        return (rge[]) fs6Var.c;
    }
}
