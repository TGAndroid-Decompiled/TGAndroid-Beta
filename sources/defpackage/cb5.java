package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class cb5 implements vd, elc {
    public final byte a;
    public final db5 b;

    public cb5(db5 db5Var, byte b) {
        this.a = b;
        this.b = db5Var;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        sgc sgcVar = (sgc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        db5 db5Var = this.b;
        if (!db5Var.c.h(sgcVar)) {
            int i = sgcVar.d;
            if (i != 2 && sgcVar.a != 17) {
                if (i == 1) {
                    db5Var.r = !db5Var.r;
                    db5Var.b.h3.O(true);
                    db5Var.Z(true);
                    return;
                } else if (i == 3) {
                    d61 d61Var = db5Var.c;
                    db5Var.s = true;
                    d61Var.h = true;
                    db5Var.b.h3.O(true);
                    db5Var.Z(true);
                    return;
                } else if (i == 4) {
                    d61 d61Var2 = db5Var.c;
                    db5Var.s = false;
                    d61Var2.h = false;
                    db5Var.b.h3.O(true);
                    db5Var.Z(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", db5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            db5Var.presentFragment(new kw1(bundle));
        }
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        db5 db5Var = this.b;
        switch (b) {
            case 0:
                db5Var.c0();
                return;
            default:
                db5Var.finishFragment();
                return;
        }
    }
}
