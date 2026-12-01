package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class fm2 extends bc9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public fm2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return dm2.a().size();
            default:
                return ((aa7) this.f).N.size();
        }
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                gm2 gm2Var = (gm2) yc9Var.a;
                dm2 dm2Var = (dm2) dm2.a().get(i);
                if (i != gm2Var.s) {
                    z = false;
                }
                gm2Var.setDrawable(new em2(dm2Var, false));
                gm2Var.b(dm2Var.equals(((hm2) callback).b), z);
                gm2Var.s = i;
                return;
            default:
                aa7 aa7Var = (aa7) callback;
                ArrayList arrayList = aa7Var.N;
                a87 a87Var = (a87) arrayList.get((b() - 1) - i);
                yc2 yc2Var = (yc2) yc9Var.a;
                v77 j = aa7Var.j(a87Var);
                if (j == null) {
                    z = false;
                }
                yc2Var.setInvalidatesParent(z);
                yc2Var.z3(a87Var, j, false, false, false, false);
                if (!aa7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !a87Var.m5()) {
                    aa7Var.Q = yc2Var;
                    Point point = gl.q;
                    yc2Var.B3(point.x, point.y);
                    aa7Var.R = a87Var.e1();
                    return;
                }
                return;
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                ryb rybVar = new ryb((Activity) context);
                rybVar.setLayoutParams(new kc9(gl.M(46.0f), gl.M(56.0f)));
                rybVar.setBackground(ctb.f0(553648127, 1, -1));
                return new yc9(rybVar);
            default:
                aa7 aa7Var = (aa7) this.f;
                z97 z97Var = new z97(aa7Var, context, aa7Var.c, (ysb) this.e);
                z97Var.setDelegate(new qi5((byte) 22));
                return new yc9(z97Var);
        }
    }

    @Override
    public final void y(yc9 yc9Var) {
        switch (this.c) {
            case 0:
                gm2 gm2Var = (gm2) yc9Var.a;
                ((qm4) this.e).a(gm2Var);
                int i = gm2Var.s;
                if (i >= 0 && i < dm2.a().size()) {
                    dm2 dm2Var = (dm2) dm2.a().get(gm2Var.s);
                    gm2Var.setDrawable(new em2(dm2Var, false));
                    gm2Var.b(dm2Var.equals(((hm2) this.f).b), false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(yc9 yc9Var) {
        switch (this.c) {
            case 0:
                ((qm4) this.e).d.remove((gm2) yc9Var.a);
                return;
            default:
                return;
        }
    }
}
