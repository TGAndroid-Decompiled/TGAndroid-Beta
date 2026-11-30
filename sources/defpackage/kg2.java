package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class kg2 extends qa9 {
    public final lg2 E;
    public final Context c;
    public final jz9 h;
    public jg2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ik6 e = new ik6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public kg2(lg2 lg2Var, Context context) {
        this.E = lg2Var;
        this.c = context;
        jz9 jz9Var = new jz9(true);
        this.h = jz9Var;
        jz9Var.a = new ig2(this);
    }

    @Override
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof ul6) {
            ((ul6) view).a();
        }
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        jz9 jz9Var = this.h;
        ArrayList arrayList = jz9Var.e;
        ArrayList arrayList2 = jz9Var.g;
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
        jz9 jz9Var = this.h;
        lg2 lg2Var = this.E;
        if (lg2Var.O != 0) {
            z = true;
        } else {
            z = false;
        }
        if (gd2.T(lg2Var.n)) {
            j = this.E.N;
        } else {
            j = 0;
        }
        jz9Var.g(null, z, false, true, false, j, false, this.E.O, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.E.b.e(true, true);
            gp3 gp3Var = Utilities.g;
            jg2 jg2Var = new jg2(this, str, (byte) 0);
            this.n = jg2Var;
            gp3Var.d(jg2Var, 300L);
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
        fu fuVar;
        this.r = 0;
        jz9 jz9Var = this.h;
        int size = jz9Var.g.size();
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
        int size3 = jz9Var.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        lg2 lg2Var = this.E;
        if (lg2Var.o1 && (fuVar = lg2Var.c) != null) {
            xa9 adapter = fuVar.getAdapter();
            kg2 kg2Var = lg2Var.e;
            if (adapter != kg2Var) {
                fu fuVar2 = lg2Var.c;
                fuVar2.X1 = true;
                fuVar2.Y1 = false;
                fuVar2.setAdapter(kg2Var);
                lg2Var.c.setFastScrollVisible(false);
                lg2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.ub9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg2.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        trb trbVar;
        lg2 lg2Var = this.E;
        if (i != 0) {
            trbVar = ((e) lg2Var).resourceProvider;
            view = new p75(26, trbVar, this.c);
            view.setBackground(null);
        } else {
            if (lg2Var.e1 == 0) {
                z = true;
            } else {
                z = false;
            }
            ul6 ul6Var = new ul6(this.c, 2, 2, z, null);
            ul6Var.H = true;
            ul6Var.setDelegate(new ig2(this));
            view = ul6Var;
        }
        return new ub9(view);
    }
}
