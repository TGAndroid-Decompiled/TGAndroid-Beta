package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class sz4 {
    public static i05 F;
    public static int G;
    public int A;
    public oz4 a;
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
    public final jz4 b = new jz4(this);
    public final ArrayList c = new ArrayList();
    public d05 d = d05.b;
    public final RectF e = new RectF();
    public final za9 n = new za9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF v = new RectF();
    public final Rect w = new Rect();
    public final Rect x = new Rect();
    public final c05 B = new c05();
    public final c05 C = new c05();
    public final c05 D = new c05();
    public final ArrayList E = new ArrayList();

    public static i05 f() {
        boolean e = l96.e(256);
        boolean e2 = l96.e(262144);
        i05 i05Var = F;
        if (i05Var != null && i05Var.a == e && i05Var.b == e2) {
            return i05Var;
        }
        i05 i05Var2 = new i05(e, e2);
        F = i05Var2;
        G++;
        return i05Var2;
    }

    public final void a(dr3 dr3Var) {
        this.o.add(dr3Var);
    }

    public final void b(l99 l99Var) {
        if (l99Var == null) {
            return;
        }
        this.n.add(l99Var);
        l99Var.E2.b.add(new qt3(this, (byte) 1));
        lz4 lz4Var = new lz4(this);
        ArrayList arrayList = l99Var.Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            l99Var.Q = arrayList;
        }
        arrayList.add(lz4Var);
        l99Var.j(new cp2(this, (byte) 14));
    }

    public final void c(mlc mlcVar) {
        if (mlcVar != null) {
            iz4 iz4Var = new iz4(this);
            ArrayList arrayList = mlcVar.S;
            if (!arrayList.contains(iz4Var)) {
                arrayList.add(iz4Var);
            }
        }
    }

    public final l05 d(pz4 pz4Var) {
        l05 l05Var = new l05();
        this.E.add(new qz4(l05Var, pz4Var));
        l05Var.a(pz4Var.h());
        return l05Var;
    }

    public final c05 e() {
        c05 c05Var = this.D;
        c05 c05Var2 = this.C;
        if (c05Var == c05Var2) {
            c05Var.getClass();
            return c05Var;
        }
        c05Var.b = 0;
        int i = c05Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) c05Var2.a.get(i2);
            c05Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return c05Var;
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
        kkc a;
        mkc mkcVar;
        View view2 = this.m;
        if (view2 != view) {
            jz4 jz4Var = this.b;
            if (view2 != null && (mkcVar = (mkc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = mkcVar.a;
                if (arrayList.remove(jz4Var)) {
                    kkc kkcVar = mkcVar.b;
                    if (kkcVar != null) {
                        ((za9) kkcVar.a.b).remove(jz4Var);
                    }
                    if (arrayList.isEmpty()) {
                        mkcVar.b = null;
                        view2.removeOnAttachStateChangeListener(mkcVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    kr5.i("Cannot add OnPostDrawListener to root view");
                    return;
                }
                mkc mkcVar2 = (mkc) view.getTag(2131296699);
                if (mkcVar2 == null) {
                    mkcVar2 = new mkc();
                    view.setTag(2131296699, mkcVar2);
                    view.addOnAttachStateChangeListener(mkcVar2.c);
                }
                ArrayList arrayList2 = mkcVar2.a;
                if (!arrayList2.contains(jz4Var)) {
                    arrayList2.add(jz4Var);
                    if (view.isAttachedToWindow() && (a = l5f.a(view, mkcVar2)) != null) {
                        ((za9) a.a.b).add(jz4Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
