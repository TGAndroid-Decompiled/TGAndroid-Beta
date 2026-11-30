package defpackage;

import android.util.Pair;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
public final class mmb {
    public final boolean a;
    public er9 d;
    public er9 f;
    public er9 h;
    public int[] j;
    public int[] l;
    public kmb[] n;
    public int[] p;
    public boolean r;
    public int[] t;
    public final wmb x;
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
    public final smb v = new smb(0);
    public final smb w = new smb(-100000);

    public mmb(wmb wmbVar, boolean z) {
        this.x = wmbVar;
        this.a = z;
    }

    public static void j(ArrayList arrayList, qmb qmbVar, smb smbVar, boolean z) {
        if (qmbVar.a() != 0) {
            if (z) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((kmb) obj).a.equals(qmbVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new kmb(qmbVar, smbVar));
        }
    }

    public static boolean m(int[] iArr, kmb kmbVar) {
        if (kmbVar.c) {
            qmb qmbVar = kmbVar.a;
            int i = qmbVar.a;
            int i2 = qmbVar.b;
            int i3 = iArr[i] + kmbVar.b.a;
            if (i3 > iArr[i2]) {
                iArr[i2] = i3;
                return true;
            }
            return false;
        }
        return false;
    }

    public final void a(er9 er9Var, boolean z) {
        for (smb smbVar : (smb[]) ((Object[]) er9Var.d)) {
            smbVar.a = Integer.MIN_VALUE;
        }
        nmb[] nmbVarArr = (nmb[]) ((Object[]) f().d);
        for (int i = 0; i < nmbVarArr.length; i++) {
            int d = nmbVarArr[i].d(z);
            smb smbVar2 = (smb) ((Object[]) er9Var.d)[((int[]) er9Var.b)[i]];
            int i2 = smbVar2.a;
            if (!z) {
                d = -d;
            }
            smbVar2.a = Math.max(i2, d);
        }
    }

