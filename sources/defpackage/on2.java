package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class on2 extends jg9 {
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
                return ((cd7) this.f).N.size();
        }
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                pn2 pn2Var = (pn2) fh9Var.a;
                mn2 mn2Var = (mn2) mn2.a().get(i);
                if (i != pn2Var.s) {
                    z = false;
                }
                pn2Var.setDrawable(new nn2(mn2Var, false));
                pn2Var.b(mn2Var.equals(((qn2) callback).b), z);
                pn2Var.s = i;
                return;
            default:
                cd7 cd7Var = (cd7) callback;
                ArrayList arrayList = cd7Var.N;
                bb7 bb7Var = (bb7) arrayList.get((b() - 1) - i);
                yd2 yd2Var = (yd2) fh9Var.a;
                wa7 j = cd7Var.j(bb7Var);
                if (j == null) {
                    z = false;
                }
                yd2Var.setInvalidatesParent(z);
                yd2Var.B3(bb7Var, j, false, false, false, false);
                if (!cd7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !bb7Var.r5()) {
                    cd7Var.Q = yd2Var;
                    Point point = bm.q;
                    yd2Var.D3(point.x, point.y);
                    cd7Var.R = bb7Var.f1();
                    return;
                }
                return;
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                x3c x3cVar = new x3c((Activity) context);
                x3cVar.setLayoutParams(new rg9(bm.M(46.0f), bm.M(56.0f)));
                x3cVar.setBackground(eyb.c0(553648127, 1, -1));
                return new fh9(x3cVar);
            default:
                cd7 cd7Var = (cd7) this.f;
                bd7 bd7Var = new bd7(cd7Var, context, cd7Var.c, (ayb) this.e);
                bd7Var.setDelegate(new am5((byte) 22));
                return new fh9(bd7Var);
        }
    }

    @Override
    public final void y(fh9 fh9Var) {
        switch (this.c) {
            case 0:
                pn2 pn2Var = (pn2) fh9Var.a;
                ((po4) this.e).a(pn2Var);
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
    public final void z(fh9 fh9Var) {
        switch (this.c) {
            case 0:
                ((po4) this.e).d.remove((pn2) fh9Var.a);
                return;
            default:
                return;
        }
    }
}
