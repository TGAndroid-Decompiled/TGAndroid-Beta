package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class h95 implements md, nic {
    public final byte a;
    public final i95 b;

    public h95(i95 i95Var, byte b) {
        this.a = b;
        this.b = i95Var;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        bec becVar = (bec) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        i95 i95Var = this.b;
        if (!i95Var.c.h(becVar)) {
            int i = becVar.d;
            if (i != 2 && becVar.a != 17) {
                if (i == 1) {
                    i95Var.r = !i95Var.r;
                    i95Var.b.g3.O(true);
                    i95Var.Z(true);
                    return;
                } else if (i == 3) {
                    s51 s51Var = i95Var.c;
                    i95Var.s = true;
                    s51Var.h = true;
                    i95Var.b.g3.O(true);
                    i95Var.Z(true);
                    return;
                } else if (i == 4) {
                    s51 s51Var2 = i95Var.c;
                    i95Var.s = false;
                    s51Var2.h = false;
                    i95Var.b.g3.O(true);
                    i95Var.Z(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", i95Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            i95Var.presentFragment(new bw1(bundle));
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        i95 i95Var = this.b;
        switch (b) {
            case 0:
                i95Var.c0();
                return;
            default:
                i95Var.finishFragment();
                return;
        }
    }
}
