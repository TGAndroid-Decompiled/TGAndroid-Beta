package defpackage;

import android.os.Bundle;
public final class nbb extends zv1 {
    public final boolean be;
    public final wbb ce;

    public nbb(wbb wbbVar, Bundle bundle, boolean z) {
        super(bundle);
        this.ce = wbbVar;
        this.be = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.be) {
            this.ce.show();
        }
    }
}
