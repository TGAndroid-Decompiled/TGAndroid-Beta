package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class jd5 implements re, b8f {
    public final byte a;
    public final kd5 b;

    public jd5(kd5 kd5Var, byte b) {
        this.a = b;
        this.b = kd5Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        d3f d3fVar = (d3f) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        kd5 kd5Var = this.b;
        if (!kd5Var.c.h(d3fVar)) {
            int i = d3fVar.d;
            if (i != 2 && d3fVar.a != 17) {
                if (i == 1) {
                    kd5Var.r = !kd5Var.r;
                    kd5Var.b.j3.O(true);
                    kd5Var.h0(true);
                    return;
                } else if (i == 3) {
                    k61 k61Var = kd5Var.c;
                    kd5Var.s = true;
                    k61Var.h = true;
                    kd5Var.b.j3.O(true);
                    kd5Var.h0(true);
                    return;
                } else if (i == 4) {
                    k61 k61Var2 = kd5Var.c;
                    kd5Var.s = false;
                    k61Var2.h = false;
                    kd5Var.b.j3.O(true);
                    kd5Var.h0(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", kd5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            kd5Var.presentFragment(new yv1(bundle));
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        kd5 kd5Var = this.b;
        switch (b) {
            case 0:
                kd5Var.k0();
                return;
            default:
                kd5Var.finishFragment();
                return;
        }
    }
}
