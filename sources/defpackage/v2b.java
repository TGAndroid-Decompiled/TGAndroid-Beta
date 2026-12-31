package defpackage;

import android.os.Bundle;
public final class v2b extends wu1 {
    public final boolean je;
    public final e3b ke;

    public v2b(e3b e3bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.ke = e3bVar;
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
