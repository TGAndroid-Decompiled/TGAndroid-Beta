package defpackage;

import android.os.Bundle;
public final class n5b extends bw1 {
    public final boolean Nd;
    public final w5b Od;

    public n5b(w5b w5bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Od = w5bVar;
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
