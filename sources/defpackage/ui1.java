package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ui1 extends xe9 {
    public final Activity c;
    public final ewb d;
    public final int e;
    public final wi1 f;

    public ui1(wi1 wi1Var, Activity activity, ewb ewbVar, int i) {
        this.f = wi1Var;
        this.c = activity;
        this.d = ewbVar;
        this.e = i;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override
    public final int b() {
        bi7 bi7Var = li7.s1(this.e).H3;
        if (bi7Var == null) {
            return 0;
        }
        return bi7Var.c.size();
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        vi1 vi1Var = (vi1) zf9Var.a;
        hxb.h(jwb.d6, this.d, vi1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        vi1Var.s = z;
        vi1Var.w.f(z, true);
        vi1Var.invalidate();
        bi7 bi7Var = li7.s1(this.e).H3;
        if (bi7Var != null) {
            ArrayList arrayList = bi7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                vi1Var.a((ai7) arrayList.get(i));
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        return new zf9(new vi1(this.f, this.c));
    }
}
