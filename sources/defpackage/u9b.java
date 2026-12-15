package defpackage;

import android.os.Bundle;
public final class u9b extends gw1 {
    public final boolean Yd;
    public final dab Zd;

    public u9b(dab dabVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Zd = dabVar;
        this.Yd = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.Yd) {
            this.Zd.show();
        }
    }
}
