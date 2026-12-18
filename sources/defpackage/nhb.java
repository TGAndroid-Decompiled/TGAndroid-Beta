package defpackage;

import android.os.Bundle;
public final class nhb extends zw1 {
    public final boolean ce;
    public final whb de;

    public nhb(whb whbVar, Bundle bundle, boolean z) {
        super(bundle);
        this.de = whbVar;
        this.ce = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.ce) {
            this.de.show();
        }
    }
}
