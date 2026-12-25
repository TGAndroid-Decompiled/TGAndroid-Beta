package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class sh5 implements we, axc {
    public final byte a;
    public final th5 b;

    public sh5(th5 th5Var, byte b) {
        this.a = b;
        this.b = th5Var;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yrc yrcVar = (yrc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        th5 th5Var = this.b;
        if (!th5Var.c.h(yrcVar)) {
            int i = yrcVar.d;
            if (i != 2 && yrcVar.a != 17) {
                if (i == 1) {
                    th5Var.r = !th5Var.r;
                    th5Var.b.j3.O(true);
                    th5Var.g0(true);
                    return;
                } else if (i == 3) {
                    s71 s71Var = th5Var.c;
                    th5Var.s = true;
                    s71Var.h = true;
                    th5Var.b.j3.O(true);
                    th5Var.g0(true);
                    return;
                } else if (i == 4) {
                    s71 s71Var2 = th5Var.c;
                    th5Var.s = false;
                    s71Var2.h = false;
                    th5Var.b.j3.O(true);
                    th5Var.g0(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", th5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            th5Var.presentFragment(new wx1(bundle));
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        th5 th5Var = this.b;
        switch (b) {
            case 0:
                th5Var.j0();
                return;
            default:
                th5Var.finishFragment();
                return;
        }
    }
}
