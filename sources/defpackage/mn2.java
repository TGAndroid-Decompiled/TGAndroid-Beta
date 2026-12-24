package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class mn2 extends gi9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public mn2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return kn2.a().size();
            default:
                return ((fe7) this.f).N.size();
        }
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                nn2 nn2Var = (nn2) cj9Var.a;
                kn2 kn2Var = (kn2) kn2.a().get(i);
                if (i != nn2Var.s) {
                    z = false;
                }
                nn2Var.setDrawable(new ln2(kn2Var, false));
                nn2Var.b(kn2Var.equals(((on2) callback).b), z);
                nn2Var.s = i;
                return;
            default:
                fe7 fe7Var = (fe7) callback;
                ArrayList arrayList = fe7Var.N;
                fc7 fc7Var = (fc7) arrayList.get((b() - 1) - i);
                yd2 yd2Var = (yd2) cj9Var.a;
                ac7 j = fe7Var.j(fc7Var);
                if (j == null) {
                    z = false;
                }
                yd2Var.setInvalidatesParent(z);
                yd2Var.K3(fc7Var, j, false, false, false);
                if (!fe7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !fc7Var.z5()) {
                    fe7Var.Q = yd2Var;
                    Point point = bm.q;
                    yd2Var.N3(point.x, point.y);
                    fe7Var.R = fc7Var.i1();
                    return;
                }
                return;
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                p6c p6cVar = new p6c((Activity) context);
                p6cVar.setLayoutParams(new oi9(bm.M(46.0f), bm.M(56.0f)));
                p6cVar.setBackground(p0c.d0(553648127, 1, -1));
                return new cj9(p6cVar);
            default:
                fe7 fe7Var = (fe7) this.f;
                ee7 ee7Var = new ee7(fe7Var, context, fe7Var.c, (k0c) this.e);
                ee7Var.setDelegate(new nm5((byte) 22));
                return new cj9(ee7Var);
        }
    }

    @Override
    public final void y(cj9 cj9Var) {
        switch (this.c) {
            case 0:
                nn2 nn2Var = (nn2) cj9Var.a;
                ((no4) this.e).a(nn2Var);
                int i = nn2Var.s;
                if (i >= 0 && i < kn2.a().size()) {
                    kn2 kn2Var = (kn2) kn2.a().get(nn2Var.s);
                    nn2Var.setDrawable(new ln2(kn2Var, false));
                    nn2Var.b(kn2Var.equals(((on2) this.f).b), false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(cj9 cj9Var) {
        switch (this.c) {
            case 0:
                ((no4) this.e).d.remove((nn2) cj9Var.a);
                return;
            default:
                return;
        }
    }
}
