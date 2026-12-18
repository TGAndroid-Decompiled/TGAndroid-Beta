package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class b95 {
    public static s95 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public x85 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public g22 p;
    public jr q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final t85 b = new t85(this);
    public final ArrayList c = new ArrayList();
    public final n95 d = new n95(m95.c, new m95(true, 48.0f));
    public final RectF e = new RectF();
    public final oo9 n = new oo9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final l95 D = new l95();
    public final l95 E = new l95();
    public final l95 F = new l95();
    public final ArrayList G = new ArrayList();

    public static s95 f() {
        boolean e = fk6.e(256);
        boolean e2 = fk6.e(262144);
        s95 s95Var = H;
        if (s95Var != null && s95Var.a == e && s95Var.b == e2) {
            return s95Var;
        }
        s95 s95Var2 = new s95(e, e2);
        H = s95Var2;
        I++;
        return s95Var2;
    }

    public final void a(jw3 jw3Var) {
        this.o.add(jw3Var);
    }

    public final void b(bn9 bn9Var) {
        if (bn9Var == null) {
            return;
        }
        this.n.add(bn9Var);
        bn9Var.H2.b.add(new uy3(this, (byte) 1));
        bn9Var.j(new g82(this, (byte) 1));
        bn9Var.l(new gs2(this, (byte) 16));
    }

    public final void c(p3d p3dVar) {
        if (p3dVar != null) {
            s85 s85Var = new s85(this);
            ArrayList arrayList = p3dVar.V;
            if (!arrayList.contains(s85Var)) {
                arrayList.add(s85Var);
            }
        }
    }

    public final y95 d(y85 y85Var) {
        y95 y95Var = new y95();
        this.G.add(new z85(y95Var, y85Var));
        y95Var.a(y85Var.h());
        return y95Var;
    }

    public final l95 e() {
        l95 l95Var = this.F;
        l95 l95Var2 = this.E;
        if (l95Var == l95Var2) {
            l95Var.getClass();
            return l95Var;
        }
        l95Var.b = 0;
        int i = l95Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) l95Var2.a.get(i2);
            l95Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return l95Var;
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
        o2d a;
        q2d q2dVar;
        View view2 = this.m;
        if (view2 != view) {
            t85 t85Var = this.b;
            if (view2 != null && (q2dVar = (q2d) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = q2dVar.a;
                if (arrayList.remove(t85Var)) {
                    o2d o2dVar = q2dVar.b;
                    if (o2dVar != null) {
                        ((oo9) o2dVar.a.b).remove(t85Var);
                    }
                    if (arrayList.isEmpty()) {
                        q2dVar.b = null;
                        view2.removeOnAttachStateChangeListener(q2dVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    nn6.k("Cannot add OnPostDrawListener to root view");
                    return;
                }
                q2d q2dVar2 = (q2d) view.getTag(2131296699);
                if (q2dVar2 == null) {
                    q2dVar2 = new q2d();
                    view.setTag(2131296699, q2dVar2);
                    view.addOnAttachStateChangeListener(q2dVar2.c);
                }
                ArrayList arrayList2 = q2dVar2.a;
                if (!arrayList2.contains(t85Var)) {
                    arrayList2.add(t85Var);
                    if (view.isAttachedToWindow() && (a = yof.a(view, q2dVar2)) != null) {
                        ((oo9) a.a.b).add(t85Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
