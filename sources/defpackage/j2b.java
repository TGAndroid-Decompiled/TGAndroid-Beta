package defpackage;

import android.os.Bundle;
public final class j2b extends cv1 {
    public final boolean Kd;
    public final s2b Ld;

    public j2b(s2b s2bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Ld = s2bVar;
        this.Kd = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.Kd) {
            this.Ld.show();
        }
    }
}
