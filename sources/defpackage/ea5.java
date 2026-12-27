package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class ea5 {
    public static va5 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public aa5 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public w22 p;
    public hs q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final w95 b = new w95(this);
    public final ArrayList c = new ArrayList();
    public final qa5 d = new qa5(pa5.c, new pa5(true, 48.0f));
    public final RectF e = new RectF();
    public final bq9 n = new bq9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final oa5 D = new oa5();
    public final oa5 E = new oa5();
    public final oa5 F = new oa5();
    public final ArrayList G = new ArrayList();

    public static va5 f() {
        boolean e = il6.e(256);
        boolean e2 = il6.e(262144);
        va5 va5Var = H;
        if (va5Var != null && va5Var.a == e && va5Var.b == e2) {
            return va5Var;
        }
        va5 va5Var2 = new va5(e, e2);
        H = va5Var2;
        I++;
        return va5Var2;
    }

    public final void a(kx3 kx3Var) {
        this.o.add(kx3Var);
    }

    public final void b(oo9 oo9Var) {
        if (oo9Var == null) {
            return;
        }
        this.n.add(oo9Var);
        oo9Var.H2.b.add(new wz3(this, (byte) 1));
        oo9Var.j(new w82(this, (byte) 1));
        oo9Var.l(new ts2(this, (byte) 17));
    }

    public final void c(fpe fpeVar) {
        if (fpeVar != null) {
            v95 v95Var = new v95(this);
            ArrayList arrayList = fpeVar.V;
            if (!arrayList.contains(v95Var)) {
                arrayList.add(v95Var);
            }
        }
    }

    public final bb5 d(ba5 ba5Var) {
        bb5 bb5Var = new bb5();
        this.G.add(new ca5(bb5Var, ba5Var));
        bb5Var.a(ba5Var.c());
        return bb5Var;
    }

    public final oa5 e() {
        oa5 oa5Var = this.F;
        oa5 oa5Var2 = this.E;
        if (oa5Var == oa5Var2) {
            oa5Var.getClass();
            return oa5Var;
        }
        oa5Var.b = 0;
        int i = oa5Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) oa5Var2.a.get(i2);
            oa5Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return oa5Var;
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
        eoe a;
        goe goeVar;
        View view2 = this.m;
        if (view2 != view) {
            w95 w95Var = this.b;
            if (view2 != null && (goeVar = (goe) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = goeVar.a;
                if (arrayList.remove(w95Var)) {
                    eoe eoeVar = goeVar.b;
                    if (eoeVar != null) {
                        ((bq9) eoeVar.a.c).remove(w95Var);
                    }
                    if (arrayList.isEmpty()) {
                        goeVar.b = null;
                        view2.removeOnAttachStateChangeListener(goeVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    po6.j("Cannot add OnPostDrawListener to root view");
                    return;
                }
                goe goeVar2 = (goe) view.getTag(2131296699);
                if (goeVar2 == null) {
                    goeVar2 = new goe();
                    view.setTag(2131296699, goeVar2);
                    view.addOnAttachStateChangeListener(goeVar2.c);
                }
                ArrayList arrayList2 = goeVar2.a;
                if (!arrayList2.contains(w95Var)) {
                    arrayList2.add(w95Var);
                    if (view.isAttachedToWindow() && (a = xah.a(view, goeVar2)) != null) {
                        ((bq9) a.a.c).add(w95Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
