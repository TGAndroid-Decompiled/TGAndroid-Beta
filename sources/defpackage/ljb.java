package defpackage;

import android.os.Bundle;
public final class ljb extends yx1 {
    public final boolean ie;
    public final ujb je;

    public ljb(ujb ujbVar, Bundle bundle, boolean z) {
        super(bundle);
        this.je = ujbVar;
        this.ie = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.ie) {
            this.je.show();
        }
    }
}
