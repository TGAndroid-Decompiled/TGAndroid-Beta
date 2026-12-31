package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class j35 {
    public static a45 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public f35 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public yz1 p;
    public wr q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final b35 b = new b35(this);
    public final ArrayList c = new ArrayList();
    public final v35 d = new v35(u35.c, new u35(true, 48.0f));
    public final RectF e = new RectF();
    public final ed9 n = new ed9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final t35 D = new t35();
    public final t35 E = new t35();
    public final t35 F = new t35();
    public final ArrayList G = new ArrayList();

    public static a45 f() {
        boolean e = a3i.e(256);
        boolean e2 = a3i.e(262144);
        a45 a45Var = H;
        if (a45Var != null && a45Var.a == e && a45Var.b == e2) {
            return a45Var;
        }
        a45 a45Var2 = new a45(e, e2);
        H = a45Var2;
        I++;
        return a45Var2;
    }

    public final void a(ts3 ts3Var) {
        this.o.add(ts3Var);
    }

    public final void b(rb9 rb9Var) {
        if (rb9Var == null) {
            return;
        }
        this.n.add(rb9Var);
        rb9Var.H2.b.add(new gv3(this, (byte) 1));
        rb9Var.j(new t52(this, (byte) 1));
        rb9Var.l(new qo2(this, (byte) 18));
    }

    public final void c(urf urfVar) {
        if (urfVar != null) {
            a35 a35Var = new a35(this);
            ArrayList arrayList = urfVar.V;
            if (!arrayList.contains(a35Var)) {
                arrayList.add(a35Var);
            }
        }
    }

    public final g45 d(g35 g35Var) {
        g45 g45Var = new g45();
        this.G.add(new h35(g45Var, g35Var));
        g45Var.a(g35Var.h());
        return g45Var;
    }

    public final t35 e() {
        t35 t35Var = this.F;
        t35 t35Var2 = this.E;
        if (t35Var == t35Var2) {
            t35Var.getClass();
            return t35Var;
        }
        t35Var.b = 0;
        int i = t35Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) t35Var2.a.get(i2);
            t35Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return t35Var;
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
        tqf a;
        vqf vqfVar;
        View view2 = this.m;
        if (view2 != view) {
            b35 b35Var = this.b;
            if (view2 != null && (vqfVar = (vqf) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = vqfVar.a;
                if (arrayList.remove(b35Var)) {
                    tqf tqfVar = vqfVar.b;
                    if (tqfVar != null) {
                        ((ed9) tqfVar.a.b).remove(b35Var);
                    }
                    if (arrayList.isEmpty()) {
                        vqfVar.b = null;
                        view2.removeOnAttachStateChangeListener(vqfVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    qf6.j("Cannot add OnPostDrawListener to root view");
                    return;
                }
                vqf vqfVar2 = (vqf) view.getTag(2131296699);
                if (vqfVar2 == null) {
                    vqfVar2 = new vqf();
                    view.setTag(2131296699, vqfVar2);
                    view.addOnAttachStateChangeListener(vqfVar2.c);
                }
                ArrayList arrayList2 = vqfVar2.a;
                if (!arrayList2.contains(b35Var)) {
                    arrayList2.add(b35Var);
                    if (view.isAttachedToWindow() && (a = oei.a(view, vqfVar2)) != null) {
                        ((ed9) a.a.b).add(b35Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
