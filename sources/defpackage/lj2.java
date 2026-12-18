package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class lj2 extends an9 {
    public final mj2 H;
    public final Context c;
    public final ica h;
    public kj2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public cu6 e = new cu6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public lj2(mj2 mj2Var, Context context) {
        this.H = mj2Var;
        this.c = context;
        ica icaVar = new ica(true);
        this.h = icaVar;
        icaVar.a = new jj2(this);
    }

    @Override
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof ov6) {
            ((ov6) view).a();
        }
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        ica icaVar = this.h;
        ArrayList arrayList = icaVar.e;
        ArrayList arrayList2 = icaVar.g;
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
        ica icaVar = this.h;
        mj2 mj2Var = this.H;
        if (mj2Var.R != 0) {
            z = true;
        } else {
            z = false;
        }
        if (dg2.T(mj2Var.n)) {
            j = this.H.Q;
        } else {
            j = 0;
        }
        icaVar.g(null, z, false, true, false, j, false, this.H.R, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.H.b.e(true, true);
            iu3 iu3Var = Utilities.g;
            kj2 kj2Var = new kj2(this, str, (byte) 0);
            this.n = kj2Var;
            iu3Var.c(kj2Var, 300L);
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
        ev evVar;
        this.r = 0;
        ica icaVar = this.h;
        int size = icaVar.g.size();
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
        int size3 = icaVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        mj2 mj2Var = this.H;
        if (mj2Var.r1 && (evVar = mj2Var.c) != null) {
            gn9 adapter = evVar.getAdapter();
            lj2 lj2Var = mj2Var.e;
            if (adapter != lj2Var) {
                ev evVar2 = mj2Var.c;
                evVar2.a2 = true;
                evVar2.b2 = false;
                evVar2.setAdapter(lj2Var);
                mj2Var.c.setFastScrollVisible(false);
                mj2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.co9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lj2.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        f6c f6cVar;
        mj2 mj2Var = this.H;
        if (i != 0) {
            f6cVar = ((e) mj2Var).resourceProvider;
            view = new og5(26, f6cVar, this.c);
            view.setBackground(null);
        } else {
            if (mj2Var.h1 == 0) {
                z = true;
            } else {
                z = false;
            }
            ov6 ov6Var = new ov6(this.c, 2, 2, z, null);
            ov6Var.K = true;
            ov6Var.setDelegate(new jj2(this));
            view = ov6Var;
        }
        return new co9(view);
    }
}
