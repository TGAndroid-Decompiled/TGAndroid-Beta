package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class uh2 extends bh9 {
    public final vh2 H;
    public final Context c;
    public final q5a h;
    public th2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public sp6 e = new sp6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public uh2(vh2 vh2Var, Context context) {
        this.H = vh2Var;
        this.c = context;
        q5a q5aVar = new q5a(true);
        this.h = q5aVar;
        q5aVar.a = new sh2(this);
    }

    @Override
    public final void A(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof fr6) {
            ((fr6) view).a();
        }
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        q5a q5aVar = this.h;
        ArrayList arrayList = q5aVar.e;
        ArrayList arrayList2 = q5aVar.g;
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
        q5a q5aVar = this.h;
        vh2 vh2Var = this.H;
        if (vh2Var.R != 0) {
            z = true;
        } else {
            z = false;
        }
        if (qe2.T(vh2Var.n)) {
            j = this.H.Q;
        } else {
            j = 0;
        }
        q5aVar.g(null, z, false, true, false, j, false, this.H.R, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.H.b.e(true, true);
            js3 js3Var = Utilities.g;
            th2 th2Var = new th2(this, str, (byte) 0);
            this.n = th2Var;
            js3Var.c(th2Var, 300L);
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
        q5a q5aVar = this.h;
        int size = q5aVar.g.size();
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
        int size3 = q5aVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        vh2 vh2Var = this.H;
        if (vh2Var.r1 && (ovVar = vh2Var.c) != null) {
            gh9 adapter = ovVar.getAdapter();
            uh2 uh2Var = vh2Var.e;
            if (adapter != uh2Var) {
                ov ovVar2 = vh2Var.c;
                ovVar2.a2 = true;
                ovVar2.b2 = false;
                ovVar2.setAdapter(uh2Var);
                vh2Var.c.setFastScrollVisible(false);
                vh2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.ci9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh2.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        ule uleVar;
        vh2 vh2Var = this.H;
        if (i != 0) {
            uleVar = ((e) vh2Var).resourceProvider;
            view = new kd5(26, uleVar, this.c);
            view.setBackground(null);
        } else {
            if (vh2Var.h1 == 0) {
                z = true;
            } else {
                z = false;
            }
            fr6 fr6Var = new fr6(2, 2, null, this.c, z);
            fr6Var.K = true;
            fr6Var.setDelegate(new sh2(this));
            view = fr6Var;
        }
        return new ci9(view);
    }
}
