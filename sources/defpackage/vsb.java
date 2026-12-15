package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class vsb {
    public final boolean a;
    public cn9 d;
    public cn9 f;
    public cn9 h;
    public int[] j;
    public int[] l;
    public tsb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final ftb x;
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
    public final btb v = new btb(0);
    public final btb w = new btb(-100000);

    public vsb(ftb ftbVar, boolean z) {
        this.x = ftbVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, zsb zsbVar, btb btbVar, boolean z) {
        if (zsbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((tsb) obj).a.equals(zsbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new tsb(zsbVar, btbVar));
        }
    }

    public static boolean m(int[] iArr, tsb tsbVar) {
        if (tsbVar.c) {
            zsb zsbVar = tsbVar.a;
            int i = zsbVar.a;
            int i2 = zsbVar.b;
            int i3 = iArr[i] + tsbVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(cn9 cn9Var, boolean z) {
        for (btb btbVar : (btb[]) ((Object[]) cn9Var.d)) {
            btbVar.a = Integer.MIN_VALUE;
        }
        wsb[] wsbVarArr = (wsb[]) ((Object[]) f().d);
        for (int i = 0; i < wsbVarArr.length; i++) {
            int d = wsbVarArr[i].d(z);
            btb btbVar2 = (btb) ((Object[]) cn9Var.d)[((int[]) cn9Var.b)[i]];
            int i2 = btbVar2.a;
            if (!z) {
                d = -d;
            }
            btbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        ctb ctbVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        ftb ftbVar = this.x;
        int childCount = ftbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ysb e = ftbVar.e(i2);
            atb atbVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                ctbVar = atbVar.b;
            } else {
                ctbVar = atbVar.a;
            }
            zsb zsbVar = ctbVar.b;
            if (z) {
                i = zsbVar.a;
            } else {
                i = zsbVar.b;
            }
            iArr[i] = Math.max(iArr[i], ftbVar.g(e, z2, z));
        }
    }

    public final cn9 c(boolean z) {
        zsb zsbVar;
        usb usbVar = new usb(zsb.class, btb.class);
        ctb[] ctbVarArr = (ctb[]) ((Object[]) f().c);
        int length = ctbVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                zsbVar = ctbVarArr[i].b;
            } else {
                zsb zsbVar2 = ctbVarArr[i].b;
                zsbVar = new zsb(zsbVar2.b, zsbVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            usbVar.add(Pair.create(zsbVar, obj));
        }
        return usbVar.h();
    }

    public final tsb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            cn9 cn9Var = this.f;
            if (cn9Var == null) {
                cn9Var = c(true);
                this.f = cn9Var;
            }
            if (!this.g) {
                a(cn9Var, true);
                this.g = true;
            }
            cn9 cn9Var2 = this.f;
            int i = 0;
            while (true) {
                zsb[] zsbVarArr = (zsb[]) ((Object[]) cn9Var2.c);
                if (i >= zsbVarArr.length) {
                    break;
                }
                j(arrayList, zsbVarArr[i], ((btb[]) ((Object[]) cn9Var2.d))[i], false);
                i++;
            }
            cn9 cn9Var3 = this.h;
            if (cn9Var3 == null) {
                cn9Var3 = c(false);
                this.h = cn9Var3;
            }
            if (!this.i) {
                a(cn9Var3, false);
                this.i = true;
            }
            cn9 cn9Var4 = this.h;
            int i2 = 0;
            while (true) {
                zsb[] zsbVarArr2 = (zsb[]) ((Object[]) cn9Var4.c);
                if (i2 >= zsbVarArr2.length) {
                    break;
                }
                j(arrayList2, zsbVarArr2[i2], ((btb[]) ((Object[]) cn9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new zsb(i3, i4), new btb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new zsb(0, e), this.v, false);
            j(arrayList2, new zsb(e, 0), this.w, false);
            tsb[] q = q(arrayList);
            tsb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(tsb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (tsb[]) objArr;
        }
        if (!this.o) {
            cn9 cn9Var5 = this.f;
            if (cn9Var5 == null) {
                cn9Var5 = c(true);
                this.f = cn9Var5;
            }
            if (!this.g) {
                a(cn9Var5, true);
                this.g = true;
            }
            cn9 cn9Var6 = this.h;
            if (cn9Var6 == null) {
                cn9Var6 = c(false);
                this.h = cn9Var6;
            }
            if (!this.i) {
                a(cn9Var6, false);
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
        ftb.h("Table grid count out of bounds");
        throw null;
    }

    public final cn9 f() {
        ctb ctbVar;
        int i;
        int i2;
        int i3;
        ctb ctbVar2;
        wsb wsbVar;
        cn9 cn9Var = this.d;
        boolean z = this.a;
        ftb ftbVar = this.x;
        if (cn9Var == null) {
            usb usbVar = new usb(ctb.class, wsb.class);
            int childCount = ftbVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                atb atbVar = ftbVar.e(i4).a;
                if (z) {
                    ctbVar2 = atbVar.b;
                } else {
                    ctbVar2 = atbVar.a;
                }
                ctb ctbVar3 = ctb.e;
                switch (ctbVar2.a(z).a) {
                    case 3:
                        wsbVar = new wsb();
                        break;
                    default:
                        wsbVar = new wsb();
                        break;
                }
                usbVar.add(Pair.create(ctbVar2, wsbVar));
            }
            cn9Var = usbVar.h();
            this.d = cn9Var;
        }
        if (!this.e) {
            for (wsb wsbVar2 : (wsb[]) ((Object[]) cn9Var.d)) {
                wsbVar2.c();
            }
            int childCount2 = ftbVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                ysb e = ftbVar.e(i5);
                atb atbVar2 = e.a;
                if (z) {
                    ctbVar = atbVar2.b;
                    i = e.k;
                } else {
                    ctbVar = atbVar2.a;
                    i = e.l;
                }
                int f = ftbVar.f(e, z, false) + ftbVar.f(e, z, true) + i;
                float f2 = ctbVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                cn9 cn9Var2 = this.d;
                wsb wsbVar3 = (wsb) ((Object[]) cn9Var2.d)[((int[]) cn9Var2.b)[i5]];
                int i7 = wsbVar3.c;
                if (ctbVar.c == ftb.U && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                wsbVar3.c = i7 & i3;
                int a = ctbVar.a(z).a(e, i6);
                wsbVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        ctb ctbVar;
        boolean z;
        ctb ctbVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            ftb ftbVar = this.x;
            if (!z2) {
                int childCount = ftbVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        atb atbVar = ftbVar.e(i).a;
                        if (z3) {
                            ctbVar2 = atbVar.b;
                        } else {
                            ctbVar2 = atbVar.a;
                        }
                        if (ctbVar2.d != 0.0f) {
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
                    iArr2 = new int[ftbVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (ftbVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = ftbVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        atb atbVar2 = ftbVar.e(i2).a;
                        if (z3) {
                            ctbVar = atbVar2.b;
                        } else {
                            ctbVar = atbVar2.a;
                        }
                        f += ctbVar.d;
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
        ctb ctbVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            ftb ftbVar = this.x;
            int childCount = ftbVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                atb atbVar = ftbVar.e(i4).a;
                if (this.a) {
                    ctbVar = atbVar.b;
                } else {
                    ctbVar = atbVar.a;
                }
                zsb zsbVar = ctbVar.b;
                i3 = Math.max(Math.max(Math.max(i3, zsbVar.a), zsbVar.b), zsbVar.a());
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
        btb btbVar = this.w;
        btb btbVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                btbVar2.a = size;
                btbVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            btbVar2.a = 0;
            btbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        btbVar2.a = 0;
        btbVar.a = -size;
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
            ftb.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        ctb ctbVar;
        Arrays.fill(this.t, 0);
        ftb ftbVar = this.x;
        int childCount = ftbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            atb atbVar = ftbVar.e(i2).a;
            if (this.a) {
                ctbVar = atbVar.b;
            } else {
                ctbVar = atbVar.a;
            }
            float f2 = ctbVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(tsb[] tsbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < tsbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (tsb tsbVar : tsbVarArr) {
                    z2 |= m(iArr, tsbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[tsbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = tsbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, tsbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= tsbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    tsb tsbVar2 = tsbVarArr[i5];
                    zsb zsbVar = tsbVar2.a;
                    if (zsbVar.a >= zsbVar.b) {
                        tsbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final tsb[] q(ArrayList arrayList) {
        lcc lccVar = new lcc(this, (tsb[]) arrayList.toArray(new tsb[0]));
        int length = ((tsb[][]) lccVar.d).length;
        for (int i = 0; i < length; i++) {
            lccVar.w(i);
        }
        return (tsb[]) lccVar.c;
    }
}
