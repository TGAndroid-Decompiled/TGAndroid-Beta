package defpackage;

import android.os.Bundle;
public final class a8b extends yv1 {
    public final boolean je;
    public final j8b ke;

    public a8b(j8b j8bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.ke = j8bVar;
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
