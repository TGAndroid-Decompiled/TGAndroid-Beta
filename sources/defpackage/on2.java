package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class on2 extends fg9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public on2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return mn2.a().size();
            default:
                return ((yc7) this.f).N.size();
        }
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                pn2 pn2Var = (pn2) bh9Var.a;
                mn2 mn2Var = (mn2) mn2.a().get(i);
                if (i != pn2Var.s) {
                    z = false;
                }
                pn2Var.setDrawable(new nn2(mn2Var, false));
                pn2Var.b(mn2Var.equals(((qn2) callback).b), z);
                pn2Var.s = i;
                return;
            default:
                yc7 yc7Var = (yc7) callback;
                ArrayList arrayList = yc7Var.N;
                xa7 xa7Var = (xa7) arrayList.get((b() - 1) - i);
                yd2 yd2Var = (yd2) bh9Var.a;
                sa7 j = yc7Var.j(xa7Var);
                if (j == null) {
                    z = false;
                }
                yd2Var.setInvalidatesParent(z);
                yd2Var.A3(xa7Var, j, false, false, false, false);
                if (!yc7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !xa7Var.r5()) {
                    yc7Var.Q = yd2Var;
                    Point point = bm.q;
                    yd2Var.C3(point.x, point.y);
                    yc7Var.R = xa7Var.f1();
                    return;
                }
                return;
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                o3c o3cVar = new o3c((Activity) context);
                o3cVar.setLayoutParams(new ng9(bm.M(46.0f), bm.M(56.0f)));
                o3cVar.setBackground(vxb.c0(553648127, 1, -1));
                return new bh9(o3cVar);
            default:
                yc7 yc7Var = (yc7) this.f;
                xc7 xc7Var = new xc7(yc7Var, context, yc7Var.c, (rxb) this.e);
                xc7Var.setDelegate(new xl5((byte) 22));
                return new bh9(xc7Var);
        }
    }

    @Override
    public final void y(bh9 bh9Var) {
        switch (this.c) {
            case 0:
                pn2 pn2Var = (pn2) bh9Var.a;
                ((mo4) this.e).a(pn2Var);
                int i = pn2Var.s;
                if (i >= 0 && i < mn2.a().size()) {
                    mn2 mn2Var = (mn2) mn2.a().get(pn2Var.s);
                    pn2Var.setDrawable(new nn2(mn2Var, false));
                    pn2Var.b(mn2Var.equals(((qn2) this.f).b), false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(bh9 bh9Var) {
        switch (this.c) {
            case 0:
                ((mo4) this.e).d.remove((pn2) bh9Var.a);
                return;
            default:
                return;
        }
    }
}
