package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class e25 {
    public static v25 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public a25 a;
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
    public final v15 b = new v15(this);
    public final ArrayList c = new ArrayList();
    public final q25 d = new q25(p25.c, new p25(true, 48.0f));
    public final RectF e = new RectF();
    public final be9 n = new be9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final o25 D = new o25();
    public final o25 E = new o25();
    public final o25 F = new o25();
    public final ArrayList G = new ArrayList();

    public static v25 f() {
        boolean e = gc6.e(256);
        boolean e2 = gc6.e(262144);
        v25 v25Var = H;
        if (v25Var != null && v25Var.a == e && v25Var.b == e2) {
            return v25Var;
        }
        v25 v25Var2 = new v25(e, e2);
        H = v25Var2;
        I++;
        return v25Var2;
    }

    public final void a(us3 us3Var) {
        this.o.add(us3Var);
    }

    public final void b(mc9 mc9Var) {
        if (mc9Var == null) {
            return;
        }
        this.n.add(mc9Var);
        mc9Var.E2.b.add(new iv3(this, (byte) 1));
        x15 x15Var = new x15(this);
        ArrayList arrayList = mc9Var.Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            mc9Var.Q = arrayList;
        }
        arrayList.add(x15Var);
        mc9Var.j(new gq2(this, (byte) 15));
    }

    public final void c(woc wocVar) {
        if (wocVar != null) {
            u15 u15Var = new u15(this);
            ArrayList arrayList = wocVar.S;
            if (!arrayList.contains(u15Var)) {
                arrayList.add(u15Var);
            }
        }
    }

    public final y25 d(b25 b25Var) {
        y25 y25Var = new y25();
        this.G.add(new c25(y25Var, b25Var));
        y25Var.a(b25Var.g());
        return y25Var;
    }

    public final o25 e() {
        o25 o25Var = this.F;
        o25 o25Var2 = this.E;
        if (o25Var == o25Var2) {
            o25Var.getClass();
            return o25Var;
        }
        o25Var.b = 0;
        int i = o25Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) o25Var2.a.get(i2);
            o25Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return o25Var;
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
        vnc a;
        xnc xncVar;
        View view2 = this.m;
        if (view2 != view) {
            v15 v15Var = this.b;
            if (view2 != null && (xncVar = (xnc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = xncVar.a;
                if (arrayList.remove(v15Var)) {
                    vnc vncVar = xncVar.b;
                    if (vncVar != null) {
                        ((be9) vncVar.a.b).remove(v15Var);
                    }
                    if (arrayList.isEmpty()) {
                        xncVar.b = null;
                        view2.removeOnAttachStateChangeListener(xncVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    of6.i("Cannot add OnPostDrawListener to root view");
                    return;
                }
                xnc xncVar2 = (xnc) view.getTag(2131296699);
                if (xncVar2 == null) {
                    xncVar2 = new xnc();
                    view.setTag(2131296699, xncVar2);
                    view.addOnAttachStateChangeListener(xncVar2.c);
                }
                ArrayList arrayList2 = xncVar2.a;
                if (!arrayList2.contains(v15Var)) {
                    arrayList2.add(v15Var);
                    if (view.isAttachedToWindow() && (a = k9f.a(view, xncVar2)) != null) {
                        ((be9) a.a.b).add(v15Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
