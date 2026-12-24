package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class tp2 extends zo9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public tp2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return rp2.a().size();
            default:
                return ((fk7) this.f).Q.size();
        }
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                up2 up2Var = (up2) vp9Var.a;
                rp2 rp2Var = (rp2) rp2.a().get(i);
                if (i != up2Var.s) {
                    z = false;
                }
                up2Var.setDrawable(new sp2(rp2Var, false));
                up2Var.b(rp2Var.equals(((vp2) callback).b), z);
                up2Var.s = i;
                return;
            default:
                fk7 fk7Var = (fk7) callback;
                ArrayList arrayList = fk7Var.Q;
                fi7 fi7Var = (fi7) arrayList.get((b() - 1) - i);
                eg2 eg2Var = (eg2) vp9Var.a;
                ai7 j = fk7Var.j(fi7Var);
                if (j == null) {
                    z = false;
                }
                eg2Var.setInvalidatesParent(z);
                eg2Var.L3(fi7Var, j, false, false, false);
                if (!fk7Var.S.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !fi7Var.B5()) {
                    fk7Var.T = eg2Var;
                    Point point = cn.q;
                    eg2Var.O3(point.x, point.y);
                    fk7Var.U = fi7Var.i1();
                    return;
                }
                return;
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                nec necVar = new nec((Activity) context);
                necVar.setLayoutParams(new hp9(cn.M(46.0f), cn.M(56.0f)));
                necVar.setBackground(l8c.d0(553648127, 1, -1));
                return new vp9(necVar);
            default:
                fk7 fk7Var = (fk7) this.f;
                ek7 ek7Var = new ek7(fk7Var, context, fk7Var.c, (h8c) this.e);
                ek7Var.setDelegate(new ho2((byte) 23));
                return new vp9(ek7Var);
        }
    }

    @Override
    public final void y(vp9 vp9Var) {
        switch (this.c) {
            case 0:
                up2 up2Var = (up2) vp9Var.a;
                ((nt4) this.e).a(up2Var);
                int i = up2Var.s;
                if (i >= 0 && i < rp2.a().size()) {
                    rp2 rp2Var = (rp2) rp2.a().get(up2Var.s);
                    up2Var.setDrawable(new sp2(rp2Var, false));
                    up2Var.b(rp2Var.equals(((vp2) this.f).b), false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(vp9 vp9Var) {
        switch (this.c) {
            case 0:
                ((nt4) this.e).d.remove((up2) vp9Var.a);
                return;
            default:
                return;
        }
    }
}
