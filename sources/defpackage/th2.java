package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class th2 extends jf9 {
    public final uh2 H;
    public final Context c;
    public final v3a h;
    public sh2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public xo6 e = new xo6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public th2(uh2 uh2Var, Context context) {
        this.H = uh2Var;
        this.c = context;
        v3a v3aVar = new v3a(true);
        this.h = v3aVar;
        v3aVar.a = new rh2(this);
    }

    @Override
    public final void A(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof kq6) {
            ((kq6) view).a();
        }
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        v3a v3aVar = this.h;
        ArrayList arrayList = v3aVar.e;
        ArrayList arrayList2 = v3aVar.g;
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
        v3a v3aVar = this.h;
        uh2 uh2Var = this.H;
        if (uh2Var.R != 0) {
            z = true;
        } else {
            z = false;
        }
        if (pe2.T(uh2Var.n)) {
            j = this.H.Q;
        } else {
            j = 0;
        }
        v3aVar.g(null, z, false, true, false, j, false, this.H.R, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.H.b.e(true, true);
            is3 is3Var = Utilities.g;
            sh2 sh2Var = new sh2(this, str, (byte) 0);
            this.n = sh2Var;
            is3Var.c(sh2Var, 300L);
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
        ov ovVar;
        this.r = 0;
        v3a v3aVar = this.h;
        int size = v3aVar.g.size();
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
        int size3 = v3aVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        uh2 uh2Var = this.H;
        if (uh2Var.r1 && (ovVar = uh2Var.c) != null) {
            of9 adapter = ovVar.getAdapter();
            th2 th2Var = uh2Var.e;
            if (adapter != th2Var) {
                ov ovVar2 = uh2Var.c;
                ovVar2.a2 = true;
                ovVar2.b2 = false;
                ovVar2.setAdapter(th2Var);
                uh2Var.c.setFastScrollVisible(false);
                uh2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.kg9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th2.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        wie wieVar;
        uh2 uh2Var = this.H;
        if (i != 0) {
            wieVar = ((e) uh2Var).resourceProvider;
            view = new id5(26, wieVar, this.c);
            view.setBackground(null);
        } else {
            if (uh2Var.h1 == 0) {
                z = true;
            } else {
                z = false;
            }
            kq6 kq6Var = new kq6(2, 2, null, this.c, z);
            kq6Var.K = true;
            kq6Var.setDelegate(new rh2(this));
            view = kq6Var;
        }
        return new kg9(view);
    }
}
