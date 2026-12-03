package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class qh2 extends kc9 {
    public final rh2 E;
    public final Context c;
    public final b1a h;
    public ph2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public zl6 e = new zl6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public qh2(rh2 rh2Var, Context context) {
        this.E = rh2Var;
        this.c = context;
        b1a b1aVar = new b1a(true);
        this.h = b1aVar;
        b1aVar.a = new oh2(this);
    }

    @Override
    public final void A(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof kn6) {
            ((kn6) view).a();
        }
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        b1a b1aVar = this.h;
        ArrayList arrayList = b1aVar.e;
        ArrayList arrayList2 = b1aVar.g;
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
        b1a b1aVar = this.h;
        rh2 rh2Var = this.E;
        if (rh2Var.O != 0) {
            z = true;
        } else {
            z = false;
        }
        if (ne2.T(rh2Var.n)) {
            j = this.E.N;
        } else {
            j = 0;
        }
        b1aVar.g(null, z, false, true, false, j, false, this.E.O, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.E.b.e(true, true);
            uq3 uq3Var = Utilities.g;
            ph2 ph2Var = new ph2(this, str, (byte) 0);
            this.n = ph2Var;
            uq3Var.d(ph2Var, 300L);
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
        ru ruVar;
        this.r = 0;
        b1a b1aVar = this.h;
        int size = b1aVar.g.size();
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
        int size3 = b1aVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        rh2 rh2Var = this.E;
        if (rh2Var.o1 && (ruVar = rh2Var.c) != null) {
            rc9 adapter = ruVar.getAdapter();
            qh2 qh2Var = rh2Var.e;
            if (adapter != qh2Var) {
                ru ruVar2 = rh2Var.c;
                ruVar2.X1 = true;
                ruVar2.Y1 = false;
                ruVar2.setAdapter(qh2Var);
                rh2Var.c.setFastScrollVisible(false);
                rh2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.od9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qh2.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        rtb rtbVar;
        rh2 rh2Var = this.E;
        if (i != 0) {
            rtbVar = ((e) rh2Var).resourceProvider;
            view = new g95(26, rtbVar, this.c);
            view.setBackground(null);
        } else {
            if (rh2Var.e1 == 0) {
                z = true;
            } else {
                z = false;
            }
            kn6 kn6Var = new kn6(this.c, 2, 2, z, null);
            kn6Var.H = true;
            kn6Var.setDelegate(new oh2(this));
            view = kn6Var;
        }
        return new od9(view);
    }
}
