package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class i75 implements fe, pfc {
    public final byte a;
    public final j75 b;

    public i75(j75 j75Var, byte b) {
        this.a = b;
        this.b = j75Var;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ebc ebcVar = (ebc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        j75 j75Var = this.b;
        if (!j75Var.c.h(ebcVar)) {
            int i = ebcVar.d;
            if (i != 2 && ebcVar.a != 17) {
                if (i == 1) {
                    j75Var.r = !j75Var.r;
                    j75Var.b.g3.O(true);
                    j75Var.Z(true);
                    return;
                } else if (i == 3) {
                    u51 u51Var = j75Var.c;
                    j75Var.s = true;
                    u51Var.h = true;
                    j75Var.b.g3.O(true);
                    j75Var.Z(true);
                    return;
                } else if (i == 4) {
                    u51 u51Var2 = j75Var.c;
                    j75Var.s = false;
                    u51Var2.h = false;
                    j75Var.b.g3.O(true);
                    j75Var.Z(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", j75Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            j75Var.presentFragment(new zv1(bundle));
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        j75 j75Var = this.b;
        switch (b) {
            case 0:
                j75Var.c0();
                return;
            default:
                j75Var.finishFragment();
                return;
        }
    }
}
