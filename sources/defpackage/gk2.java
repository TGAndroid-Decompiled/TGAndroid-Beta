package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class gk2 extends no9 {
    public final hk2 H;
    public final Context c;
    public final oda h;
    public fk2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public fv6 e = new fv6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public gk2(hk2 hk2Var, Context context) {
        this.H = hk2Var;
        this.c = context;
        oda odaVar = new oda(true);
        this.h = odaVar;
        odaVar.a = new ek2(this);
    }

    @Override
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof sw6) {
            ((sw6) view).a();
        }
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        oda odaVar = this.h;
        ArrayList arrayList = odaVar.e;
        ArrayList arrayList2 = odaVar.g;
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
        oda odaVar = this.h;
        hk2 hk2Var = this.H;
        if (hk2Var.R != 0) {
            z = true;
        } else {
            z = false;
        }
        if (yg2.T(hk2Var.n)) {
            j = this.H.Q;
        } else {
            j = 0;
        }
        odaVar.g(null, z, false, true, false, j, false, this.H.R, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.H.b.e(true, true);
            jv3 jv3Var = Utilities.g;
            fk2 fk2Var = new fk2(this, str, (byte) 0);
            this.n = fk2Var;
            jv3Var.c(fk2Var, 300L);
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
        cw cwVar;
        this.r = 0;
        oda odaVar = this.h;
        int size = odaVar.g.size();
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
        int size3 = odaVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        hk2 hk2Var = this.H;
        if (hk2Var.r1 && (cwVar = hk2Var.c) != null) {
            to9 adapter = cwVar.getAdapter();
            gk2 gk2Var = hk2Var.e;
            if (adapter != gk2Var) {
                cw cwVar2 = hk2Var.c;
                cwVar2.a2 = true;
                cwVar2.b2 = false;
                cwVar2.setAdapter(gk2Var);
                hk2Var.c.setFastScrollVisible(false);
                hk2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.pp9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk2.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        krd krdVar;
        hk2 hk2Var = this.H;
        if (i != 0) {
            krdVar = ((e) hk2Var).resourceProvider;
            view = new mh5(26, krdVar, this.c);
            view.setBackground(null);
        } else {
            if (hk2Var.h1 == 0) {
                z = true;
            } else {
                z = false;
            }
            sw6 sw6Var = new sw6(2, 2, null, this.c, z);
            sw6Var.K = true;
            sw6Var.setDelegate(new ek2(this));
            view = sw6Var;
        }
        return new pp9(view);
    }
}
