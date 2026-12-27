package defpackage;

import android.os.Bundle;
public final class ejb extends rx1 {
    public final boolean je;
    public final njb ke;

    public ejb(njb njbVar, Bundle bundle, boolean z) {
        super(bundle);
        this.ke = njbVar;
        this.je = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.je) {
            this.ke.show();
        }
    }
}
