package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class k15 {
    public static b25 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public g15 a;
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
    public final b15 b = new b15(this);
    public final ArrayList c = new ArrayList();
    public final w15 d = new w15(v15.c, new v15(true, 48.0f));
    public final RectF e = new RectF();
    public final kd9 n = new kd9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final u15 D = new u15();
    public final u15 E = new u15();
    public final u15 F = new u15();
    public final ArrayList G = new ArrayList();

    public static b25 f() {
        boolean e = mb6.e(256);
        boolean e2 = mb6.e(262144);
        b25 b25Var = H;
        if (b25Var != null && b25Var.a == e && b25Var.b == e2) {
            return b25Var;
        }
        b25 b25Var2 = new b25(e, e2);
        H = b25Var2;
        I++;
        return b25Var2;
    }

    public final void a(bs3 bs3Var) {
        this.o.add(bs3Var);
    }

    public final void b(tb9 tb9Var) {
        if (tb9Var == null) {
            return;
        }
        this.n.add(tb9Var);
        tb9Var.E2.b.add(new pu3(this, (byte) 1));
        d15 d15Var = new d15(this);
        ArrayList arrayList = tb9Var.Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            tb9Var.Q = arrayList;
        }
        arrayList.add(d15Var);
        tb9Var.j(new tp2(this, (byte) 15));
    }

    public final void c(xnc xncVar) {
        if (xncVar != null) {
            a15 a15Var = new a15(this);
            ArrayList arrayList = xncVar.S;
            if (!arrayList.contains(a15Var)) {
                arrayList.add(a15Var);
            }
        }
    }

    public final e25 d(h15 h15Var) {
        e25 e25Var = new e25();
        this.G.add(new i15(e25Var, h15Var));
        e25Var.a(h15Var.g());
        return e25Var;
    }

    public final u15 e() {
        u15 u15Var = this.F;
        u15 u15Var2 = this.E;
        if (u15Var == u15Var2) {
            u15Var.getClass();
            return u15Var;
        }
        u15Var.b = 0;
        int i = u15Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) u15Var2.a.get(i2);
            u15Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return u15Var;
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
        wmc a;
        ymc ymcVar;
        View view2 = this.m;
        if (view2 != view) {
            b15 b15Var = this.b;
            if (view2 != null && (ymcVar = (ymc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = ymcVar.a;
                if (arrayList.remove(b15Var)) {
                    wmc wmcVar = ymcVar.b;
                    if (wmcVar != null) {
                        ((kd9) wmcVar.a.b).remove(b15Var);
                    }
                    if (arrayList.isEmpty()) {
                        ymcVar.b = null;
                        view2.removeOnAttachStateChangeListener(ymcVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    ue6.j("Cannot add OnPostDrawListener to root view");
                    return;
                }
                ymc ymcVar2 = (ymc) view.getTag(2131296699);
                if (ymcVar2 == null) {
                    ymcVar2 = new ymc();
                    view.setTag(2131296699, ymcVar2);
                    view.addOnAttachStateChangeListener(ymcVar2.c);
                }
                ArrayList arrayList2 = ymcVar2.a;
                if (!arrayList2.contains(b15Var)) {
                    arrayList2.add(b15Var);
                    if (view.isAttachedToWindow() && (a = j8f.a(view, ymcVar2)) != null) {
                        ((kd9) a.a.b).add(b15Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
