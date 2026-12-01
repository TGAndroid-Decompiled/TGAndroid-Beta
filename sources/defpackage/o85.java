package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class o85 implements ed, qhc {
    public final byte a;
    public final p85 b;

    public o85(p85 p85Var, byte b) {
        this.a = b;
        this.b = p85Var;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        fdc fdcVar = (fdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        p85 p85Var = this.b;
        if (!p85Var.c.h(fdcVar)) {
            int i = fdcVar.d;
            if (i != 2 && fdcVar.a != 17) {
                if (i == 1) {
                    p85Var.r = !p85Var.r;
                    p85Var.b.g3.O(true);
                    p85Var.Y(true);
                    return;
                } else if (i == 3) {
                    g51 g51Var = p85Var.c;
                    p85Var.s = true;
                    g51Var.h = true;
                    p85Var.b.g3.O(true);
                    p85Var.Y(true);
                    return;
                } else if (i == 4) {
                    g51 g51Var2 = p85Var.c;
                    p85Var.s = false;
                    g51Var2.h = false;
                    p85Var.b.g3.O(true);
                    p85Var.Y(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", p85Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            p85Var.presentFragment(new ov1(bundle));
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        p85 p85Var = this.b;
        switch (b) {
            case 0:
                p85Var.b0();
                return;
            default:
                p85Var.finishFragment();
                return;
        }
    }
}
