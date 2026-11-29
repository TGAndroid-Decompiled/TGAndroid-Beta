package defpackage;

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
public final class cj3 implements qe5, l99 {
    public final bl3 a;

    public cj3(bl3 bl3Var) {
        this.a = bl3Var;
    }

    @Override
    public final void a(re5 re5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(mh7.a(-j, 0L));
        bl3 bl3Var = this.a;
        vk3 vk3Var = bl3Var.E2;
        if (bl3Var.D2) {
            bl3Var.removeSelfFromStack();
        }
        vk3Var.q(bl3Var, arrayList, null, true, bl3Var.L2, bl3Var.M2, bl3Var.N2, null);
    }

    @Override
    public final void g() {
        Point point = hm.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override
    public final boolean mo22h(float f, float f2, int i, View view) {
        boolean z = view instanceof rx8;
        bl3 bl3Var = this.a;
        if (z) {
            rx8 rx8Var = (rx8) view;
            if (rx8Var.p0) {
                bl3Var.i5(rx8Var.getDialogId(), view);
                return true;
            }
        }
        hk3 hk3Var = bl3Var.D0;
        az9 az9Var = hk3Var.b0;
        return bl3Var.D4(view, i, f, hk3Var.e0);
    }

    @Override
    public final void i(float f) {
        Point point = hm.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
