package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class dj5 extends xe9 {
    public final Context c;
    public final g3a d;
    public bj5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final ej5 x;

    public dj5(ej5 ej5Var, Context context) {
        this.x = ej5Var;
        this.c = context;
        g3a g3aVar = new g3a(true);
        this.d = g3aVar;
        g3aVar.a = new cj5(this);
    }

    @Override
    public final void A(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof ip6) {
            ((ip6) view).a();
        }
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        View view = zf9Var.a;
        if ((!(view instanceof ip6) || !this.x.V1.contains(Long.valueOf(((ip6) view).getUserId()))) && zf9Var.f == 0) {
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
        g3a g3aVar = this.d;
        int size = g3aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = g3aVar.e.size();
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
    public final void t(defpackage.zf9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj5.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        ip6 ip6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    ip6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new lf9(-1, am.M(56.0f)));
                    ip6Var = view;
                }
            } else {
                ?? ab5Var = new ab5(context, null);
                hxb.h(jwb.Yg, null, ab5Var);
                ab5Var.setTextColor(jwb.Fh);
                ip6Var = ab5Var;
            }
        } else {
            ip6 ip6Var2 = new ip6(this.c, 2, 2, false, null);
            ip6Var2.setCustomRightImage(2131232202);
            ip6Var2.setNameColor(jwb.x0(null, jwb.ch, false));
            int x0 = jwb.x0(null, jwb.ah, false);
            int x02 = jwb.x0(null, jwb.eh, false);
            ip6Var2.P = true;
            ip6Var2.I = x0;
            ip6Var2.J = x02;
            ip6Var2.setDividerColor(jwb.ih);
            ip6Var = ip6Var2;
        }
        return new zf9(ip6Var);
    }
}
