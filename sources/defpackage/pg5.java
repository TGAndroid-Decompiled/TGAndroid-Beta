package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class pg5 implements wd, wvc {
    public final byte a;
    public final qg5 b;

    public pg5(qg5 qg5Var, byte b) {
        this.a = b;
        this.b = qg5Var;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zqc zqcVar = (zqc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        qg5 qg5Var = this.b;
        if (!qg5Var.c.h(zqcVar)) {
            int i = zqcVar.d;
            if (i != 2 && zqcVar.a != 17) {
                if (i == 1) {
                    qg5Var.r = !qg5Var.r;
                    qg5Var.b.k3.O(true);
                    qg5Var.g0(true);
                    return;
                } else if (i == 3) {
                    u61 u61Var = qg5Var.c;
                    qg5Var.s = true;
                    u61Var.h = true;
                    qg5Var.b.k3.O(true);
                    qg5Var.g0(true);
                    return;
                } else if (i == 4) {
                    u61 u61Var2 = qg5Var.c;
                    qg5Var.s = false;
                    u61Var2.h = false;
                    qg5Var.b.k3.O(true);
                    qg5Var.g0(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", qg5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            qg5Var.presentFragment(new zw1(bundle));
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        qg5 qg5Var = this.b;
        switch (b) {
            case 0:
                qg5Var.j0();
                return;
            default:
                qg5Var.finishFragment();
                return;
        }
    }
}
