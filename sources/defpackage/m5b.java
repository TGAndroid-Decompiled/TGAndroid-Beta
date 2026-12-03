package defpackage;

import android.os.Bundle;
public final class m5b extends bw1 {
    public final boolean Nd;
    public final v5b Od;

    public m5b(v5b v5bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Od = v5bVar;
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
