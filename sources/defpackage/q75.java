package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class q75 implements fd, lgc {
    public final byte a;
    public final r75 b;

    public q75(r75 r75Var, byte b) {
        this.a = b;
        this.b = r75Var;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        acc accVar = (acc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        r75 r75Var = this.b;
        if (!r75Var.c.h(accVar)) {
            int i = accVar.d;
            if (i != 2 && accVar.a != 17) {
                if (i == 1) {
                    r75Var.r = !r75Var.r;
                    r75Var.b.g3.O(true);
                    r75Var.Y(true);
                    return;
                } else if (i == 3) {
                    v41 v41Var = r75Var.c;
                    r75Var.s = true;
                    v41Var.h = true;
                    r75Var.b.g3.O(true);
                    r75Var.Y(true);
                    return;
                } else if (i == 4) {
                    v41 v41Var2 = r75Var.c;
                    r75Var.s = false;
                    v41Var2.h = false;
                    r75Var.b.g3.O(true);
                    r75Var.Y(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", r75Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            r75Var.presentFragment(new cv1(bundle));
        }
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        r75 r75Var = this.b;
        switch (b) {
            case 0:
                r75Var.b0();
                return;
            default:
                r75Var.finishFragment();
                return;
        }
    }
}
