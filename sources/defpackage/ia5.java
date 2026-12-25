package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class ia5 {
    public static za5 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public ea5 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public b32 p;
    public js q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final aa5 b = new aa5(this);
    public final ArrayList c = new ArrayList();
    public final ua5 d = new ua5(ta5.c, new ta5(true, 48.0f));
    public final RectF e = new RectF();
    public final hp9 n = new hp9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final sa5 D = new sa5();
    public final sa5 E = new sa5();
    public final sa5 F = new sa5();
    public final ArrayList G = new ArrayList();

    public static za5 f() {
        boolean e = ml6.e(256);
        boolean e2 = ml6.e(262144);
        za5 za5Var = H;
        if (za5Var != null && za5Var.a == e && za5Var.b == e2) {
            return za5Var;
        }
        za5 za5Var2 = new za5(e, e2);
        H = za5Var2;
        I++;
        return za5Var2;
    }

    public final void a(ox3 ox3Var) {
        this.o.add(ox3Var);
    }

    public final void b(un9 un9Var) {
        if (un9Var == null) {
            return;
        }
        this.n.add(un9Var);
        un9Var.H2.b.add(new a04(this, (byte) 1));
        un9Var.j(new b92(this, (byte) 1));
        un9Var.l(new zs2(this, (byte) 17));
    }

    public final void c(o4d o4dVar) {
        if (o4dVar != null) {
            z95 z95Var = new z95(this);
            ArrayList arrayList = o4dVar.V;
            if (!arrayList.contains(z95Var)) {
                arrayList.add(z95Var);
            }
        }
    }

    public final fb5 d(fa5 fa5Var) {
        fb5 fb5Var = new fb5();
        this.G.add(new ga5(fb5Var, fa5Var));
        fb5Var.a(fa5Var.i());
        return fb5Var;
    }

    public final sa5 e() {
        sa5 sa5Var = this.F;
        sa5 sa5Var2 = this.E;
        if (sa5Var == sa5Var2) {
            sa5Var.getClass();
            return sa5Var;
        }
        sa5Var.b = 0;
        int i = sa5Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) sa5Var2.a.get(i2);
            sa5Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return sa5Var;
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
        n3d a;
        p3d p3dVar;
        View view2 = this.m;
        if (view2 != view) {
            aa5 aa5Var = this.b;
            if (view2 != null && (p3dVar = (p3d) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = p3dVar.a;
                if (arrayList.remove(aa5Var)) {
                    n3d n3dVar = p3dVar.b;
                    if (n3dVar != null) {
                        ((hp9) n3dVar.a.c).remove(aa5Var);
                    }
                    if (arrayList.isEmpty()) {
                        p3dVar.b = null;
                        view2.removeOnAttachStateChangeListener(p3dVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    to6.k("Cannot add OnPostDrawListener to root view");
                    return;
                }
                p3d p3dVar2 = (p3d) view.getTag(2131296699);
                if (p3dVar2 == null) {
                    p3dVar2 = new p3d();
                    view.setTag(2131296699, p3dVar2);
                    view.addOnAttachStateChangeListener(p3dVar2.c);
                }
                ArrayList arrayList2 = p3dVar2.a;
                if (!arrayList2.contains(aa5Var)) {
                    arrayList2.add(aa5Var);
                    if (view.isAttachedToWindow() && (a = dqf.a(view, p3dVar2)) != null) {
                        ((hp9) a.a.c).add(aa5Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
