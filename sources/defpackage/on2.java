package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class on2 extends ig9 {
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
                return ((bd7) this.f).N.size();
        }
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                pn2 pn2Var = (pn2) eh9Var.a;
                mn2 mn2Var = (mn2) mn2.a().get(i);
                if (i != pn2Var.s) {
                    z = false;
                }
                pn2Var.setDrawable(new nn2(mn2Var, false));
                pn2Var.b(mn2Var.equals(((qn2) callback).b), z);
                pn2Var.s = i;
                return;
            default:
                bd7 bd7Var = (bd7) callback;
                ArrayList arrayList = bd7Var.N;
                ab7 ab7Var = (ab7) arrayList.get((b() - 1) - i);
                yd2 yd2Var = (yd2) eh9Var.a;
                va7 j = bd7Var.j(ab7Var);
                if (j == null) {
                    z = false;
                }
                yd2Var.setInvalidatesParent(z);
                yd2Var.B3(ab7Var, j, false, false, false, false);
                if (!bd7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !ab7Var.r5()) {
                    bd7Var.Q = yd2Var;
                    Point point = bm.q;
                    yd2Var.D3(point.x, point.y);
                    bd7Var.R = ab7Var.f1();
                    return;
                }
                return;
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                v3c v3cVar = new v3c((Activity) context);
                v3cVar.setLayoutParams(new qg9(bm.M(46.0f), bm.M(56.0f)));
                v3cVar.setBackground(cyb.c0(553648127, 1, -1));
                return new eh9(v3cVar);
            default:
                bd7 bd7Var = (bd7) this.f;
                ad7 ad7Var = new ad7(bd7Var, context, bd7Var.c, (yxb) this.e);
                ad7Var.setDelegate(new zl5((byte) 22));
                return new eh9(ad7Var);
        }
    }

    @Override
    public final void y(eh9 eh9Var) {
        switch (this.c) {
            case 0:
                pn2 pn2Var = (pn2) eh9Var.a;
                ((oo4) this.e).a(pn2Var);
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
    public final void z(eh9 eh9Var) {
        switch (this.c) {
            case 0:
                ((oo4) this.e).d.remove((pn2) eh9Var.a);
                return;
            default:
                return;
        }
    }
}
