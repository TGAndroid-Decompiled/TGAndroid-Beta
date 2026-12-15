package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class m45 {
    public static d55 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public i45 a;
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
    public final e45 b = new e45(this);
    public final ArrayList c = new ArrayList();
    public final y45 d = new y45(x45.c, new x45(true, 48.0f));
    public final RectF e = new RectF();
    public final rh9 n = new rh9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final w45 D = new w45();
    public final w45 E = new w45();
    public final w45 F = new w45();
    public final ArrayList G = new ArrayList();

    public static d55 f() {
        boolean e = ze6.e(256);
        boolean e2 = ze6.e(262144);
        d55 d55Var = H;
        if (d55Var != null && d55Var.a == e && d55Var.b == e2) {
            return d55Var;
        }
        d55 d55Var2 = new d55(e, e2);
        H = d55Var2;
        I++;
        return d55Var2;
    }

    public final void a(tt3 tt3Var) {
        this.o.add(tt3Var);
    }

    public final void b(eg9 eg9Var) {
        if (eg9Var == null) {
            return;
        }
        this.n.add(eg9Var);
        eg9Var.E2.b.add(new hw3(this, (byte) 1));
        eg9Var.j(new d72(this, (byte) 1));
        eg9Var.k(new br2(this, (byte) 16));
    }

    public final void c(ftc ftcVar) {
        if (ftcVar != null) {
            d45 d45Var = new d45(this);
            ArrayList arrayList = ftcVar.S;
            if (!arrayList.contains(d45Var)) {
                arrayList.add(d45Var);
            }
        }
    }

    public final j55 d(j45 j45Var) {
        j55 j55Var = new j55();
        this.G.add(new k45(j55Var, j45Var));
        j55Var.a(j45Var.h());
        return j55Var;
    }

    public final w45 e() {
        w45 w45Var = this.F;
        w45 w45Var2 = this.E;
        if (w45Var == w45Var2) {
            w45Var.getClass();
            return w45Var;
        }
        w45Var.b = 0;
        int i = w45Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) w45Var2.a.get(i2);
            w45Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return w45Var;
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
        esc a;
        gsc gscVar;
        View view2 = this.m;
        if (view2 != view) {
            e45 e45Var = this.b;
            if (view2 != null && (gscVar = (gsc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = gscVar.a;
                if (arrayList.remove(e45Var)) {
                    esc escVar = gscVar.b;
                    if (escVar != null) {
                        ((rh9) escVar.a.b).remove(e45Var);
                    }
                    if (arrayList.isEmpty()) {
                        gscVar.b = null;
                        view2.removeOnAttachStateChangeListener(gscVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    hi6.j("Cannot add OnPostDrawListener to root view");
                    return;
                }
                gsc gscVar2 = (gsc) view.getTag(2131296699);
                if (gscVar2 == null) {
                    gscVar2 = new gsc();
                    view.setTag(2131296699, gscVar2);
                    view.addOnAttachStateChangeListener(gscVar2.c);
                }
                ArrayList arrayList2 = gscVar2.a;
                if (!arrayList2.contains(e45Var)) {
                    arrayList2.add(e45Var);
                    if (view.isAttachedToWindow() && (a = zdf.a(view, gscVar2)) != null) {
                        ((rh9) a.a.b).add(e45Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
