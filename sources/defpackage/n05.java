package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class n05 {
    public static d15 F;
    public static int G;
    public int A;
    public j05 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public int u;
    public boolean y;
    public int z;
    public final e05 b = new e05(this);
    public final ArrayList c = new ArrayList();
    public y05 d = y05.b;
    public final RectF e = new RectF();
    public final gc9 n = new gc9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF v = new RectF();
    public final Rect w = new Rect();
    public final Rect x = new Rect();
    public final x05 B = new x05();
    public final x05 C = new x05();
    public final x05 D = new x05();
    public final ArrayList E = new ArrayList();

    public static d15 f() {
        boolean e = oa6.e(256);
        boolean e2 = oa6.e(262144);
        d15 d15Var = F;
        if (d15Var != null && d15Var.a == e && d15Var.b == e2) {
            return d15Var;
        }
        d15 d15Var2 = new d15(e, e2);
        F = d15Var2;
        G++;
        return d15Var2;
    }

    public final void a(gr3 gr3Var) {
        this.o.add(gr3Var);
    }

    public final void b(ra9 ra9Var) {
        if (ra9Var == null) {
            return;
        }
        this.n.add(ra9Var);
        ra9Var.E2.b.add(new ut3(this, (byte) 1));
        g05 g05Var = new g05(this);
        ArrayList arrayList = ra9Var.Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            ra9Var.Q = arrayList;
        }
        arrayList.add(g05Var);
        ra9Var.j(new dp2(this, (byte) 14));
    }

    public final void c(umc umcVar) {
        if (umcVar != null) {
            d05 d05Var = new d05(this);
            ArrayList arrayList = umcVar.S;
            if (!arrayList.contains(d05Var)) {
                arrayList.add(d05Var);
            }
        }
    }

    public final g15 d(k05 k05Var) {
        g15 g15Var = new g15();
        this.E.add(new l05(g15Var, k05Var));
        g15Var.a(k05Var.g());
        return g15Var;
    }

    public final x05 e() {
        x05 x05Var = this.D;
        x05 x05Var2 = this.C;
        if (x05Var == x05Var2) {
            x05Var.getClass();
            return x05Var;
        }
        x05Var.b = 0;
        int i = x05Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) x05Var2.a.get(i2);
            x05Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return x05Var;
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
        slc a;
        ulc ulcVar;
        View view2 = this.m;
        if (view2 != view) {
            e05 e05Var = this.b;
            if (view2 != null && (ulcVar = (ulc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = ulcVar.a;
                if (arrayList.remove(e05Var)) {
                    slc slcVar = ulcVar.b;
                    if (slcVar != null) {
                        ((gc9) slcVar.a.b).remove(e05Var);
                    }
                    if (arrayList.isEmpty()) {
                        ulcVar.b = null;
                        view2.removeOnAttachStateChangeListener(ulcVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    wd6.i("Cannot add OnPostDrawListener to root view");
                    return;
                }
                ulc ulcVar2 = (ulc) view.getTag(2131296699);
                if (ulcVar2 == null) {
                    ulcVar2 = new ulc();
                    view.setTag(2131296699, ulcVar2);
                    view.addOnAttachStateChangeListener(ulcVar2.c);
                }
                ArrayList arrayList2 = ulcVar2.a;
                if (!arrayList2.contains(e05Var)) {
                    arrayList2.add(e05Var);
                    if (view.isAttachedToWindow() && (a = g7f.a(view, ulcVar2)) != null) {
                        ((gc9) a.a.b).add(e05Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
