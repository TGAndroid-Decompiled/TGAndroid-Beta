package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class fk5 extends jf9 {
    public final Context c;
    public final v3a d;
    public ek5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final gk5 x;

    public fk5(gk5 gk5Var, Context context) {
        this.x = gk5Var;
        this.c = context;
        v3a v3aVar = new v3a(true);
        this.d = v3aVar;
        v3aVar.a = new mk4(this);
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
        View view = kg9Var.a;
        if ((!(view instanceof kq6) || !this.x.Y1.contains(Long.valueOf(((kq6) view).getUserId()))) && kg9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.f;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        if (i != this.w && i != this.s) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void f() {
        this.f = 1;
        v3a v3aVar = this.d;
        int size = v3aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = v3aVar.e.size();
        if (size2 != 0) {
            int i2 = this.f;
            this.w = i2;
            this.f = size2 + 1 + i2;
        } else {
            this.w = -1;
        }
        int i3 = this.f;
        this.f = i3 + 1;
        this.r = i3;
        super.f();
    }

    @Override
    public final void t(defpackage.kg9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fk5.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        kq6 kq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    kq6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new wf9(-1, nm.M(56.0f)));
                    kq6Var = view;
                }
            } else {
                ?? id5Var = new id5(context, null);
                cke.h(aje.Sg, null, id5Var);
                id5Var.setTextColor(aje.zh);
                kq6Var = id5Var;
            }
        } else {
            kq6 kq6Var2 = new kq6(2, 2, null, this.c, false);
            kq6Var2.setCustomRightImage(2131232207);
            kq6Var2.setNameColor(aje.v0(null, aje.Wg, false));
            int v0 = aje.v0(null, aje.Ug, false);
            int v02 = aje.v0(null, aje.Yg, false);
            kq6Var2.S = true;
            kq6Var2.L = v0;
            kq6Var2.M = v02;
            kq6Var2.setDividerColor(aje.ch);
            kq6Var = kq6Var2;
        }
        return new kg9(kq6Var);
    }
}
