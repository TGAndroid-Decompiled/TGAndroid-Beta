package defpackage;

import android.os.Bundle;
public final class t4b extends ov1 {
    public final boolean Nd;
    public final c5b Od;

    public t4b(c5b c5bVar, Bundle bundle, boolean z) {
        super(bundle);
        this.Od = c5bVar;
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
