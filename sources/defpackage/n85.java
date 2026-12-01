package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class n85 implements ed, thc {
    public final byte a;
    public final o85 b;

    public n85(o85 o85Var, byte b) {
        this.a = b;
        this.b = o85Var;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        hdc hdcVar = (hdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        o85 o85Var = this.b;
        if (!o85Var.c.h(hdcVar)) {
            int i = hdcVar.d;
            if (i != 2 && hdcVar.a != 17) {
                if (i == 1) {
                    o85Var.r = !o85Var.r;
                    o85Var.b.g3.O(true);
                    o85Var.Z(true);
                    return;
                } else if (i == 3) {
                    g51 g51Var = o85Var.c;
                    o85Var.s = true;
                    g51Var.h = true;
                    o85Var.b.g3.O(true);
                    o85Var.Z(true);
                    return;
                } else if (i == 4) {
                    g51 g51Var2 = o85Var.c;
                    o85Var.s = false;
                    g51Var2.h = false;
                    o85Var.b.g3.O(true);
                    o85Var.Z(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", o85Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            o85Var.presentFragment(new ov1(bundle));
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        o85 o85Var = this.b;
        switch (b) {
            case 0:
                o85Var.c0();
                return;
            default:
                o85Var.finishFragment();
                return;
        }
    }
}
