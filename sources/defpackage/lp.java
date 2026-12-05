package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseIntArray;
import android.view.MenuItem;
public abstract class lp {
    public Object a;
    public Object b;

    public lp() {
        this.a = new SparseIntArray();
        this.b = new SparseIntArray();
    }

    public final void c() {
        ik ikVar = (ik) this.a;
        if (ikVar != null) {
            try {
                ((op) this.b).e.unregisterReceiver(ikVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public final MenuItem f(MenuItem menuItem) {
        if (menuItem instanceof dnb) {
            dnb dnbVar = (dnb) menuItem;
            xsa xsaVar = (xsa) this.b;
            if (xsaVar == null) {
                xsaVar = new xsa(0);
                this.b = xsaVar;
            }
            MenuItem menuItem2 = (MenuItem) xsaVar.get(dnbVar);
            if (menuItem2 == null) {
                w67 w67Var = new w67((Context) this.a, dnbVar);
                ((xsa) this.b).put(dnbVar, w67Var);
                return w67Var;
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
        ik ikVar = (ik) this.a;
        if (ikVar == null) {
            ikVar = new ik(this, (byte) 1);
            this.a = ikVar;
        }
        ((op) this.b).e.registerReceiver(ikVar, d);
    }

    public lp(Context context) {
        this.a = context;
    }

    public lp(op opVar) {
        this.b = opVar;
    }
}
