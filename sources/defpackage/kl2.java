package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class kl2 extends vb9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public kl2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return il2.a().size();
            default:
                return ((w97) this.f).Q.size();
        }
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                ll2 ll2Var = (ll2) rc9Var.a;
                il2 il2Var = (il2) il2.a().get(i);
                if (i != ll2Var.s) {
                    z = false;
                }
                ll2Var.setDrawable(new jl2(il2Var, false));
                ll2Var.b(il2Var.equals(((ml2) callback).b), z);
                ll2Var.s = i;
                return;
            default:
                w97 w97Var = (w97) callback;
                ArrayList arrayList = w97Var.Q;
                z77 z77Var = (z77) arrayList.get((b() - 1) - i);
                hc2 hc2Var = (hc2) rc9Var.a;
                u77 j = w97Var.j(z77Var);
                if (j == null) {
                    z = false;
                }
                hc2Var.setInvalidatesParent(z);
                hc2Var.O3(z77Var, j, false, false, false);
                if (!w97Var.S.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !z77Var.D5()) {
                    w97Var.T = hc2Var;
                    Point point = pm.q;
                    hc2Var.R3(point.x, point.y);
                    w97Var.U = z77Var.j1();
                    return;
                }
                return;
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                o0f o0fVar = new o0f((Activity) context);
                o0fVar.setLayoutParams(new dc9(pm.M(46.0f), pm.M(56.0f)));
                o0fVar.setBackground(ave.d0(553648127, 1, -1));
                return new rc9(o0fVar);
            default:
                w97 w97Var = (w97) this.f;
                v97 v97Var = new v97(w97Var, context, w97Var.c, (wue) this.e);
                v97Var.setDelegate(new qci((byte) 23));
                return new rc9(v97Var);
        }
    }

    @Override
    public final void y(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                ll2 ll2Var = (ll2) rc9Var.a;
                ((xm4) this.e).a(ll2Var);
                int i = ll2Var.s;
                if (i >= 0 && i < il2.a().size()) {
                    il2 il2Var = (il2) il2.a().get(ll2Var.s);
                    ll2Var.setDrawable(new jl2(il2Var, false));
                    ll2Var.b(il2Var.equals(((ml2) this.f).b), false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                ((xm4) this.e).d.remove((ll2) rc9Var.a);
                return;
            default:
                return;
        }
    }
}
