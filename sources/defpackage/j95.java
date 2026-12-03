package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class j95 implements nd, oic {
    public final byte a;
    public final k95 b;

    public j95(k95 k95Var, byte b) {
        this.a = b;
        this.b = k95Var;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        cec cecVar = (cec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        k95 k95Var = this.b;
        if (!k95Var.c.h(cecVar)) {
            int i = cecVar.d;
            if (i != 2 && cecVar.a != 17) {
                if (i == 1) {
                    k95Var.r = !k95Var.r;
                    k95Var.b.g3.O(true);
                    k95Var.Z(true);
                    return;
                } else if (i == 3) {
                    t51 t51Var = k95Var.c;
                    k95Var.s = true;
                    t51Var.h = true;
                    k95Var.b.g3.O(true);
                    k95Var.Z(true);
                    return;
                } else if (i == 4) {
                    t51 t51Var2 = k95Var.c;
                    k95Var.s = false;
                    t51Var2.h = false;
                    k95Var.b.g3.O(true);
                    k95Var.Z(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", k95Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            k95Var.presentFragment(new cw1(bundle));
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        k95 k95Var = this.b;
        switch (b) {
            case 0:
                k95Var.c0();
                return;
            default:
                k95Var.finishFragment();
                return;
        }
    }
}
