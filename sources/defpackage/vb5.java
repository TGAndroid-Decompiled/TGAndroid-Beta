package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class vb5 implements vd, vmc {
    public final byte a;
    public final xb5 b;

    public vb5(xb5 xb5Var, byte b) {
        this.a = b;
        this.b = xb5Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        gic gicVar = (gic) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        xb5 xb5Var = this.b;
        if (!xb5Var.c.h(gicVar)) {
            int i = gicVar.d;
            if (i != 2 && gicVar.a != 17) {
                if (i == 1) {
                    xb5Var.r = !xb5Var.r;
                    xb5Var.b.h3.O(true);
                    xb5Var.a0(true);
                    return;
                } else if (i == 3) {
                    d61 d61Var = xb5Var.c;
                    xb5Var.s = true;
                    d61Var.h = true;
                    xb5Var.b.h3.O(true);
                    xb5Var.a0(true);
                    return;
                } else if (i == 4) {
                    d61 d61Var2 = xb5Var.c;
                    xb5Var.s = false;
                    d61Var2.h = false;
                    xb5Var.b.h3.O(true);
                    xb5Var.a0(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", xb5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            xb5Var.presentFragment(new gw1(bundle));
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        xb5 xb5Var = this.b;
        switch (b) {
            case 0:
                xb5Var.d0();
                return;
            default:
                xb5Var.finishFragment();
                return;
        }
    }
}
