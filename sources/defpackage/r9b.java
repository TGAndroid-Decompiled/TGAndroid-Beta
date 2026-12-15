package defpackage;

import android.os.Bundle;
public final class r9b extends gw1 {
    public final boolean Yd;
    public final aab Zd;

    public r9b(aab aabVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Zd = aabVar;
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
