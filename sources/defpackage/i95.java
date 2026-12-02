package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class i95 implements md, oic {
    public final byte a;
    public final j95 b;

    public i95(j95 j95Var, byte b) {
        this.a = b;
        this.b = j95Var;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        cec cecVar = (cec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        j95 j95Var = this.b;
        if (!j95Var.c.h(cecVar)) {
            int i = cecVar.d;
            if (i != 2 && cecVar.a != 17) {
                if (i == 1) {
                    j95Var.r = !j95Var.r;
                    j95Var.b.g3.O(true);
                    j95Var.Z(true);
                    return;
                } else if (i == 3) {
                    s51 s51Var = j95Var.c;
                    j95Var.s = true;
                    s51Var.h = true;
                    j95Var.b.g3.O(true);
                    j95Var.Z(true);
                    return;
                } else if (i == 4) {
                    s51 s51Var2 = j95Var.c;
                    j95Var.s = false;
                    s51Var2.h = false;
                    j95Var.b.g3.O(true);
                    j95Var.Z(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", j95Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            j95Var.presentFragment(new bw1(bundle));
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        j95 j95Var = this.b;
        switch (b) {
            case 0:
                j95Var.c0();
                return;
            default:
                j95Var.finishFragment();
                return;
        }
    }
}
