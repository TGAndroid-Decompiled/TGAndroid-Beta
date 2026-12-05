package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class n25 {
    public static e35 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public j25 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public y02 p;
    public vq q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final e25 b = new e25(this);
    public final ArrayList c = new ArrayList();
    public final z25 d = new z25(y25.c, new y25(true, 48.0f));
    public final RectF e = new RectF();
    public final gf9 n = new gf9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final x25 D = new x25();
    public final x25 E = new x25();
    public final x25 F = new x25();
    public final ArrayList G = new ArrayList();

    public static e35 f() {
        boolean e = rc6.e(256);
        boolean e2 = rc6.e(262144);
        e35 e35Var = H;
        if (e35Var != null && e35Var.a == e && e35Var.b == e2) {
            return e35Var;
        }
        e35 e35Var2 = new e35(e, e2);
        H = e35Var2;
        I++;
        return e35Var2;
    }

    public final void a(ws3 ws3Var) {
        this.o.add(ws3Var);
    }

    public final void b(td9 td9Var) {
        if (td9Var == null) {
            return;
        }
        this.n.add(td9Var);
        td9Var.E2.b.add(new kv3(this, (byte) 1));
        g25 g25Var = new g25(this);
        ArrayList arrayList = td9Var.Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            td9Var.Q = arrayList;
        }
        arrayList.add(g25Var);
        td9Var.j(new hq2(this, (byte) 15));
    }

    public final void c(mqc mqcVar) {
        if (mqcVar != null) {
            d25 d25Var = new d25(this);
            ArrayList arrayList = mqcVar.S;
            if (!arrayList.contains(d25Var)) {
                arrayList.add(d25Var);
            }
        }
    }

    public final h35 d(k25 k25Var) {
        h35 h35Var = new h35();
        this.G.add(new l25(h35Var, k25Var));
        h35Var.a(k25Var.g());
        return h35Var;
    }

    public final x25 e() {
        x25 x25Var = this.F;
        x25 x25Var2 = this.E;
        if (x25Var == x25Var2) {
            x25Var.getClass();
            return x25Var;
        }
        x25Var.b = 0;
        int i = x25Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) x25Var2.a.get(i2);
            x25Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return x25Var;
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
        kpc a;
        mpc mpcVar;
        View view2 = this.m;
        if (view2 != view) {
            e25 e25Var = this.b;
            if (view2 != null && (mpcVar = (mpc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = mpcVar.a;
                if (arrayList.remove(e25Var)) {
                    kpc kpcVar = mpcVar.b;
                    if (kpcVar != null) {
                        ((gf9) kpcVar.a.b).remove(e25Var);
                    }
                    if (arrayList.isEmpty()) {
                        mpcVar.b = null;
                        view2.removeOnAttachStateChangeListener(mpcVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    zf6.i("Cannot add OnPostDrawListener to root view");
                    return;
                }
                mpc mpcVar2 = (mpc) view.getTag(2131296699);
                if (mpcVar2 == null) {
                    mpcVar2 = new mpc();
                    view.setTag(2131296699, mpcVar2);
                    view.addOnAttachStateChangeListener(mpcVar2.c);
                }
                ArrayList arrayList2 = mpcVar2.a;
                if (!arrayList2.contains(e25Var)) {
                    arrayList2.add(e25Var);
                    if (view.isAttachedToWindow() && (a = bbf.a(view, mpcVar2)) != null) {
                        ((gf9) a.a.b).add(e25Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
