package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class hg2 extends qb9 {
    public final ig2 H;
    public final Context c;
    public final sz9 h;
    public gg2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public bm6 e = new bm6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public hg2(ig2 ig2Var, Context context) {
        this.H = ig2Var;
        this.c = context;
        sz9 sz9Var = new sz9(true);
        this.h = sz9Var;
        sz9Var.a = new fg2(this);
    }

    @Override
    public final void A(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof nn6) {
            ((nn6) view).a();
        }
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        if (rc9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        sz9 sz9Var = this.h;
        ArrayList arrayList = sz9Var.e;
        ArrayList arrayList2 = sz9Var.g;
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
        sz9 sz9Var = this.h;
        ig2 ig2Var = this.H;
        if (ig2Var.R != 0) {
            z = true;
        } else {
            z = false;
        }
        if (gd2.T(ig2Var.n)) {
            j = this.H.Q;
        } else {
            j = 0;
        }
        sz9Var.g(null, z, false, true, false, j, false, this.H.R, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.H.b.e(true, true);
            tq3 tq3Var = Utilities.g;
            gg2 gg2Var = new gg2(this, str, (byte) 0);
            this.n = gg2Var;
            tq3Var.c(gg2Var, 300L);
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
        pv pvVar;
        this.r = 0;
        sz9 sz9Var = this.h;
        int size = sz9Var.g.size();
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
        int size3 = sz9Var.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        ig2 ig2Var = this.H;
        if (ig2Var.r1 && (pvVar = ig2Var.c) != null) {
            vb9 adapter = pvVar.getAdapter();
            hg2 hg2Var = ig2Var.e;
            if (adapter != hg2Var) {
                pv pvVar2 = ig2Var.c;
                pvVar2.a2 = true;
                pvVar2.b2 = false;
                pvVar2.setAdapter(hg2Var);
                ig2Var.c.setFastScrollVisible(false);
                ig2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.rc9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg2.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        wue wueVar;
        ig2 ig2Var = this.H;
        if (i != 0) {
            wueVar = ((e) ig2Var).resourceProvider;
            view = new qa5(26, wueVar, this.c);
            view.setBackground(null);
        } else {
            if (ig2Var.h1 == 0) {
                z = true;
            } else {
                z = false;
            }
            nn6 nn6Var = new nn6(2, 2, null, this.c, z);
            nn6Var.K = true;
            nn6Var.setDelegate(new fg2(this));
            view = nn6Var;
        }
        return new rc9(view);
    }
}
