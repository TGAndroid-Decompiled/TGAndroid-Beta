package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class d25 {
    public static u25 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public z15 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public y02 p;
    public uq q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final u15 b = new u15(this);
    public final ArrayList c = new ArrayList();
    public final p25 d = new p25(o25.c, new o25(true, 48.0f));
    public final RectF e = new RectF();
    public final ae9 n = new ae9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final n25 D = new n25();
    public final n25 E = new n25();
    public final n25 F = new n25();
    public final ArrayList G = new ArrayList();

    public static u25 f() {
        boolean e = fc6.e(256);
        boolean e2 = fc6.e(262144);
        u25 u25Var = H;
        if (u25Var != null && u25Var.a == e && u25Var.b == e2) {
            return u25Var;
        }
        u25 u25Var2 = new u25(e, e2);
        H = u25Var2;
        I++;
        return u25Var2;
    }

    public final void a(us3 us3Var) {
        this.o.add(us3Var);
    }

    public final void b(lc9 lc9Var) {
        if (lc9Var == null) {
            return;
        }
        this.n.add(lc9Var);
        lc9Var.E2.b.add(new iv3(this, (byte) 1));
        w15 w15Var = new w15(this);
        ArrayList arrayList = lc9Var.Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            lc9Var.Q = arrayList;
        }
        arrayList.add(w15Var);
        lc9Var.j(new gq2(this, (byte) 15));
    }

    public final void c(voc vocVar) {
        if (vocVar != null) {
            t15 t15Var = new t15(this);
            ArrayList arrayList = vocVar.S;
            if (!arrayList.contains(t15Var)) {
                arrayList.add(t15Var);
            }
        }
    }

    public final x25 d(a25 a25Var) {
        x25 x25Var = new x25();
        this.G.add(new b25(x25Var, a25Var));
        x25Var.a(a25Var.g());
        return x25Var;
    }

    public final n25 e() {
        n25 n25Var = this.F;
        n25 n25Var2 = this.E;
        if (n25Var == n25Var2) {
            n25Var.getClass();
            return n25Var;
        }
        n25Var.b = 0;
        int i = n25Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) n25Var2.a.get(i2);
            n25Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return n25Var;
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
        unc a;
        wnc wncVar;
        View view2 = this.m;
        if (view2 != view) {
            u15 u15Var = this.b;
            if (view2 != null && (wncVar = (wnc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = wncVar.a;
                if (arrayList.remove(u15Var)) {
                    unc uncVar = wncVar.b;
                    if (uncVar != null) {
                        ((ae9) uncVar.a.b).remove(u15Var);
                    }
                    if (arrayList.isEmpty()) {
                        wncVar.b = null;
                        view2.removeOnAttachStateChangeListener(wncVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    nf6.i("Cannot add OnPostDrawListener to root view");
                    return;
                }
                wnc wncVar2 = (wnc) view.getTag(2131296699);
                if (wncVar2 == null) {
                    wncVar2 = new wnc();
                    view.setTag(2131296699, wncVar2);
                    view.addOnAttachStateChangeListener(wncVar2.c);
                }
                ArrayList arrayList2 = wncVar2.a;
                if (!arrayList2.contains(u15Var)) {
                    arrayList2.add(u15Var);
                    if (view.isAttachedToWindow() && (a = j9f.a(view, wncVar2)) != null) {
                        ((ae9) a.a.b).add(u15Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
