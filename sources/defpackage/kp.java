package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseIntArray;
import android.view.MenuItem;
public abstract class kp {
    public Object a;
    public Object b;

    public kp() {
        this.a = new SparseIntArray();
        this.b = new SparseIntArray();
    }

    public final void c() {
        hk hkVar = (hk) this.a;
        if (hkVar != null) {
            try {
                ((np) this.b).e.unregisterReceiver(hkVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public final MenuItem f(MenuItem menuItem) {
        if (menuItem instanceof plb) {
            plb plbVar = (plb) menuItem;
            kra kraVar = (kra) this.b;
            if (kraVar == null) {
                kraVar = new kra(0);
                this.b = kraVar;
            }
            MenuItem menuItem2 = (MenuItem) kraVar.get(plbVar);
            if (menuItem2 == null) {
                k67 k67Var = new k67((Context) this.a, plbVar);
                ((kra) this.b).put(plbVar, k67Var);
                return k67Var;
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
        hk hkVar = (hk) this.a;
        if (hkVar == null) {
            hkVar = new hk(this, (byte) 1);
            this.a = hkVar;
        }
        ((np) this.b).e.registerReceiver(hkVar, d);
    }

    public kp(Context context) {
        this.a = context;
    }

    public kp(np npVar) {
        this.b = npVar;
    }
}
