package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class t25 {
    public static k35 H;
    public static int I;
    public boolean A;
    public int B;
    public int C;
    public p25 a;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public int j;
    public int k;
    public int l;
    public View m;
    public d12 p;
    public ar q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public int w;
    public final k25 b = new k25(this);
    public final ArrayList c = new ArrayList();
    public final f35 d = new f35(e35.c, new e35(true, 48.0f));
    public final RectF e = new RectF();
    public final qf9 n = new qf9(0, false);
    public final ArrayList o = new ArrayList();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect z = new Rect();
    public final d35 D = new d35();
    public final d35 E = new d35();
    public final d35 F = new d35();
    public final ArrayList G = new ArrayList();

    public static k35 f() {
        boolean e = wc6.e(256);
        boolean e2 = wc6.e(262144);
        k35 k35Var = H;
        if (k35Var != null && k35Var.a == e && k35Var.b == e2) {
            return k35Var;
        }
        k35 k35Var2 = new k35(e, e2);
        H = k35Var2;
        I++;
        return k35Var2;
    }

    public final void a(at3 at3Var) {
        this.o.add(at3Var);
    }

    public final void b(ce9 ce9Var) {
        if (ce9Var == null) {
            return;
        }
        this.n.add(ce9Var);
        ce9Var.E2.b.add(new ov3(this, (byte) 1));
        m25 m25Var = new m25(this);
        ArrayList arrayList = ce9Var.Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            ce9Var.Q = arrayList;
        }
        arrayList.add(m25Var);
        ce9Var.j(new lq2(this, (byte) 15));
    }

    public final void c(tqc tqcVar) {
        if (tqcVar != null) {
            j25 j25Var = new j25(this);
            ArrayList arrayList = tqcVar.S;
            if (!arrayList.contains(j25Var)) {
                arrayList.add(j25Var);
            }
        }
    }

    public final n35 d(q25 q25Var) {
        n35 n35Var = new n35();
        this.G.add(new r25(n35Var, q25Var));
        n35Var.a(q25Var.i());
        return n35Var;
    }

    public final d35 e() {
        d35 d35Var = this.F;
        d35 d35Var2 = this.E;
        if (d35Var == d35Var2) {
            d35Var.getClass();
            return d35Var;
        }
        d35Var.b = 0;
        int i = d35Var2.b;
        for (int i2 = 0; i2 < i; i2++) {
            RectF rectF = (RectF) d35Var2.a.get(i2);
            d35Var.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        return d35Var;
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
        rpc a;
        tpc tpcVar;
        View view2 = this.m;
        if (view2 != view) {
            k25 k25Var = this.b;
            if (view2 != null && (tpcVar = (tpc) view2.getTag(2131296699)) != null) {
                ArrayList arrayList = tpcVar.a;
                if (arrayList.remove(k25Var)) {
                    rpc rpcVar = tpcVar.b;
                    if (rpcVar != null) {
                        ((qf9) rpcVar.a.b).remove(k25Var);
                    }
                    if (arrayList.isEmpty()) {
                        tpcVar.b = null;
                        view2.removeOnAttachStateChangeListener(tpcVar.c);
                        view2.setTag(2131296699, null);
                    }
                }
            }
            if (view != null) {
                if (view.isAttachedToWindow() && view == view.getRootView()) {
                    eg6.i("Cannot add OnPostDrawListener to root view");
                    return;
                }
                tpc tpcVar2 = (tpc) view.getTag(2131296699);
                if (tpcVar2 == null) {
                    tpcVar2 = new tpc();
                    view.setTag(2131296699, tpcVar2);
                    view.addOnAttachStateChangeListener(tpcVar2.c);
                }
                ArrayList arrayList2 = tpcVar2.a;
                if (!arrayList2.contains(k25Var)) {
                    arrayList2.add(k25Var);
                    if (view.isAttachedToWindow() && (a = hbf.a(view, tpcVar2)) != null) {
                        ((qf9) a.a.b).add(k25Var);
                    }
                }
            }
            this.m = view;
        }
    }
}
