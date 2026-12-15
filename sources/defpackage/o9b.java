package defpackage;

import android.os.Bundle;
public final class o9b extends gw1 {
    public final boolean Yd;
    public final x9b Zd;

    public o9b(x9b x9bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Zd = x9bVar;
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
