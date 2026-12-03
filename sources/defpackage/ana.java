package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class ana extends jw1 {
    public final toa f;

    public ana(toa toaVar, Context context, qo5 qo5Var, Bundle bundle) {
        super(context, qo5Var, bundle);
        this.f = toaVar;
    }

    @Override
    public final void b(boolean z) {
        r7 r7Var = this.f.q0;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
    }
}
