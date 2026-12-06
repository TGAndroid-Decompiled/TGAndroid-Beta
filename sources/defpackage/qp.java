package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseIntArray;
import android.view.MenuItem;
public abstract class qp {
    public Object a;
    public Object b;

    public qp() {
        this.a = new SparseIntArray();
        this.b = new SparseIntArray();
    }

    public final void c() {
        ok okVar = (ok) this.a;
        if (okVar != null) {
            try {
                ((tp) this.b).e.unregisterReceiver(okVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public final MenuItem f(MenuItem menuItem) {
        if (menuItem instanceof lnb) {
            lnb lnbVar = (lnb) menuItem;
            kta ktaVar = (kta) this.b;
            if (ktaVar == null) {
                ktaVar = new kta(0);
                this.b = ktaVar;
            }
            MenuItem menuItem2 = (MenuItem) ktaVar.get(lnbVar);
            if (menuItem2 == null) {
                c77 c77Var = new c77((Context) this.a, lnbVar);
                ((kta) this.b).put(lnbVar, c77Var);
                return c77Var;
            }
            return menuItem2;
        }
        return menuItem;
    }

    public final int g(int i, int i2) {
        int i3 = i(i);
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i; i6++) {
            int i7 = i(i6);
            i4 += i7;
            if (i4 == i2) {
                i5++;
                i4 = 0;
            } else if (i4 > i2) {
                i5++;
                i4 = i7;
            }
        }
        if (i4 + i3 > i2) {
            return i5 + 1;
        }
        return i5;
    }

    public int h(int i, int i2) {
        int i3 = i(i);
        if (i3 != i2) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = i(i5);
                i4 += i6;
                if (i4 == i2) {
                    i4 = 0;
                } else if (i4 > i2) {
                    i4 = i6;
                }
            }
            if (i3 + i4 <= i2) {
                return i4;
            }
        }
        return 0;
    }

    public abstract int i(int i);

    public final void j() {
        ((SparseIntArray) this.a).clear();
    }

    public abstract void k();

    public final void l() {
        c();
        IntentFilter d = d();
        if (d.countActions() == 0) {
            return;
        }
        ok okVar = (ok) this.a;
        if (okVar == null) {
            okVar = new ok(this, (byte) 1);
            this.a = okVar;
        }
        ((tp) this.b).e.registerReceiver(okVar, d);
    }

    public qp(Context context) {
        this.a = context;
    }

    public qp(tp tpVar) {
        this.b = tpVar;
    }
}
