package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class n65 implements ed, efc {
    public final byte a;
    public final o65 b;

    public n65(o65 o65Var, byte b) {
        this.a = b;
        this.b = o65Var;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        tac tacVar = (tac) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        o65 o65Var = this.b;
        if (!o65Var.c.h(tacVar)) {
            int i = tacVar.d;
            if (i != 2 && tacVar.a != 17) {
                if (i == 1) {
                    o65Var.r = !o65Var.r;
                    o65Var.b.g3.O(true);
                    o65Var.X(true);
                    return;
                } else if (i == 3) {
                    v41 v41Var = o65Var.c;
                    o65Var.s = true;
                    v41Var.h = true;
                    o65Var.b.g3.O(true);
                    o65Var.X(true);
                    return;
                } else if (i == 4) {
                    v41 v41Var2 = o65Var.c;
                    o65Var.s = false;
                    v41Var2.h = false;
                    o65Var.b.g3.O(true);
                    o65Var.X(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", o65Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            o65Var.presentFragment(new cv1(bundle));
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        o65 o65Var = this.b;
        switch (b) {
            case 0:
                o65Var.a0();
                return;
            default:
                o65Var.finishFragment();
                return;
        }
    }
}
