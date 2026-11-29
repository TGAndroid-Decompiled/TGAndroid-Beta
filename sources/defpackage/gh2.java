package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class gh2 extends t99 {
    public final hh2 E;
    public final Context c;
    public final ky9 h;
    public fh2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public zj6 e = new zj6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public gh2(hh2 hh2Var, Context context) {
        this.E = hh2Var;
        this.c = context;
        ky9 ky9Var = new ky9(true);
        this.h = ky9Var;
        ky9Var.a = new eh2(this);
    }

    @Override
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof ll6) {
            ((ll6) view).a();
        }
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        ky9 ky9Var = this.h;
        ArrayList arrayList = ky9Var.e;
        ArrayList arrayList2 = ky9Var.g;
        int size = arrayList2.size();
        if (size != 0) {
            int i2 = size + 1;
            if (i2 > i) {
                if (i != 0) {
                    return (TLObject) arrayList2.get(i - 1);
                }
                return null;
            }
            i -= i2;
        }
        int size2 = this.d.size();
        if (size2 != 0) {
            int i3 = size2 + 1;
            if (i3 > i) {
                if (i != 0) {
                    return (TLObject) this.d.get(i - 1);
                }
                return null;
            }
            i -= i3;
        }
        int size3 = arrayList.size();
        if (size3 != 0 && size3 + 1 > i && i != 0) {
            return (TLObject) arrayList.get(i - 1);
        }
        return null;
    }

    public final void F(String str) {
        boolean z;
        long j;
        if (this.n != null) {
            Utilities.g.a(this.n);
            this.n = null;
        }
        this.d.clear();
        this.e.b();
        this.f.clear();
        this.h.f(null, null);
        ky9 ky9Var = this.h;
        hh2 hh2Var = this.E;
        if (hh2Var.O != 0) {
            z = true;
        } else {
            z = false;
        }
        if (de2.T(hh2Var.n)) {
            j = this.E.N;
        } else {
            j = 0;
        }
        ky9Var.g(null, z, false, true, false, j, false, this.E.O, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.E.b.e(true, true);
            aq3 aq3Var = Utilities.g;
            fh2 fh2Var = new fh2(this, str, (byte) 0);
            this.n = fh2Var;
            aq3Var.d(fh2Var, 300L);
        }
    }

    @Override
    public final int b() {
        return this.r;
    }

    @Override
    public final int d(int i) {
        if (i != this.y && i != this.w && i != this.x) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void f() {
        fv fvVar;
        this.r = 0;
        ky9 ky9Var = this.h;
        int size = ky9Var.g.size();
        if (size != 0) {
            this.w = 0;
            this.r = size + 1 + this.r;
        } else {
            this.w = -1;
        }
        int size2 = this.d.size();
        if (size2 != 0) {
            int i = this.r;
            this.x = i;
            this.r = size2 + 1 + i;
        } else {
            this.x = -1;
        }
        int size3 = ky9Var.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        hh2 hh2Var = this.E;
        if (hh2Var.o1 && (fvVar = hh2Var.c) != null) {
            aa9 adapter = fvVar.getAdapter();
            gh2 gh2Var = hh2Var.e;
            if (adapter != gh2Var) {
                fv fvVar2 = hh2Var.c;
                fvVar2.X1 = true;
                fvVar2.Y1 = false;
                fvVar2.setAdapter(gh2Var);
                hh2Var.c.setFastScrollVisible(false);
                hh2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.xa9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh2.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        wqb wqbVar;
        hh2 hh2Var = this.E;
        if (i != 0) {
            wqbVar = ((e) hh2Var).resourceProvider;
            view = new h75(26, wqbVar, this.c);
            view.setBackground(null);
        } else {
            if (hh2Var.e1 == 0) {
                z = true;
            } else {
                z = false;
            }
            ll6 ll6Var = new ll6(this.c, 2, 2, z, null);
            ll6Var.H = true;
            ll6Var.setDelegate(new eh2(this));
            view = ll6Var;
        }
        return new xa9(view);
    }
}
