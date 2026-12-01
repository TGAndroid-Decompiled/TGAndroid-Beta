package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class qg5 extends tb9 {
    public final Context c;
    public final m0a d;
    public og5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final rg5 x;

    public qg5(rg5 rg5Var, Context context) {
        this.x = rg5Var;
        this.c = context;
        m0a m0aVar = new m0a(true);
        this.d = m0aVar;
        m0aVar.a = new pg5(this);
    }

    @Override
    public final void A(zc9 zc9Var) {
        View view = zc9Var.a;
        if (view instanceof rm6) {
            ((rm6) view).a();
        }
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        View view = zc9Var.a;
        if ((!(view instanceof rm6) || !this.x.V1.contains(Long.valueOf(((rm6) view).getUserId()))) && zc9Var.f == 0) {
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
        m0a m0aVar = this.d;
        int size = m0aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = m0aVar.e.size();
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
    public final void t(defpackage.zc9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg5.t(zc9, int):void");
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        rm6 rm6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    rm6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new lc9(-1, gl.M(56.0f)));
                    rm6Var = view;
                }
            } else {
                ?? m85Var = new m85(context, null);
                cub.h(etb.ah, null, m85Var);
                m85Var.setTextColor(etb.Hh);
                rm6Var = m85Var;
            }
        } else {
            rm6 rm6Var2 = new rm6(this.c, 2, 2, false, null);
            rm6Var2.setCustomRightImage(2131232200);
            rm6Var2.setNameColor(etb.w0(null, etb.eh, false));
            int w0 = etb.w0(null, etb.ch, false);
            int w02 = etb.w0(null, etb.gh, false);
            rm6Var2.P = true;
            rm6Var2.I = w0;
            rm6Var2.J = w02;
            rm6Var2.setDividerColor(etb.kh);
            rm6Var = rm6Var2;
        }
        return new zc9(rm6Var);
    }
}
