package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class ra5 implements te, wjf {
    public final byte a;
    public final sa5 b;

    public ra5(sa5 sa5Var, byte b) {
        this.a = b;
        this.b = sa5Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        aff affVar = (aff) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        sa5 sa5Var = this.b;
        if (!sa5Var.c.h(affVar)) {
            int i = affVar.d;
            if (i != 2 && affVar.a != 17) {
                if (i == 1) {
                    sa5Var.r = !sa5Var.r;
                    sa5Var.b.j3.O(true);
                    sa5Var.e0(true);
                    return;
                } else if (i == 3) {
                    z51 z51Var = sa5Var.c;
                    sa5Var.s = true;
                    z51Var.h = true;
                    sa5Var.b.j3.O(true);
                    sa5Var.e0(true);
                    return;
                } else if (i == 4) {
                    z51 z51Var2 = sa5Var.c;
                    sa5Var.s = false;
                    z51Var2.h = false;
                    sa5Var.b.j3.O(true);
                    sa5Var.e0(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", sa5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            sa5Var.presentFragment(new wu1(bundle));
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        sa5 sa5Var = this.b;
        switch (b) {
            case 0:
                sa5Var.j0();
                return;
            default:
                sa5Var.finishFragment();
                return;
        }
    }
}
