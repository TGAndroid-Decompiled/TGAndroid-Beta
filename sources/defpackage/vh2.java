package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class vh2 extends be9 {
    public final wh2 E;
    public final Context c;
    public final u2a h;
    public uh2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public qm6 e = new qm6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public vh2(wh2 wh2Var, Context context) {
        this.E = wh2Var;
        this.c = context;
        u2a u2aVar = new u2a(true);
        this.h = u2aVar;
        u2aVar.a = new th2(this);
    }

    @Override
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof co6) {
            ((co6) view).a();
        }
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        u2a u2aVar = this.h;
        ArrayList arrayList = u2aVar.e;
        ArrayList arrayList2 = u2aVar.g;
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
        u2a u2aVar = this.h;
        wh2 wh2Var = this.E;
        if (wh2Var.O != 0) {
            z = true;
        } else {
            z = false;
        }
        if (se2.T(wh2Var.n)) {
            j = this.E.N;
        } else {
            j = 0;
        }
        u2aVar.g(null, z, false, true, false, j, false, this.E.O, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.E.b.e(true, true);
            ar3 ar3Var = Utilities.g;
            uh2 uh2Var = new uh2(this, str, (byte) 0);
            this.n = uh2Var;
            ar3Var.c(uh2Var, 300L);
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
        xu xuVar;
        this.r = 0;
        u2a u2aVar = this.h;
        int size = u2aVar.g.size();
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
        int size3 = u2aVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        wh2 wh2Var = this.E;
        if (wh2Var.o1 && (xuVar = wh2Var.c) != null) {
            ie9 adapter = xuVar.getAdapter();
            vh2 vh2Var = wh2Var.e;
            if (adapter != vh2Var) {
                xu xuVar2 = wh2Var.c;
                xuVar2.X1 = true;
                xuVar2.Y1 = false;
                xuVar2.setAdapter(vh2Var);
                wh2Var.c.setFastScrollVisible(false);
                wh2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.ef9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh2.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        nvb nvbVar;
        wh2 wh2Var = this.E;
        if (i != 0) {
            nvbVar = ((e) wh2Var).resourceProvider;
            view = new w95(26, nvbVar, this.c);
            view.setBackground(null);
        } else {
            if (wh2Var.e1 == 0) {
                z = true;
            } else {
                z = false;
            }
            co6 co6Var = new co6(this.c, 2, 2, z, null);
            co6Var.H = true;
            co6Var.setDelegate(new th2(this));
            view = co6Var;
        }
        return new ef9(view);
    }
}
