package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class cn2 extends mf9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public cn2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return an2.a().size();
            default:
                return ((pc7) this.f).N.size();
        }
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                dn2 dn2Var = (dn2) ig9Var.a;
                an2 an2Var = (an2) an2.a().get(i);
                if (i != dn2Var.s) {
                    z = false;
                }
                dn2Var.setDrawable(new bn2(an2Var, false));
                dn2Var.b(an2Var.equals(((en2) callback).b), z);
                dn2Var.s = i;
                return;
            default:
                pc7 pc7Var = (pc7) callback;
                ArrayList arrayList = pc7Var.N;
                pa7 pa7Var = (pa7) arrayList.get((b() - 1) - i);
                vd2 vd2Var = (vd2) ig9Var.a;
                ka7 j = pc7Var.j(pa7Var);
                if (j == null) {
                    z = false;
                }
                vd2Var.setInvalidatesParent(z);
                vd2Var.w3(pa7Var, j, false, false, false, false);
                if (!pc7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !pa7Var.o5()) {
                    pc7Var.Q = vd2Var;
                    Point point = bm.q;
                    vd2Var.y3(point.x, point.y);
                    pc7Var.R = pa7Var.f1();
                    return;
                }
                return;
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                c2c c2cVar = new c2c((Activity) context);
                c2cVar.setLayoutParams(new uf9(bm.M(46.0f), bm.M(56.0f)));
                c2cVar.setBackground(nwb.f0(553648127, 1, -1));
                return new ig9(c2cVar);
            default:
                pc7 pc7Var = (pc7) this.f;
                oc7 oc7Var = new oc7(pc7Var, context, pc7Var.c, (iwb) this.e);
                oc7Var.setDelegate(new dl5((byte) 22));
                return new ig9(oc7Var);
        }
    }

    @Override
    public final void y(ig9 ig9Var) {
        switch (this.c) {
            case 0:
                dn2 dn2Var = (dn2) ig9Var.a;
                ((zn4) this.e).a(dn2Var);
                int i = dn2Var.s;
                if (i >= 0 && i < an2.a().size()) {
                    an2 an2Var = (an2) an2.a().get(dn2Var.s);
                    dn2Var.setDrawable(new bn2(an2Var, false));
                    dn2Var.b(an2Var.equals(((en2) this.f).b), false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(ig9 ig9Var) {
        switch (this.c) {
            case 0:
                ((zn4) this.e).d.remove((dn2) ig9Var.a);
                return;
            default:
                return;
        }
    }
}