    public final void b(boolean z) {
        int[] iArr;
        tmb tmbVar;
        int i;
        if (z) {
            iArr = this.j;
        } else {
            iArr = this.l;
        }
        wmb wmbVar = this.x;
        int childCount = wmbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            pmb e = wmbVar.e(i2);
            rmb rmbVar = e.a;
            boolean z2 = this.a;
            if (z2) {
                tmbVar = rmbVar.b;
            } else {
                tmbVar = rmbVar.a;
            }
            qmb qmbVar = tmbVar.b;
            if (z) {
                i = qmbVar.a;
            } else {
                i = qmbVar.b;
            }
            iArr[i] = Math.max(iArr[i], wmbVar.g(e, z2, z));
        }
    }

    public final er9 c(boolean z) {
        qmb qmbVar;
        lmb lmbVar = new lmb(qmb.class, smb.class);
        tmb[] tmbVarArr = (tmb[]) ((Object[]) f().c);
        int length = tmbVarArr.length;
        for (int i = 0; i < length; i++) {
            if (z) {
                qmbVar = tmbVarArr[i].b;
            } else {
                qmb qmbVar2 = tmbVarArr[i].b;
                qmbVar = new qmb(qmbVar2.b, qmbVar2.a);
            }
            ?? obj = new Object();
            obj.a = Integer.MIN_VALUE;
            lmbVar.add(Pair.create(qmbVar, obj));
        }
        return lmbVar.h();
    }

    public final kmb[] d() {
        if (this.n == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            er9 er9Var = this.f;
            if (er9Var == null) {
                er9Var = c(true);
                this.f = er9Var;
            }
            if (!this.g) {
                a(er9Var, true);
                this.g = true;
            }
            er9 er9Var2 = this.f;
            int i = 0;
            while (true) {
                qmb[] qmbVarArr = (qmb[]) ((Object[]) er9Var2.c);
                if (i >= qmbVarArr.length) {
                    break;
                }
                j(arrayList, qmbVarArr[i], ((smb[]) ((Object[]) er9Var2.d))[i], false);
                i++;
            }
            er9 er9Var3 = this.h;
            if (er9Var3 == null) {
                er9Var3 = c(false);
                this.h = er9Var3;
            }
            if (!this.i) {
                a(er9Var3, false);
                this.i = true;
            }
            er9 er9Var4 = this.h;
            int i2 = 0;
            while (true) {
                qmb[] qmbVarArr2 = (qmb[]) ((Object[]) er9Var4.c);
                if (i2 >= qmbVarArr2.length) {
                    break;
                }
                j(arrayList2, qmbVarArr2[i2], ((smb[]) ((Object[]) er9Var4.d))[i2], false);
                i2++;
            }
            if (this.u) {
                int i3 = 0;
                while (i3 < e()) {
                    int i4 = i3 + 1;
                    j(arrayList, new qmb(i3, i4), new smb(0), true);
                    i3 = i4;
                }
            }
            int e = e();
            j(arrayList, new qmb(0, e), this.v, false);
            j(arrayList2, new qmb(e, 0), this.w, false);
            kmb[] q = q(arrayList);
            kmb[] q2 = q(arrayList2);
            Object[] objArr = (Object[]) Array.newInstance(kmb[].class.getComponentType(), q.length + q2.length);
            System.arraycopy(q, 0, objArr, 0, q.length);
            System.arraycopy(q2, 0, objArr, q.length, q2.length);
            this.n = (kmb[]) objArr;
        }
        if (!this.o) {
            er9 er9Var5 = this.f;
            if (er9Var5 == null) {
                er9Var5 = c(true);
                this.f = er9Var5;
            }
            if (!this.g) {
                a(er9Var5, true);
                this.g = true;
            }
            er9 er9Var6 = this.h;
            if (er9Var6 == null) {
                er9Var6 = c(false);
                this.h = er9Var6;
            }
            if (!this.i) {
                a(er9Var6, false);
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
        wmb.h("Table grid count out of bounds");
        throw null;
    }

    public final er9 f() {
        tmb tmbVar;
        int i;
        int i2;
        int i3;
        tmb tmbVar2;
        nmb nmbVar;
        er9 er9Var = this.d;
        boolean z = this.a;
        wmb wmbVar = this.x;
        if (er9Var == null) {
            lmb lmbVar = new lmb(tmb.class, nmb.class);
            int childCount = wmbVar.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                rmb rmbVar = wmbVar.e(i4).a;
                if (z) {
                    tmbVar2 = rmbVar.b;
                } else {
                    tmbVar2 = rmbVar.a;
                }
                tmb tmbVar3 = tmb.e;
                switch (tmbVar2.a(z).a) {
                    case 3:
                        nmbVar = new nmb();
                        break;
                    default:
                        nmbVar = new nmb();
                        break;
                }
                lmbVar.add(Pair.create(tmbVar2, nmbVar));
            }
            er9Var = lmbVar.h();
            this.d = er9Var;
        }
        if (!this.e) {
            for (nmb nmbVar2 : (nmb[]) ((Object[]) er9Var.d)) {
                nmbVar2.c();
            }
            int childCount2 = wmbVar.getChildCount();
            for (int i5 = 0; i5 < childCount2; i5++) {
                pmb e = wmbVar.e(i5);
                rmb rmbVar2 = e.a;
                if (z) {
                    tmbVar = rmbVar2.b;
                    i = e.k;
                } else {
                    tmbVar = rmbVar2.a;
                    i = e.l;
                }
                int f = wmbVar.f(e, z, false) + wmbVar.f(e, z, true) + i;
                float f2 = tmbVar.d;
                if (f2 == 0.0f) {
                    i2 = 0;
                } else {
                    i2 = this.t[i5];
                }
                int i6 = f + i2;
                er9 er9Var2 = this.d;
                nmb nmbVar3 = (nmb) ((Object[]) er9Var2.d)[((int[]) er9Var2.b)[i5]];
                int i7 = nmbVar3.c;
                if (tmbVar.c == wmb.U && f2 == 0.0f) {
                    i3 = 0;
                } else {
                    i3 = 2;
                }
                nmbVar3.c = i7 & i3;
                int a = tmbVar.a(z).a(e, i6);
                nmbVar3.b(a, i6 - a);
            }
            this.e = true;
        }
        return this.d;
    }

    public final int[] g() {
        tmb tmbVar;
        boolean z;
        tmb tmbVar2;
        int[] iArr = this.p;
        if (iArr == null) {
            iArr = new int[e() + 1];
            this.p = iArr;
        }
        if (!this.q) {
            boolean z2 = this.s;
            float f = 0.0f;
            boolean z3 = this.a;
            wmb wmbVar = this.x;
            if (!z2) {
                int childCount = wmbVar.getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        rmb rmbVar = wmbVar.e(i).a;
                        if (z3) {
                            tmbVar2 = rmbVar.b;
                        } else {
                            tmbVar2 = rmbVar.a;
                        }
                        if (tmbVar2.d != 0.0f) {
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
                    iArr2 = new int[wmbVar.getChildCount()];
                    this.t = iArr2;
                }
                Arrays.fill(iArr2, 0);
                p(d(), iArr, true);
                int childCount2 = (wmbVar.getChildCount() * this.v.a) + 1;
                if (childCount2 >= 2) {
                    int childCount3 = wmbVar.getChildCount();
                    for (int i2 = 0; i2 < childCount3; i2++) {
                        rmb rmbVar2 = wmbVar.e(i2).a;
                        if (z3) {
                            tmbVar = rmbVar2.b;
                        } else {
                            tmbVar = rmbVar2.a;
                        }
                        f += tmbVar.d;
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
        tmb tmbVar;
        int i = this.c;
        int i2 = Integer.MIN_VALUE;
        if (i == Integer.MIN_VALUE) {
            wmb wmbVar = this.x;
            int childCount = wmbVar.getChildCount();
            int i3 = -1;
            for (int i4 = 0; i4 < childCount; i4++) {
                rmb rmbVar = wmbVar.e(i4).a;
                if (this.a) {
                    tmbVar = rmbVar.b;
                } else {
                    tmbVar = rmbVar.a;
                }
                qmb qmbVar = tmbVar.b;
                i3 = Math.max(Math.max(Math.max(i3, qmbVar.a), qmbVar.b), qmbVar.a());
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
        smb smbVar = this.w;
        smb smbVar2 = this.v;
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    return 0;
                }
                smbVar2.a = size;
                smbVar.a = -size;
                this.q = false;
                return g()[e()];
            }
            smbVar2.a = 0;
            smbVar.a = -100000;
            this.q = false;
            return g()[e()];
        }
        smbVar2.a = 0;
        smbVar.a = -size;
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
            wmb.h(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
            throw null;
        }
        this.b = i;
    }

    public final void o(float f, int i) {
        tmb tmbVar;
        Arrays.fill(this.t, 0);
        wmb wmbVar = this.x;
        int childCount = wmbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            rmb rmbVar = wmbVar.e(i2).a;
            if (this.a) {
                tmbVar = rmbVar.b;
            } else {
                tmbVar = rmbVar.a;
            }
            float f2 = tmbVar.d;
            if (f2 != 0.0f) {
                int round = Math.round((i * f2) / f);
                this.t[i2] = round;
                i -= round;
                f -= f2;
            }
        }
    }

    public final boolean p(kmb[] kmbVarArr, int[] iArr, boolean z) {
        int e = e() + 1;
        loop0: for (int i = 0; i < kmbVarArr.length; i++) {
            Arrays.fill(iArr, 0);
            for (int i2 = 0; i2 < e; i2++) {
                boolean z2 = false;
                for (kmb kmbVar : kmbVarArr) {
                    z2 |= m(iArr, kmbVar);
                }
                if (!z2) {
                    break loop0;
                }
            }
            if (!z) {
                return false;
            }
            boolean[] zArr = new boolean[kmbVarArr.length];
            for (int i3 = 0; i3 < e; i3++) {
                int length = kmbVarArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    zArr[i4] = zArr[i4] | m(iArr, kmbVarArr[i4]);
                }
            }
            int i5 = 0;
            while (true) {
                if (i5 >= kmbVarArr.length) {
                    break;
                }
                if (zArr[i5]) {
                    kmb kmbVar2 = kmbVarArr[i5];
                    qmb qmbVar = kmbVar2.a;
                    if (qmbVar.a >= qmbVar.b) {
                        kmbVar2.c = false;
                        break;
                    }
                }
                i5++;
            }
        }
        return true;
    }

    public final kmb[] q(ArrayList arrayList) {
        b6c b6cVar = new b6c(this, (kmb[]) arrayList.toArray(new kmb[0]));
        int length = ((kmb[][]) b6cVar.d).length;
        for (int i = 0; i < length; i++) {
            b6cVar.w(i);
        }
        return (kmb[]) b6cVar.c;
    }
}
