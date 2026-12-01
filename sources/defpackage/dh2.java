package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class dh2 extends pb9 {
    public final eh2 E;
    public final Context c;
    public final i0a h;
    public ch2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public fl6 e = new fl6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public dh2(eh2 eh2Var, Context context) {
        this.E = eh2Var;
        this.c = context;
        i0a i0aVar = new i0a(true);
        this.h = i0aVar;
        i0aVar.a = new bh2(this);
    }

    @Override
    public final void A(vc9 vc9Var) {
        View view = vc9Var.a;
        if (view instanceof rm6) {
            ((rm6) view).a();
        }
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        if (vc9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        i0a i0aVar = this.h;
        ArrayList arrayList = i0aVar.e;
        ArrayList arrayList2 = i0aVar.g;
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
        i0a i0aVar = this.h;
        eh2 eh2Var = this.E;
        if (eh2Var.O != 0) {
            z = true;
        } else {
            z = false;
        }
        if (ae2.T(eh2Var.n)) {
            j = this.E.N;
        } else {
            j = 0;
        }
        i0aVar.g(null, z, false, true, false, j, false, this.E.O, 0);
        f();
        if (!TextUtils.isEmpty(str)) {
            this.s = true;
            this.E.b.e(true, true);
            zp3 zp3Var = Utilities.g;
            ch2 ch2Var = new ch2(this, str, (byte) 0);
            this.n = ch2Var;
            zp3Var.d(ch2Var, 300L);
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
        eu euVar;
        this.r = 0;
        i0a i0aVar = this.h;
        int size = i0aVar.g.size();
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
        int size3 = i0aVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        eh2 eh2Var = this.E;
        if (eh2Var.o1 && (euVar = eh2Var.c) != null) {
            yb9 adapter = euVar.getAdapter();
            dh2 dh2Var = eh2Var.e;
            if (adapter != dh2Var) {
                eu euVar2 = eh2Var.c;
                euVar2.X1 = true;
                euVar2.Y1 = false;
                euVar2.setAdapter(dh2Var);
                eh2Var.c.setFastScrollVisible(false);
                eh2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    @Override
    public final void t(defpackage.vc9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh2.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View view;
        vsb vsbVar;
        eh2 eh2Var = this.E;
        if (i != 0) {
            vsbVar = ((e) eh2Var).resourceProvider;
            view = new m85(26, vsbVar, this.c);
            view.setBackground(null);
        } else {
            if (eh2Var.e1 == 0) {
                z = true;
            } else {
                z = false;
            }
            rm6 rm6Var = new rm6(this.c, 2, 2, z, null);
            rm6Var.H = true;
            rm6Var.setDelegate(new bh2(this));
            view = rm6Var;
        }
        return new vc9(view);
    }
}
