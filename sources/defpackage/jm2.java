package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class jm2 extends aa9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public jm2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return hm2.a().size();
            default:
                return ((r87) this.f).N.size();
        }
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                km2 km2Var = (km2) xa9Var.a;
                hm2 hm2Var = (hm2) hm2.a().get(i);
                if (i != km2Var.s) {
                    z = false;
                }
                km2Var.setDrawable(new im2(hm2Var, false));
                km2Var.b(hm2Var.equals(((lm2) callback).b), z);
                km2Var.s = i;
                return;
            default:
                r87 r87Var = (r87) callback;
                ArrayList arrayList = r87Var.N;
                s67 s67Var = (s67) arrayList.get((b() - 1) - i);
                bd2 bd2Var = (bd2) xa9Var.a;
                n67 j = r87Var.j(s67Var);
                if (j == null) {
                    z = false;
                }
                bd2Var.setInvalidatesParent(z);
                bd2Var.z3(s67Var, j, false, false, false, false);
                if (!r87Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !s67Var.m5()) {
                    r87Var.Q = bd2Var;
                    Point point = hm.q;
                    bd2Var.B3(point.x, point.y);
                    r87Var.R = s67Var.e1();
                    return;
                }
                return;
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                owb owbVar = new owb((Activity) context);
                owbVar.setLayoutParams(new ja9(hm.L(46.0f), hm.L(56.0f)));
                owbVar.setBackground(brb.f0(553648127, 1, -1));
                return new xa9(owbVar);
            default:
                r87 r87Var = (r87) this.f;
                q87 q87Var = new q87(r87Var, context, r87Var.c, (wqb) this.e);
                q87Var.setDelegate(new jh5((byte) 22));
                return new xa9(q87Var);
        }
    }

    @Override
    public final void y(xa9 xa9Var) {
        switch (this.c) {
            case 0:
                km2 km2Var = (km2) xa9Var.a;
                ((vl4) this.e).a(km2Var);
                int i = km2Var.s;
                if (i >= 0 && i < hm2.a().size()) {
                    hm2 hm2Var = (hm2) hm2.a().get(km2Var.s);
                    km2Var.setDrawable(new im2(hm2Var, false));
                    km2Var.b(hm2Var.equals(((lm2) this.f).b), false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(xa9 xa9Var) {
        switch (this.c) {
            case 0:
                ((vl4) this.e).d.remove((km2) xa9Var.a);
                return;
            default:
                return;
        }
    }
}
