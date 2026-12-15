package defpackage;

import android.view.View;
import java.io.Serializable;
public final class es8 implements vd, anc {
    public final byte a;
    public final fs8 b;

    public es8(fs8 fs8Var, byte b) {
        this.a = b;
        this.b = fs8Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((kic) obj).d == 1) {
            evb evbVar = (evb) view;
            boolean z = !evbVar.e.h;
            fs8 fs8Var = this.b;
            fs8Var.n = z;
            evbVar.setChecked(z);
            fs8Var.d.h3.O(true);
            fs8Var.a0(true);
        }
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        fs8 fs8Var = this.b;
        switch (b) {
            case 0:
                fs8Var.e0();
                return;
            default:
                fs8Var.finishFragment();
                return;
        }
    }
}
