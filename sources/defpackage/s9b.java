package defpackage;

import android.os.Bundle;
public final class s9b extends gw1 {
    public final boolean Yd;
    public final bab Zd;

    public s9b(bab babVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Zd = babVar;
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
