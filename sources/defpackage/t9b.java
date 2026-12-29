package defpackage;

import android.os.Bundle;
public final class t9b extends yv1 {
    public final boolean je;
    public final cab ke;

    public t9b(cab cabVar, Bundle bundle, boolean z) {
        super(bundle);
        this.ke = cabVar;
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
