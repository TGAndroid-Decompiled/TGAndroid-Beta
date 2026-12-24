package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class ka5 {
    public static bb5 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public ga5 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public d32 p;
    public js q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final ca5 b = new ca5(this);
    public final ArrayList c = new ArrayList();
    public final wa5 d = new wa5(va5.c, new va5(true, 48.0f));
    public final RectF e = new RectF();
    public final hq9 n = new hq9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final ua5 D = new ua5();
    public final ua5 E = new ua5();
    public final ua5 F = new ua5();
    public final ArrayList G = new ArrayList();

    public static bb5 f() {
        boolean e = ol6.e(256);
        boolean e2 = ol6.e(262144);
        bb5 bb5Var = H;
        if (bb5Var != null && bb5Var.a == e && bb5Var.b == e2) {
            return bb5Var;
        }
        bb5 bb5Var2 = new bb5(e, e2);
        H = bb5Var2;
        I++;
        return bb5Var2;
    }

    public final void a(qx3 qx3Var) {
        this.o.add(qx3Var);
    }

    public final void b(uo9 uo9Var) {
        if (uo9Var == null) {
            return;
        }
        this.n.add(uo9Var);
        uo9Var.H2.b.add(new c04(this, (byte) 1));
        uo9Var.j(new d92(this, (byte) 1));
        uo9Var.l(new bt2(this, (byte) 17));
    }

    public final void c(z5d z5dVar) {
        if (z5dVar != null) {
            ba5 ba5Var = new ba5(this);
            ArrayList arrayList = z5dVar.V;
            if (!arrayList.contains(ba5Var)) {
                arrayList.add(ba5Var);
            }
        }
    }

    public final hb5 d(ha5 ha5Var) {
        hb5 hb5Var = new hb5();
        this.G.add(new ia5(hb5Var, ha5Var));
        hb5Var.a(ha5Var.i());
        return hb5Var;
    }

    public final ua5 e() {
        ua5 ua5Var = this.F;
        ua5 ua5Var2 = this.E;
        if (ua5Var == ua5Var2) {
            ua5Var.getClass();
            return ua5Var;
        }
        ua5Var.b = 0;
        int i = ua5Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) ua5Var2.a.get(i2);
            ua5Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return ua5Var;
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
        y4d a;
        a5d a5dVar;
        View view2 = this.m;
        if (view2 != view) {
            ca5 ca5Var = this.b;
            if (view2 != null && (a5dVar = (a5d) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = a5dVar.a;
                if (arrayList.remove(ca5Var)) {
                    y4d y4dVar = a5dVar.b;
                    if (y4dVar != null) {
                        ((hq9) y4dVar.a.c).remove(ca5Var);
                    }
                    if (arrayList.isEmpty()) {
                        a5dVar.b = null;
                        view2.removeOnAttachStateChangeListener(a5dVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    wo6.j("Cannot add OnPostDrawListener to root view");
                    return;
                }
                a5d a5dVar2 = (a5d) view.getTag(2131296699);
                if (a5dVar2 == null) {
                    a5dVar2 = new a5d();
                    view.setTag(2131296699, a5dVar2);
                    view.addOnAttachStateChangeListener(a5dVar2.c);
                }
                ArrayList arrayList2 = a5dVar2.a;
                if (!arrayList2.contains(ca5Var)) {
                    arrayList2.add(ca5Var);
                    if (view.isAttachedToWindow() && (a = lrf.a(view, a5dVar2)) != null) {
                        ((hq9) a.a.c).add(ca5Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
