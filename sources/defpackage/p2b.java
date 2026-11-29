package defpackage;

import android.os.Bundle;
public final class p2b extends zv1 {
    public final boolean Md;
    public final y2b Nd;

    public p2b(y2b y2bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Nd = y2bVar;
        this.Md = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.Md) {
            this.Nd.show();
        }
    }
}
