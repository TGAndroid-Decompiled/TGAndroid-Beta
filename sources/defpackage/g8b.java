package defpackage;

import android.os.Bundle;
public final class g8b extends kw1 {
    public final boolean Vd;
    public final p8b Wd;

    public g8b(p8b p8bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Wd = p8bVar;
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
