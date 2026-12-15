package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class j45 {
    public static a55 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public f45 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public e12 p;
    public ir q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final b45 b = new b45(this);
    public final ArrayList c = new ArrayList();
    public final v45 d = new v45(u45.c, new u45(true, 48.0f));
    public final RectF e = new RectF();
    public final nh9 n = new nh9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final t45 D = new t45();
    public final t45 E = new t45();
    public final t45 F = new t45();
    public final ArrayList G = new ArrayList();

    public static a55 f() {
        boolean e = we6.e(256);
        boolean e2 = we6.e(262144);
        a55 a55Var = H;
        if (a55Var != null && a55Var.a == e && a55Var.b == e2) {
            return a55Var;
        }
        a55 a55Var2 = new a55(e, e2);
        H = a55Var2;
        I++;
        return a55Var2;
    }

    public final void a(qt3 qt3Var) {
        this.o.add(qt3Var);
    }

    public final void b(ag9 ag9Var) {
        if (ag9Var == null) {
            return;
        }
        this.n.add(ag9Var);
        ag9Var.E2.b.add(new ew3(this, (byte) 1));
        ag9Var.j(new d72(this, (byte) 1));
        ag9Var.k(new br2(this, (byte) 16));
    }

    public final void c(vsc vscVar) {
        if (vscVar != null) {
            a45 a45Var = new a45(this);
            ArrayList arrayList = vscVar.S;
            if (!arrayList.contains(a45Var)) {
                arrayList.add(a45Var);
            }
        }
    }

    public final g55 d(g45 g45Var) {
        g55 g55Var = new g55();
        this.G.add(new h45(g55Var, g45Var));
        g55Var.a(g45Var.h());
        return g55Var;
    }

    public final t45 e() {
        t45 t45Var = this.F;
        t45 t45Var2 = this.E;
        if (t45Var == t45Var2) {
            t45Var.getClass();
            return t45Var;
        }
        t45Var.b = 0;
        int i = t45Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) t45Var2.a.get(i2);
            t45Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return t45Var;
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
        urc a;
        wrc wrcVar;
        View view2 = this.m;
        if (view2 != view) {
            b45 b45Var = this.b;
            if (view2 != null && (wrcVar = (wrc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = wrcVar.a;
                if (arrayList.remove(b45Var)) {
                    urc urcVar = wrcVar.b;
                    if (urcVar != null) {
                        ((nh9) urcVar.a.b).remove(b45Var);
                    }
                    if (arrayList.isEmpty()) {
                        wrcVar.b = null;
                        view2.removeOnAttachStateChangeListener(wrcVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    ei6.j("Cannot add OnPostDrawListener to root view");
                    return;
                }
                wrc wrcVar2 = (wrc) view.getTag(2131296699);
                if (wrcVar2 == null) {
                    wrcVar2 = new wrc();
                    view.setTag(2131296699, wrcVar2);
                    view.addOnAttachStateChangeListener(wrcVar2.c);
                }
                ArrayList arrayList2 = wrcVar2.a;
                if (!arrayList2.contains(b45Var)) {
                    arrayList2.add(b45Var);
                    if (view.isAttachedToWindow() && (a = ndf.a(view, wrcVar2)) != null) {
                        ((nh9) a.a.b).add(b45Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
