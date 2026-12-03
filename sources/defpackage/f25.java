package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class f25 {
    public static w25 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public b25 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public z02 p;
    public vq q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final w15 b = new w15(this);
    public final ArrayList c = new ArrayList();
    public final r25 d = new r25(q25.c, new q25(true, 48.0f));
    public final RectF e = new RectF();
    public final be9 n = new be9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final p25 D = new p25();
    public final p25 E = new p25();
    public final p25 F = new p25();
    public final ArrayList G = new ArrayList();

    public static w25 f() {
        boolean e = hc6.e(256);
        boolean e2 = hc6.e(262144);
        w25 w25Var = H;
        if (w25Var != null && w25Var.a == e && w25Var.b == e2) {
            return w25Var;
        }
        w25 w25Var2 = new w25(e, e2);
        H = w25Var2;
        I++;
        return w25Var2;
    }

    public final void a(vs3 vs3Var) {
        this.o.add(vs3Var);
    }

    public final void b(mc9 mc9Var) {
        if (mc9Var == null) {
            return;
        }
        this.n.add(mc9Var);
        mc9Var.E2.b.add(new jv3(this, (byte) 1));
        y15 y15Var = new y15(this);
        ArrayList arrayList = mc9Var.Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            mc9Var.Q = arrayList;
        }
        arrayList.add(y15Var);
        mc9Var.j(new hq2(this, (byte) 15));
    }

    public final void c(woc wocVar) {
        if (wocVar != null) {
            v15 v15Var = new v15(this);
            ArrayList arrayList = wocVar.S;
            if (!arrayList.contains(v15Var)) {
                arrayList.add(v15Var);
            }
        }
    }

    public final z25 d(c25 c25Var) {
        z25 z25Var = new z25();
        this.G.add(new d25(z25Var, c25Var));
        z25Var.a(c25Var.g());
        return z25Var;
    }

    public final p25 e() {
        p25 p25Var = this.F;
        p25 p25Var2 = this.E;
        if (p25Var == p25Var2) {
            p25Var.getClass();
            return p25Var;
        }
        p25Var.b = 0;
        int i = p25Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) p25Var2.a.get(i2);
            p25Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return p25Var;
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
            w15 w15Var = this.b;
            if (view2 != null && (xncVar = (xnc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = xncVar.a;
                if (arrayList.remove(w15Var)) {
                    vnc vncVar = xncVar.b;
                    if (vncVar != null) {
                        ((be9) vncVar.a.b).remove(w15Var);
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
                    pf6.i("Cannot add OnPostDrawListener to root view");
                    return;
                }
                xnc xncVar2 = (xnc) view.getTag(2131296699);
                if (xncVar2 == null) {
                    xncVar2 = new xnc();
                    view.setTag(2131296699, xncVar2);
                    view.addOnAttachStateChangeListener(xncVar2.c);
                }
                ArrayList arrayList2 = xncVar2.a;
                if (!arrayList2.contains(w15Var)) {
                    arrayList2.add(w15Var);
                    if (view.isAttachedToWindow() && (a = j9f.a(view, xncVar2)) != null) {
                        ((be9) a.a.b).add(w15Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
