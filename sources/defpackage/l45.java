package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class l45 {
    public static c55 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public h45 a;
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
    public final d45 b = new d45(this);
    public final ArrayList c = new ArrayList();
    public final x45 d = new x45(w45.c, new w45(true, 48.0f));
    public final RectF e = new RectF();
    public final qh9 n = new qh9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final v45 D = new v45();
    public final v45 E = new v45();
    public final v45 F = new v45();
    public final ArrayList G = new ArrayList();

    public static c55 f() {
        boolean e = ye6.e(256);
        boolean e2 = ye6.e(262144);
        c55 c55Var = H;
        if (c55Var != null && c55Var.a == e && c55Var.b == e2) {
            return c55Var;
        }
        c55 c55Var2 = new c55(e, e2);
        H = c55Var2;
        I++;
        return c55Var2;
    }

    public final void a(st3 st3Var) {
        this.o.add(st3Var);
    }

    public final void b(dg9 dg9Var) {
        if (dg9Var == null) {
            return;
        }
        this.n.add(dg9Var);
        dg9Var.E2.b.add(new gw3(this, (byte) 1));
        dg9Var.j(new d72(this, (byte) 1));
        dg9Var.k(new br2(this, (byte) 16));
    }

    public final void c(dtc dtcVar) {
        if (dtcVar != null) {
            c45 c45Var = new c45(this);
            ArrayList arrayList = dtcVar.S;
            if (!arrayList.contains(c45Var)) {
                arrayList.add(c45Var);
            }
        }
    }

    public final i55 d(i45 i45Var) {
        i55 i55Var = new i55();
        this.G.add(new j45(i55Var, i45Var));
        i55Var.a(i45Var.h());
        return i55Var;
    }

    public final v45 e() {
        v45 v45Var = this.F;
        v45 v45Var2 = this.E;
        if (v45Var == v45Var2) {
            v45Var.getClass();
            return v45Var;
        }
        v45Var.b = 0;
        int i = v45Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) v45Var2.a.get(i2);
            v45Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return v45Var;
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
        csc a;
        esc escVar;
        View view2 = this.m;
        if (view2 != view) {
            d45 d45Var = this.b;
            if (view2 != null && (escVar = (esc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = escVar.a;
                if (arrayList.remove(d45Var)) {
                    csc cscVar = escVar.b;
                    if (cscVar != null) {
                        ((qh9) cscVar.a.b).remove(d45Var);
                    }
                    if (arrayList.isEmpty()) {
                        escVar.b = null;
                        view2.removeOnAttachStateChangeListener(escVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    gi6.j("Cannot add OnPostDrawListener to root view");
                    return;
                }
                esc escVar2 = (esc) view.getTag(2131296699);
                if (escVar2 == null) {
                    escVar2 = new esc();
                    view.setTag(2131296699, escVar2);
                    view.addOnAttachStateChangeListener(escVar2.c);
                }
                ArrayList arrayList2 = escVar2.a;
                if (!arrayList2.contains(d45Var)) {
                    arrayList2.add(d45Var);
                    if (view.isAttachedToWindow() && (a = xdf.a(view, escVar2)) != null) {
                        ((qh9) a.a.b).add(d45Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
