package defpackage;

import android.os.Bundle;
public final class n5b extends cw1 {
    public final boolean Qd;
    public final w5b Rd;

    public n5b(w5b w5bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Rd = w5bVar;
        this.Qd = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.Qd) {
            this.Rd.show();
        }
    }
}
