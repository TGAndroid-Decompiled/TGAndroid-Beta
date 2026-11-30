package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ml2 extends xa9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public ml2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return kl2.a().size();
            default:
                return ((z87) this.f).N.size();
        }
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                nl2 nl2Var = (nl2) ub9Var.a;
                kl2 kl2Var = (kl2) kl2.a().get(i);
                if (i != nl2Var.s) {
                    z = false;
                }
                nl2Var.setDrawable(new ll2(kl2Var, false));
                nl2Var.b(kl2Var.equals(((ol2) callback).b), z);
                nl2Var.s = i;
                return;
            default:
                z87 z87Var = (z87) callback;
                ArrayList arrayList = z87Var.N;
                a77 a77Var = (a77) arrayList.get((b() - 1) - i);
                fc2 fc2Var = (fc2) ub9Var.a;
                v67 j = z87Var.j(a77Var);
                if (j == null) {
                    z = false;
                }
                fc2Var.setInvalidatesParent(z);
                fc2Var.z3(a77Var, j, false, false, false, false);
                if (!z87Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !a77Var.m5()) {
                    z87Var.Q = fc2Var;
                    Point point = hl.q;
                    fc2Var.B3(point.x, point.y);
                    z87Var.R = a77Var.e1();
                    return;
                }
                return;
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                lxb lxbVar = new lxb((Activity) context);
                lxbVar.setLayoutParams(new gb9(hl.M(46.0f), hl.M(56.0f)));
                lxbVar.setBackground(xrb.f0(553648127, 1, -1));
                return new ub9(lxbVar);
            default:
                z87 z87Var = (z87) this.f;
                y87 y87Var = new y87(z87Var, context, z87Var.c, (trb) this.e);
                y87Var.setDelegate(new sh5((byte) 22));
                return new ub9(y87Var);
        }
    }

    @Override
    public final void y(ub9 ub9Var) {
        switch (this.c) {
            case 0:
                nl2 nl2Var = (nl2) ub9Var.a;
                ((sl4) this.e).a(nl2Var);
                int i = nl2Var.s;
                if (i >= 0 && i < kl2.a().size()) {
                    kl2 kl2Var = (kl2) kl2.a().get(nl2Var.s);
                    nl2Var.setDrawable(new ll2(kl2Var, false));
                    nl2Var.b(kl2Var.equals(((ol2) this.f).b), false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(ub9 ub9Var) {
        switch (this.c) {
            case 0:
                ((sl4) this.e).d.remove((nl2) ub9Var.a);
                return;
            default:
                return;
        }
    }
}
