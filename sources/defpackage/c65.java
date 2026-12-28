package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class c65 {
    public static t65 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public y55 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public b12 p;
    public ur q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final u55 b = new u55(this);
    public final ArrayList c = new ArrayList();
    public final o65 d = new o65(n65.c, new n65(true, 48.0f));
    public final RectF e = new RectF();
    public final wg9 n = new wg9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final m65 D = new m65();
    public final m65 E = new m65();
    public final m65 F = new m65();
    public final ArrayList G = new ArrayList();

    public static t65 f() {
        boolean e = crh.e(256);
        boolean e2 = crh.e(262144);
        t65 t65Var = H;
        if (t65Var != null && t65Var.a == e && t65Var.b == e2) {
            return t65Var;
        }
        t65 t65Var2 = new t65(e, e2);
        H = t65Var2;
        I++;
        return t65Var2;
    }

    public final void a(iu3 iu3Var) {
        this.o.add(iu3Var);
    }

    public final void b(kf9 kf9Var) {
        if (kf9Var == null) {
            return;
        }
        this.n.add(kf9Var);
        kf9Var.H2.b.add(new vw3(this, (byte) 1));
        kf9Var.j(new w62(this, (byte) 1));
        kf9Var.l(new eq2(this, (byte) 17));
    }

    public final void c(tff tffVar) {
        if (tffVar != null) {
            t55 t55Var = new t55(this);
            ArrayList arrayList = tffVar.V;
            if (!arrayList.contains(t55Var)) {
                arrayList.add(t55Var);
            }
        }
    }

    public final z65 d(z55 z55Var) {
        z65 z65Var = new z65();
        this.G.add(new a65(z65Var, z55Var));
        z65Var.a(z55Var.k());
        return z65Var;
    }

    public final m65 e() {
        m65 m65Var = this.F;
        m65 m65Var2 = this.E;
        if (m65Var == m65Var2) {
            m65Var.getClass();
            return m65Var;
        }
        m65Var.b = 0;
        int i = m65Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) m65Var2.a.get(i2);
            m65Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return m65Var;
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
        sef a;
        uef uefVar;
        View view2 = this.m;
        if (view2 != view) {
            u55 u55Var = this.b;
            if (view2 != null && (uefVar = (uef) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = uefVar.a;
                if (arrayList.remove(u55Var)) {
                    sef sefVar = uefVar.b;
                    if (sefVar != null) {
                        ((wg9) sefVar.a.c).remove(u55Var);
                    }
                    if (arrayList.isEmpty()) {
                        uefVar.b = null;
                        view2.removeOnAttachStateChangeListener(uefVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    ji6.l("Cannot add OnPostDrawListener to root view");
                    return;
                }
                uef uefVar2 = (uef) view.getTag(2131296699);
                if (uefVar2 == null) {
                    uefVar2 = new uef();
                    view.setTag(2131296699, uefVar2);
                    view.addOnAttachStateChangeListener(uefVar2.c);
                }
                ArrayList arrayList2 = uefVar2.a;
                if (!arrayList2.contains(u55Var)) {
                    arrayList2.add(u55Var);
                    if (view.isAttachedToWindow() && (a = u1i.a(view, uefVar2)) != null) {
                        ((wg9) a.a.c).add(u55Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
