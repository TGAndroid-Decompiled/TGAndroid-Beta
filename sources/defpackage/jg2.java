package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class jg2 extends k99 {
    public final kg2 E;
    public final Context c;
    public final cy9 h;
    public ig2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ej6 e = new ej6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public jg2(kg2 kg2Var, Context context) {
        this.E = kg2Var;
        this.c = context;
        cy9 cy9Var = new cy9(true);
        this.h = cy9Var;
        cy9Var.a = new hg2(this);
    }

    @Override
    public final void A(na9 na9Var) {
        View view = na9Var.a;
        if (view instanceof qk6) {
            ((qk6) view).a();
        }
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        cy9 cy9Var = this.h;
        ArrayList arrayList = cy9Var.e;
        ArrayList arrayList2 = cy9Var.g;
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
        cy9 cy9Var = this.h;
        kg2 kg2Var = this.E;
        if (kg2Var.O != 0) {
            z = true;
        } else {
            z = false;
        }
        if (fd2.T(kg2Var.n)) {
            j = this.E.N;
        } else {
            j = 0;
        }
        cy9Var.g(null, z, false, true, false, j, false, this.E.O, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.E.b.e(true, true);
            dp3 dp3Var = Utilities.g;
            ig2 ig2Var = new ig2(this, str, (byte) 0);
            this.n = ig2Var;
            dp3Var.d(ig2Var, 300L);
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
        cy9 cy9Var = this.h;
        int size = cy9Var.g.size();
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
        int size3 = cy9Var.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        kg2 kg2Var = this.E;
        if (kg2Var.o1 && (fuVar = kg2Var.c) != null) {
            r99 adapter = fuVar.getAdapter();
            jg2 jg2Var = kg2Var.e;
            if (adapter != jg2Var) {
                fu fuVar2 = kg2Var.c;
                fuVar2.X1 = true;
                fuVar2.Y1 = false;
                fuVar2.setAdapter(jg2Var);
                kg2Var.c.setFastScrollVisible(false);
                kg2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.na9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg2.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        kqb kqbVar;
        kg2 kg2Var = this.E;
        if (i != 0) {
            kqbVar = ((e) kg2Var).resourceProvider;
            view = new m65(26, kqbVar, this.c);
            view.setBackground(null);
        } else {
            if (kg2Var.e1 == 0) {
                z = true;
            } else {
                z = false;
            }
            qk6 qk6Var = new qk6(this.c, 2, 2, z, null);
            qk6Var.H = true;
            qk6Var.setDelegate(new hg2(this));
            view = qk6Var;
        }
        return new na9(view);
    }
}
