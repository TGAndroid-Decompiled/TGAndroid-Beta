package defpackage;

import android.os.Bundle;
public final class b7b extends bw1 {
    public final boolean Vd;
    public final k7b Wd;

    public b7b(k7b k7bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Wd = k7bVar;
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
