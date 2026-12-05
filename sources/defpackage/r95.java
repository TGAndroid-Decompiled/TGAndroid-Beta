package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class r95 implements nd, dkc {
    public final byte a;
    public final s95 b;

    public r95(s95 s95Var, byte b) {
        this.a = b;
        this.b = s95Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        rfc rfcVar = (rfc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        s95 s95Var = this.b;
        if (!s95Var.c.h(rfcVar)) {
            int i = rfcVar.d;
            if (i != 2 && rfcVar.a != 17) {
                if (i == 1) {
                    s95Var.r = !s95Var.r;
                    s95Var.b.g3.O(true);
                    s95Var.Z(true);
                    return;
                } else if (i == 3) {
                    t51 t51Var = s95Var.c;
                    s95Var.s = true;
                    t51Var.h = true;
                    s95Var.b.g3.O(true);
                    s95Var.Z(true);
                    return;
                } else if (i == 4) {
                    t51 t51Var2 = s95Var.c;
                    s95Var.s = false;
                    t51Var2.h = false;
                    s95Var.b.g3.O(true);
                    s95Var.Z(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", s95Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            s95Var.presentFragment(new bw1(bundle));
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        s95 s95Var = this.b;
        switch (b) {
            case 0:
                s95Var.c0();
                return;
            default:
                s95Var.finishFragment();
                return;
        }
    }
}
