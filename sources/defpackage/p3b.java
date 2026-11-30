package defpackage;

import android.os.Bundle;
public final class p3b extends cv1 {
    public final boolean Nd;
    public final y3b Od;

    public p3b(y3b y3bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Od = y3bVar;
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
