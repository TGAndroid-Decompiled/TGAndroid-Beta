package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class o05 {
    public static e15 F;
    public static int G;
    public int A;
    public k05 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public int u;
    public boolean y;
    public int z;
    public final f05 b = new f05(this);
    public final ArrayList c = new ArrayList();
    public z05 d = z05.b;
    public final RectF e = new RectF();
    public final jb9 n = new jb9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF v = new RectF();
    public final Rect w = new Rect();
    public final Rect x = new Rect();
    public final y05 B = new y05();
    public final y05 C = new y05();
    public final y05 D = new y05();
    public final ArrayList E = new ArrayList();

    public static e15 f() {
        boolean e = ga6.e(256);
        boolean e2 = ga6.e(262144);
        e15 e15Var = F;
        if (e15Var != null && e15Var.a == e && e15Var.b == e2) {
            return e15Var;
        }
        e15 e15Var2 = new e15(e, e2);
        F = e15Var2;
        G++;
        return e15Var2;
    }

    public final void a(as3 as3Var) {
        this.o.add(as3Var);
    }

    public final void b(u99 u99Var) {
        if (u99Var == null) {
            return;
        }
        this.n.add(u99Var);
        u99Var.E2.b.add(new pu3(this, (byte) 1));
        h05 h05Var = new h05(this);
        ArrayList arrayList = u99Var.Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            u99Var.Q = arrayList;
        }
        arrayList.add(h05Var);
        u99Var.j(new wp2(this, (byte) 15));
    }

    public final void c(xlc xlcVar) {
        if (xlcVar != null) {
            e05 e05Var = new e05(this);
            ArrayList arrayList = xlcVar.S;
            if (!arrayList.contains(e05Var)) {
                arrayList.add(e05Var);
            }
        }
    }

    public final h15 d(l05 l05Var) {
        h15 h15Var = new h15();
        this.E.add(new m05(h15Var, l05Var));
        h15Var.a(l05Var.i());
        return h15Var;
    }

    public final y05 e() {
        y05 y05Var = this.D;
        y05 y05Var2 = this.C;
        if (y05Var == y05Var2) {
            y05Var.getClass();
            return y05Var;
        }
        y05Var.b = 0;
        int i = y05Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) y05Var2.a.get(i2);
            y05Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return y05Var;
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
        wkc a;
        ykc ykcVar;
        View view2 = this.m;
        if (view2 != view) {
            f05 f05Var = this.b;
            if (view2 != null && (ykcVar = (ykc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = ykcVar.a;
                if (arrayList.remove(f05Var)) {
                    wkc wkcVar = ykcVar.b;
                    if (wkcVar != null) {
                        ((jb9) wkcVar.a.b).remove(f05Var);
                    }
                    if (arrayList.isEmpty()) {
                        ykcVar.b = null;
                        view2.removeOnAttachStateChangeListener(ykcVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    no5.i("Cannot add OnPostDrawListener to root view");
                    return;
                }
                ykc ykcVar2 = (ykc) view.getTag(2131296699);
                if (ykcVar2 == null) {
                    ykcVar2 = new ykc();
                    view.setTag(2131296699, ykcVar2);
                    view.addOnAttachStateChangeListener(ykcVar2.c);
                }
                ArrayList arrayList2 = ykcVar2.a;
                if (!arrayList2.contains(f05Var)) {
                    arrayList2.add(f05Var);
                    if (view.isAttachedToWindow() && (a = x5f.a(view, ykcVar2)) != null) {
                        ((jb9) a.a.b).add(f05Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
