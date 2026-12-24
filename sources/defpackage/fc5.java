package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class fc5 implements vd, aqc {
    public final byte a;
    public final gc5 b;

    public fc5(gc5 gc5Var, byte b) {
        this.a = b;
        this.b = gc5Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ykc ykcVar = (ykc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        gc5 gc5Var = this.b;
        if (!gc5Var.c.h(ykcVar)) {
            int i = ykcVar.d;
            if (i != 2 && ykcVar.a != 17) {
                if (i == 1) {
                    gc5Var.r = !gc5Var.r;
                    gc5Var.b.g3.O(true);
                    gc5Var.Z(true);
                    return;
                } else if (i == 3) {
                    a61 a61Var = gc5Var.c;
                    gc5Var.s = true;
                    a61Var.h = true;
                    gc5Var.b.g3.O(true);
                    gc5Var.Z(true);
                    return;
                } else if (i == 4) {
                    a61 a61Var2 = gc5Var.c;
                    gc5Var.s = false;
                    a61Var2.h = false;
                    gc5Var.b.g3.O(true);
                    gc5Var.Z(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", gc5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            gc5Var.presentFragment(new zv1(bundle));
        }
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        gc5 gc5Var = this.b;
        switch (b) {
            case 0:
                gc5Var.c0();
                return;
            default:
                gc5Var.finishFragment();
                return;
        }
    }
}
