package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class j15 {
    public static a25 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public f15 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public l02 p;
    public hq q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final a15 b = new a15(this);
    public final ArrayList c = new ArrayList();
    public final v15 d = new v15(u15.c, new u15(true, 48.0f));
    public final RectF e = new RectF();
    public final ld9 n = new ld9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final t15 D = new t15();
    public final t15 E = new t15();
    public final t15 F = new t15();
    public final ArrayList G = new ArrayList();

    public static a25 f() {
        boolean e = mb6.e(256);
        boolean e2 = mb6.e(262144);
        a25 a25Var = H;
        if (a25Var != null && a25Var.a == e && a25Var.b == e2) {
            return a25Var;
        }
        a25 a25Var2 = new a25(e, e2);
        H = a25Var2;
        I++;
        return a25Var2;
    }

    public final void a(as3 as3Var) {
        this.o.add(as3Var);
    }

    public final void b(ub9 ub9Var) {
        if (ub9Var == null) {
            return;
        }
        this.n.add(ub9Var);
        ub9Var.E2.b.add(new ou3(this, (byte) 1));
        c15 c15Var = new c15(this);
        ArrayList arrayList = ub9Var.Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            ub9Var.Q = arrayList;
        }
        arrayList.add(c15Var);
        ub9Var.j(new tp2(this, (byte) 15));
    }

    public final void c(boc bocVar) {
        if (bocVar != null) {
            z05 z05Var = new z05(this);
            ArrayList arrayList = bocVar.S;
            if (!arrayList.contains(z05Var)) {
                arrayList.add(z05Var);
            }
        }
    }

    public final d25 d(g15 g15Var) {
        d25 d25Var = new d25();
        this.G.add(new h15(d25Var, g15Var));
        d25Var.a(g15Var.g());
        return d25Var;
    }

    public final t15 e() {
        t15 t15Var = this.F;
        t15 t15Var2 = this.E;
        if (t15Var == t15Var2) {
            t15Var.getClass();
            return t15Var;
        }
        t15Var.b = 0;
        int i = t15Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) t15Var2.a.get(i2);
            t15Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return t15Var;
    }

    public final void g() {
        this.i++;
    }

    public final void h(int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.g++;
        this.k += i;
        this.l += i2;
    }

    public final void i(View view) {
        anc a;
        cnc cncVar;
        View view2 = this.m;
        if (view2 != view) {
            a15 a15Var = this.b;
            if (view2 != null && (cncVar = (cnc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = cncVar.a;
                if (arrayList.remove(a15Var)) {
                    anc ancVar = cncVar.b;
                    if (ancVar != null) {
                        ((ld9) ancVar.a.b).remove(a15Var);
                    }
                    if (arrayList.isEmpty()) {
                        cncVar.b = null;
                        view2.removeOnAttachStateChangeListener(cncVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    te6.i("Cannot add OnPostDrawListener to root view");
                    return;
                }
                cnc cncVar2 = (cnc) view.getTag(2131296699);
                if (cncVar2 == null) {
                    cncVar2 = new cnc();
                    view.setTag(2131296699, cncVar2);
                    view.addOnAttachStateChangeListener(cncVar2.c);
                }
                ArrayList arrayList2 = cncVar2.a;
                if (!arrayList2.contains(a15Var)) {
                    arrayList2.add(a15Var);
                    if (view.isAttachedToWindow() && (a = k8f.a(view, cncVar2)) != null) {
                        ((ld9) a.a.b).add(a15Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
