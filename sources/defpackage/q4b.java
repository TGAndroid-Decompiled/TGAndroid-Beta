package defpackage;

import android.os.Bundle;
public final class q4b extends ov1 {
    public final boolean Nd;
    public final z4b Od;

    public q4b(z4b z4bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Od = z4bVar;
        this.Nd = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.Nd) {
            this.Od.show();
        }
    }
}
