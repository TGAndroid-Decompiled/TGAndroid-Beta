package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class tb5 implements vd, omc {
    public final byte a;
    public final vb5 b;

    public tb5(vb5 vb5Var, byte b) {
        this.a = b;
        this.b = vb5Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zhc zhcVar = (zhc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        vb5 vb5Var = this.b;
        if (!vb5Var.c.h(zhcVar)) {
            int i = zhcVar.d;
            if (i != 2 && zhcVar.a != 17) {
                if (i == 1) {
                    vb5Var.r = !vb5Var.r;
                    vb5Var.b.h3.O(true);
                    vb5Var.a0(true);
                    return;
                } else if (i == 3) {
                    d61 d61Var = vb5Var.c;
                    vb5Var.s = true;
                    d61Var.h = true;
                    vb5Var.b.h3.O(true);
                    vb5Var.a0(true);
                    return;
                } else if (i == 4) {
                    d61 d61Var2 = vb5Var.c;
                    vb5Var.s = false;
                    d61Var2.h = false;
                    vb5Var.b.h3.O(true);
                    vb5Var.a0(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", vb5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            vb5Var.presentFragment(new gw1(bundle));
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        vb5 vb5Var = this.b;
        switch (b) {
            case 0:
                vb5Var.d0();
                return;
            default:
                vb5Var.finishFragment();
                return;
        }
    }
}
