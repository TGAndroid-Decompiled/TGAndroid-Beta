package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseIntArray;
import android.view.MenuItem;
public abstract class mq {
    public Object a;
    public Object b;

    public mq() {
        this.a = new SparseIntArray();
        this.b = new SparseIntArray();
    }

    public final void c() {
        il ilVar = (il) this.a;
        if (ilVar != null) {
            try {
                ((pq) this.b).e.unregisterReceiver(ilVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int e();

    public final MenuItem f(MenuItem menuItem) {
        if (menuItem instanceof vib) {
            vib vibVar = (vib) menuItem;
            zoa zoaVar = (zoa) this.b;
            if (zoaVar == null) {
                zoaVar = new zoa(0);
                this.b = zoaVar;
            }
            MenuItem menuItem2 = (MenuItem) zoaVar.get(vibVar);
            if (menuItem2 == null) {
                x57 x57Var = new x57((Context) this.a, vibVar);
                ((zoa) this.b).put(vibVar, x57Var);
                return x57Var;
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
        il ilVar = (il) this.a;
        if (ilVar == null) {
            ilVar = new il(this, (byte) 1);
            this.a = ilVar;
        }
        ((pq) this.b).e.registerReceiver(ilVar, d);
    }

    public mq(Context context) {
        this.a = context;
    }

    public mq(pq pqVar) {
        this.b = pqVar;
    }
}
