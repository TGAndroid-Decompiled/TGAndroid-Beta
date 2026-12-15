package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class o45 {
    public static f55 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public k45 a;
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
    public final g45 b = new g45(this);
    public final ArrayList c = new ArrayList();
    public final a55 d = new a55(z45.c, new z45(true, 48.0f));
    public final RectF e = new RectF();
    public final th9 n = new th9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final y45 D = new y45();
    public final y45 E = new y45();
    public final y45 F = new y45();
    public final ArrayList G = new ArrayList();

    public static f55 f() {
        boolean e = bf6.e(256);
        boolean e2 = bf6.e(262144);
        f55 f55Var = H;
        if (f55Var != null && f55Var.a == e && f55Var.b == e2) {
            return f55Var;
        }
        f55 f55Var2 = new f55(e, e2);
        H = f55Var2;
        I++;
        return f55Var2;
    }

    public final void a(tt3 tt3Var) {
        this.o.add(tt3Var);
    }

    public final void b(gg9 gg9Var) {
        if (gg9Var == null) {
            return;
        }
        this.n.add(gg9Var);
        gg9Var.E2.b.add(new hw3(this, (byte) 1));
        gg9Var.j(new d72(this, (byte) 1));
        gg9Var.k(new br2(this, (byte) 16));
    }

    public final void c(htc htcVar) {
        if (htcVar != null) {
            f45 f45Var = new f45(this);
            ArrayList arrayList = htcVar.S;
            if (!arrayList.contains(f45Var)) {
                arrayList.add(f45Var);
            }
        }
    }

    public final l55 d(l45 l45Var) {
        l55 l55Var = new l55();
        this.G.add(new m45(l55Var, l45Var));
        l55Var.a(l45Var.h());
        return l55Var;
    }

    public final y45 e() {
        y45 y45Var = this.F;
        y45 y45Var2 = this.E;
        if (y45Var == y45Var2) {
            y45Var.getClass();
            return y45Var;
        }
        y45Var.b = 0;
        int i = y45Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) y45Var2.a.get(i2);
            y45Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return y45Var;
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
        gsc a;
        isc iscVar;
        View view2 = this.m;
        if (view2 != view) {
            g45 g45Var = this.b;
            if (view2 != null && (iscVar = (isc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = iscVar.a;
                if (arrayList.remove(g45Var)) {
                    gsc gscVar = iscVar.b;
                    if (gscVar != null) {
                        ((th9) gscVar.a.b).remove(g45Var);
                    }
                    if (arrayList.isEmpty()) {
                        iscVar.b = null;
                        view2.removeOnAttachStateChangeListener(iscVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    ji6.j("Cannot add OnPostDrawListener to root view");
                    return;
                }
                isc iscVar2 = (isc) view.getTag(2131296699);
                if (iscVar2 == null) {
                    iscVar2 = new isc();
                    view.setTag(2131296699, iscVar2);
                    view.addOnAttachStateChangeListener(iscVar2.c);
                }
                ArrayList arrayList2 = iscVar2.a;
                if (!arrayList2.contains(g45Var)) {
                    arrayList2.add(g45Var);
                    if (view.isAttachedToWindow() && (a = bef.a(view, iscVar2)) != null) {
                        ((th9) a.a.b).add(g45Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
