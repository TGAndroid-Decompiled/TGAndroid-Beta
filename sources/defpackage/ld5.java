package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class ld5 implements re, sbf {
    public final byte a;
    public final md5 b;

    public ld5(md5 md5Var, byte b) {
        this.a = b;
        this.b = md5Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        v6f v6fVar = (v6f) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        md5 md5Var = this.b;
        if (!md5Var.c.h(v6fVar)) {
            int i = v6fVar.d;
            if (i != 2 && v6fVar.a != 17) {
                if (i == 1) {
                    md5Var.r = !md5Var.r;
                    md5Var.b.j3.O(true);
                    md5Var.h0(true);
                    return;
                } else if (i == 3) {
                    l61 l61Var = md5Var.c;
                    md5Var.s = true;
                    l61Var.h = true;
                    md5Var.b.j3.O(true);
                    md5Var.h0(true);
                    return;
                } else if (i == 4) {
                    l61 l61Var2 = md5Var.c;
                    md5Var.s = false;
                    l61Var2.h = false;
                    md5Var.b.j3.O(true);
                    md5Var.h0(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", md5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            md5Var.presentFragment(new yv1(bundle));
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        md5 md5Var = this.b;
        switch (b) {
            case 0:
                md5Var.k0();
                return;
            default:
                md5Var.finishFragment();
                return;
        }
    }
}
