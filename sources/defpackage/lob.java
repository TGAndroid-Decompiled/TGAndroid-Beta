package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class lob {
    public final boolean a;
    public xs9 d;
    public xs9 f;
    public xs9 h;
    public int[] j;
    public int[] l;
    public job[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final vob x;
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
    public final rob v = new rob(0);
    public final rob w = new rob(-100000);

    public lob(vob vobVar, boolean z) {
        this.x = vobVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, pob pobVar, rob robVar, boolean z) {
        if (pobVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((job) obj).a.equals(pobVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new job(pobVar, robVar));
        }
    }

    public static boolean m(int[] iArr, job jobVar) {
        if (jobVar.c) {
            pob pobVar = jobVar.a;
            int i = pobVar.a;
            int i2 = pobVar.b;
            int i3 = iArr[i] + jobVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(xs9 xs9Var, boolean z) {
        for (rob robVar : (rob[]) ((Object[]) xs9Var.d)) {
            robVar.a = Integer.MIN_VALUE;
        }
        mob[] mobVarArr = (mob[]) ((Object[]) f().d);
        for (int i = 0; i < mobVarArr.length; i++) {
            int d = mobVarArr[i].d(z);
            rob robVar2 = (rob) ((Object[]) xs9Var.d)[((int[]) xs9Var.b)[i]];
            int i2 = robVar2.a;
            if (!z) {
                d = -d;
            }
            robVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        sob sobVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        vob vobVar = this.x;
        int childCount = vobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            oob e = vobVar.e(i2);
            qob qobVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                sobVar = qobVar.b;
            } else {
                sobVar = qobVar.a;
            }
            pob pobVar = sobVar.b;
            if (z) {
                i = pobVar.a;
            } else {
                i = pobVar.b;
            }
            iArr[i] = Math.max(iArr[i], vobVar.g(e, z2, z));
        }
    }

    public final xs9 c(boolean z) {
        pob pobVar;
        kob kobVar = new kob(pob.class, rob.class);
        sob[] sobVarArr = (sob[]) ((Object[]) f().c);
        int length = sobVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                pobVar = sobVarArr[i].b;
            } else {
                pob pobVar2 = sobVarArr[i].b;
                pobVar = new pob(pobVar2.b, pobVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            kobVar.add(Pair.create(pobVar, obj));
        }
        return kobVar.h();
    }

    public final job[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            xs9 xs9Var = this.f;
            if (xs9Var == null) {
                xs9Var = c(true);
                this.f = xs9Var;
            }
            if (!this.g) {
                a(xs9Var, true);
                this.g = true;
            }
            xs9 xs9Var2 = this.f;
            int i = 0;
            while (true) {
                pob[] pobVarArr = (pob[]) ((Object[]) xs9Var2.c);
                if (i >= pobVarArr.length) {
                    break;
                }
                j(arrayList, pobVarArr[i], ((rob[]) ((Object[]) xs9Var2.d))[i], false);
                i++;
            }
            xs9 xs9Var3 = this.h;
            if (xs9Var3 == null) {
                xs9Var3 = c(false);
                this.h = xs9Var3;
            }
            if (!this.i) {
                a(xs9Var3, false);
                this.i = true;
            }
            xs9 xs9Var4 = this.h;
            int i2 = 0;
            while (true) {
                pob[] pobVarArr2 = (pob[]) ((Object[]) xs9Var4.c);
                if (i2 >= pobVarArr2.length) {
                    break;
                }
                j(arrayList2, pobVarArr2[i2], ((rob[]) ((Object[]) xs9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new pob(i3, i4), new rob(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new pob(0, e), this.v, false);
            j(arrayList2, new pob(e, 0), this.w, false);
            job[] q = q(arrayList);
            job[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(job[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (job[]) objArr;
        }
        if (!this.o) {
            xs9 xs9Var5 = this.f;
            if (xs9Var5 == null) {
                xs9Var5 = c(true);
                this.f = xs9Var5;
            }
            if (!this.g) {
                a(xs9Var5, true);
                this.g = true;
            }
            xs9 xs9Var6 = this.h;
            if (xs9Var6 == null) {
                xs9Var6 = c(false);
                this.h = xs9Var6;
            }
            if (!this.i) {
                a(xs9Var6, false);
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
        vob.h("Table grid count out of bounds");
        throw null;
    }

    public final xs9 f() {
        sob sobVar;
        int i;
        int i2;
        int i3;
        sob sobVar2;
        mob mobVar;
        xs9 xs9Var = this.d;
        boolean z = this.a;
        vob vobVar = this.x;
        if (xs9Var == null) {
            kob kobVar = new kob(sob.class, mob.class);
            int childCount = vobVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                qob qobVar = vobVar.e(i4).a;
                if (z) {
                    sobVar2 = qobVar.b;
                } else {
                    sobVar2 = qobVar.a;
                }
                sob sobVar3 = sob.e;
                switch (sobVar2.a(z).a) {
                    case 3:
                        mobVar = new mob();
                        break;
                    default:
                        mobVar = new mob();
                        break;
                }
                kobVar.add(Pair.create(sobVar2, mobVar));
            }
            xs9Var = kobVar.h();
            this.d = xs9Var;
        }
        if (!this.e) {
            for (mob mobVar2 : (mob[]) ((Object[]) xs9Var.d)) {
                mobVar2.c();
            }
            int childCount2 = vobVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                oob e = vobVar.e(i5);
                qob qobVar2 = e.a;
                if (z) {
                    sobVar = qobVar2.b;
                    i = e.k;
                } else {
                    sobVar = qobVar2.a;
                    i = e.l;
                }
                int f = vobVar.f(e, z, false) + vobVar.f(e, z, true) + i;
                float f2 = sobVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                xs9 xs9Var2 = this.d;
                mob mobVar3 = (mob) ((Object[]) xs9Var2.d)[((int[]) xs9Var2.b)[i5]];
                int i7 = mobVar3.c;
                if (sobVar.c == vob.U && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                mobVar3.c = i7 & i3;
                int a = sobVar.a(z).a(e, i6);
                mobVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        sob sobVar;
        boolean z;
        sob sobVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            vob vobVar = this.x;
            if (!z2) {
                int childCount = vobVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        qob qobVar = vobVar.e(i).a;
                        if (z3) {
                            sobVar2 = qobVar.b;
                        } else {
                            sobVar2 = qobVar.a;
                        }
                        if (sobVar2.d != 0.0f) {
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
                    iArr2 = new int[vobVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (vobVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = vobVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        qob qobVar2 = vobVar.e(i2).a;
                        if (z3) {
                            sobVar = qobVar2.b;
                        } else {
                            sobVar = qobVar2.a;
                        }
                        f += sobVar.d;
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
        sob sobVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            vob vobVar = this.x;
            int childCount = vobVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                qob qobVar = vobVar.e(i4).a;
                if (this.a) {
                    sobVar = qobVar.b;
                } else {
                    sobVar = qobVar.a;
                }
                pob pobVar = sobVar.b;
                i3 = Math.max(Math.max(Math.max(i3, pobVar.a), pobVar.b), pobVar.a());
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
        rob robVar = this.w;
        rob robVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                robVar2.a = size;
                robVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            robVar2.a = 0;
            robVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        robVar2.a = 0;
        robVar.a = -size;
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
            vob.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        sob sobVar;
        Arrays.fill(this.t, 0);
        vob vobVar = this.x;
        int childCount = vobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            qob qobVar = vobVar.e(i2).a;
            if (this.a) {
                sobVar = qobVar.b;
            } else {
                sobVar = qobVar.a;
            }
            float f2 = sobVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(job[] jobVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < jobVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (job jobVar : jobVarArr) {
                    z2 |= m(iArr, jobVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[jobVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = jobVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, jobVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= jobVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    job jobVar2 = jobVarArr[i5];
                    pob pobVar = jobVar2.a;
                    if (pobVar.a >= pobVar.b) {
                        jobVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final job[] q(ArrayList arrayList) {
        a8c a8cVar = new a8c(this, (job[]) arrayList.toArray(new job[0]));
        int length = ((job[][]) a8cVar.d).length;
        for (int i = 0; i < length; i++) {
            a8cVar.w(i);
        }
        return (job[]) a8cVar.c;
    }
}
