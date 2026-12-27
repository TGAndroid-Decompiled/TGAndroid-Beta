package defpackage;

import android.content.Context;
public final class tt0 extends xt0 {
    public final yt0 s;

    public tt0(yt0 yt0Var, Context context) {
        super(yt0Var, context);
        this.s = yt0Var;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        hmb hmbVar = this.s.s;
        if (hmbVar != null) {
            zob zobVar = this.e;
            if (zobVar != null && zobVar.C) {
                z = true;
            } else {
                z = false;
            }
            hmbVar.e(z, true);
        }
    }
}
