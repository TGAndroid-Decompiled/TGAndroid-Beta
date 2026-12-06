package defpackage;

import android.os.Bundle;
public final class k7b extends gw1 {
    public final boolean Vd;
    public final t7b Wd;

    public k7b(t7b t7bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Wd = t7bVar;
        this.Vd = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.Vd) {
            this.Wd.show();
        }
    }
}
