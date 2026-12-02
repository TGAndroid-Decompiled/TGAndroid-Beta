package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class mob {
    public final boolean a;
    public ys9 d;
    public ys9 f;
    public ys9 h;
    public int[] j;
    public int[] l;
    public kob[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final wob x;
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
    public final sob v = new sob(0);
    public final sob w = new sob(-100000);

    public mob(wob wobVar, boolean z) {
        this.x = wobVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, qob qobVar, sob sobVar, boolean z) {
        if (qobVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((kob) obj).a.equals(qobVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new kob(qobVar, sobVar));
        }
    }

    public static boolean m(int[] iArr, kob kobVar) {
        if (kobVar.c) {
            qob qobVar = kobVar.a;
            int i = qobVar.a;
            int i2 = qobVar.b;
            int i3 = iArr[i] + kobVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(ys9 ys9Var, boolean z) {
        for (sob sobVar : (sob[]) ((Object[]) ys9Var.d)) {
            sobVar.a = Integer.MIN_VALUE;
        }
        nob[] nobVarArr = (nob[]) ((Object[]) f().d);
        for (int i = 0; i < nobVarArr.length; i++) {
            int d = nobVarArr[i].d(z);
            sob sobVar2 = (sob) ((Object[]) ys9Var.d)[((int[]) ys9Var.b)[i]];
            int i2 = sobVar2.a;
            if (!z) {
                d = -d;
            }
            sobVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        tob tobVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        wob wobVar = this.x;
        int childCount = wobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            pob e = wobVar.e(i2);
            rob robVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                tobVar = robVar.b;
            } else {
                tobVar = robVar.a;
            }
            qob qobVar = tobVar.b;
            if (z) {
                i = qobVar.a;
            } else {
                i = qobVar.b;
            }
            iArr[i] = Math.max(iArr[i], wobVar.g(e, z2, z));
        }
    }

    public final ys9 c(boolean z) {
        qob qobVar;
        lob lobVar = new lob(qob.class, sob.class);
        tob[] tobVarArr = (tob[]) ((Object[]) f().c);
        int length = tobVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                qobVar = tobVarArr[i].b;
            } else {
                qob qobVar2 = tobVarArr[i].b;
                qobVar = new qob(qobVar2.b, qobVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            lobVar.add(Pair.create(qobVar, obj));
        }
        return lobVar.h();
    }

    public final kob[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ys9 ys9Var = this.f;
            if (ys9Var == null) {
                ys9Var = c(true);
                this.f = ys9Var;
            }
            if (!this.g) {
                a(ys9Var, true);
                this.g = true;
            }
            ys9 ys9Var2 = this.f;
            int i = 0;
            while (true) {
                qob[] qobVarArr = (qob[]) ((Object[]) ys9Var2.c);
                if (i >= qobVarArr.length) {
                    break;
                }
                j(arrayList, qobVarArr[i], ((sob[]) ((Object[]) ys9Var2.d))[i], false);
                i++;
            }
            ys9 ys9Var3 = this.h;
            if (ys9Var3 == null) {
                ys9Var3 = c(false);
                this.h = ys9Var3;
            }
            if (!this.i) {
                a(ys9Var3, false);
                this.i = true;
            }
            ys9 ys9Var4 = this.h;
            int i2 = 0;
            while (true) {
                qob[] qobVarArr2 = (qob[]) ((Object[]) ys9Var4.c);
                if (i2 >= qobVarArr2.length) {
                    break;
                }
                j(arrayList2, qobVarArr2[i2], ((sob[]) ((Object[]) ys9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new qob(i3, i4), new sob(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new qob(0, e), this.v, false);
            j(arrayList2, new qob(e, 0), this.w, false);
            kob[] q = q(arrayList);
            kob[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(kob[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (kob[]) objArr;
        }
        if (!this.o) {
            ys9 ys9Var5 = this.f;
            if (ys9Var5 == null) {
                ys9Var5 = c(true);
                this.f = ys9Var5;
            }
            if (!this.g) {
                a(ys9Var5, true);
                this.g = true;
            }
            ys9 ys9Var6 = this.h;
            if (ys9Var6 == null) {
                ys9Var6 = c(false);
                this.h = ys9Var6;
            }
            if (!this.i) {
                a(ys9Var6, false);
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
        wob.h("Table grid count out of bounds");
        throw null;
    }

    public final ys9 f() {
        tob tobVar;
        int i;
        int i2;
        int i3;
        tob tobVar2;
        nob nobVar;
        ys9 ys9Var = this.d;
        boolean z = this.a;
        wob wobVar = this.x;
        if (ys9Var == null) {
            lob lobVar = new lob(tob.class, nob.class);
            int childCount = wobVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                rob robVar = wobVar.e(i4).a;
                if (z) {
                    tobVar2 = robVar.b;
                } else {
                    tobVar2 = robVar.a;
                }
                tob tobVar3 = tob.e;
                switch (tobVar2.a(z).a) {
                    case 3:
                        nobVar = new nob();
                        break;
                    default:
                        nobVar = new nob();
                        break;
                }
                lobVar.add(Pair.create(tobVar2, nobVar));
            }
            ys9Var = lobVar.h();
            this.d = ys9Var;
        }
        if (!this.e) {
            for (nob nobVar2 : (nob[]) ((Object[]) ys9Var.d)) {
                nobVar2.c();
            }
            int childCount2 = wobVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                pob e = wobVar.e(i5);
                rob robVar2 = e.a;
                if (z) {
                    tobVar = robVar2.b;
                    i = e.k;
                } else {
                    tobVar = robVar2.a;
                    i = e.l;
                }
                int f = wobVar.f(e, z, false) + wobVar.f(e, z, true) + i;
                float f2 = tobVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                ys9 ys9Var2 = this.d;
                nob nobVar3 = (nob) ((Object[]) ys9Var2.d)[((int[]) ys9Var2.b)[i5]];
                int i7 = nobVar3.c;
                if (tobVar.c == wob.U && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                nobVar3.c = i7 & i3;
                int a = tobVar.a(z).a(e, i6);
                nobVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        tob tobVar;
        boolean z;
        tob tobVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            wob wobVar = this.x;
            if (!z2) {
                int childCount = wobVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        rob robVar = wobVar.e(i).a;
                        if (z3) {
                            tobVar2 = robVar.b;
                        } else {
                            tobVar2 = robVar.a;
                        }
                        if (tobVar2.d != 0.0f) {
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
                    iArr2 = new int[wobVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (wobVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = wobVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        rob robVar2 = wobVar.e(i2).a;
                        if (z3) {
                            tobVar = robVar2.b;
                        } else {
                            tobVar = robVar2.a;
                        }
                        f += tobVar.d;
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
        tob tobVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            wob wobVar = this.x;
            int childCount = wobVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                rob robVar = wobVar.e(i4).a;
                if (this.a) {
                    tobVar = robVar.b;
                } else {
                    tobVar = robVar.a;
                }
                qob qobVar = tobVar.b;
                i3 = Math.max(Math.max(Math.max(i3, qobVar.a), qobVar.b), qobVar.a());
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
        sob sobVar = this.w;
        sob sobVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                sobVar2.a = size;
                sobVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            sobVar2.a = 0;
            sobVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        sobVar2.a = 0;
        sobVar.a = -size;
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
            wob.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        tob tobVar;
        Arrays.fill(this.t, 0);
        wob wobVar = this.x;
        int childCount = wobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            rob robVar = wobVar.e(i2).a;
            if (this.a) {
                tobVar = robVar.b;
            } else {
                tobVar = robVar.a;
            }
            float f2 = tobVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(kob[] kobVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < kobVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (kob kobVar : kobVarArr) {
                    z2 |= m(iArr, kobVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[kobVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = kobVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, kobVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= kobVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    kob kobVar2 = kobVarArr[i5];
                    qob qobVar = kobVar2.a;
                    if (qobVar.a >= qobVar.b) {
                        kobVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final kob[] q(ArrayList arrayList) {
        b8c b8cVar = new b8c(this, (kob[]) arrayList.toArray(new kob[0]));
        int length = ((kob[][]) b8cVar.d).length;
        for (int i = 0; i < length; i++) {
            b8cVar.w(i);
        }
        return (kob[]) b8cVar.c;
    }
}
