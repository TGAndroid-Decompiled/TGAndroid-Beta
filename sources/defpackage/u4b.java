package defpackage;

import android.os.Bundle;
public final class u4b extends ov1 {
    public final boolean Nd;
    public final d5b Od;

    public u4b(d5b d5bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Od = d5bVar;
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
