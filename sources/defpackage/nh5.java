package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class nh5 implements ve, ohe {
    public final byte a;
    public final oh5 b;

    public nh5(oh5 oh5Var, byte b) {
        this.a = b;
        this.b = oh5Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        lce lceVar = (lce) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        oh5 oh5Var = this.b;
        if (!oh5Var.c.h(lceVar)) {
            int i = lceVar.d;
            if (i != 2 && lceVar.a != 17) {
                if (i == 1) {
                    oh5Var.r = !oh5Var.r;
                    oh5Var.b.j3.O(true);
                    oh5Var.h0(true);
                    return;
                } else if (i == 3) {
                    o71 o71Var = oh5Var.c;
                    oh5Var.s = true;
                    o71Var.h = true;
                    oh5Var.b.j3.O(true);
                    oh5Var.h0(true);
                    return;
                } else if (i == 4) {
                    o71 o71Var2 = oh5Var.c;
                    oh5Var.s = false;
                    o71Var2.h = false;
                    oh5Var.b.j3.O(true);
                    oh5Var.h0(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", oh5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            oh5Var.presentFragment(new rx1(bundle));
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        oh5 oh5Var = this.b;
        switch (b) {
            case 0:
                oh5Var.k0();
                return;
            default:
                oh5Var.finishFragment();
                return;
        }
    }
}
