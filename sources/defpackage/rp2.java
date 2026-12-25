package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class rp2 extends zn9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public rp2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return pp2.a().size();
            default:
                return ((qj7) this.f).Q.size();
        }
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                sp2 sp2Var = (sp2) vo9Var.a;
                pp2 pp2Var = (pp2) pp2.a().get(i);
                if (i != sp2Var.s) {
                    z = false;
                }
                sp2Var.setDrawable(new qp2(pp2Var, false));
                sp2Var.b(pp2Var.equals(((tp2) callback).b), z);
                sp2Var.s = i;
                return;
            default:
                qj7 qj7Var = (qj7) callback;
                ArrayList arrayList = qj7Var.Q;
                qh7 qh7Var = (qh7) arrayList.get((b() - 1) - i);
                dg2 dg2Var = (dg2) vo9Var.a;
                lh7 j = qj7Var.j(qh7Var);
                if (j == null) {
                    z = false;
                }
                dg2Var.setInvalidatesParent(z);
                dg2Var.L3(qh7Var, j, false, false, false);
                if (!qj7Var.S.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !qh7Var.B5()) {
                    qj7Var.T = dg2Var;
                    Point point = cn.q;
                    dg2Var.O3(point.x, point.y);
                    qj7Var.U = qh7Var.i1();
                    return;
                }
                return;
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                ddc ddcVar = new ddc((Activity) context);
                ddcVar.setLayoutParams(new ho9(cn.M(46.0f), cn.M(56.0f)));
                ddcVar.setBackground(d7c.d0(553648127, 1, -1));
                return new vo9(ddcVar);
            default:
                qj7 qj7Var = (qj7) this.f;
                pj7 pj7Var = new pj7(qj7Var, context, qj7Var.c, (z6c) this.e);
                pj7Var.setDelegate(new fo2((byte) 23));
                return new vo9(pj7Var);
        }
    }

    @Override
    public final void y(vo9 vo9Var) {
        switch (this.c) {
            case 0:
                sp2 sp2Var = (sp2) vo9Var.a;
                ((lt4) this.e).a(sp2Var);
                int i = sp2Var.s;
                if (i >= 0 && i < pp2.a().size()) {
                    pp2 pp2Var = (pp2) pp2.a().get(sp2Var.s);
                    sp2Var.setDrawable(new qp2(pp2Var, false));
                    sp2Var.b(pp2Var.equals(((tp2) this.f).b), false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(vo9 vo9Var) {
        switch (this.c) {
            case 0:
                ((lt4) this.e).d.remove((sp2) vo9Var.a);
                return;
            default:
                return;
        }
    }
}
