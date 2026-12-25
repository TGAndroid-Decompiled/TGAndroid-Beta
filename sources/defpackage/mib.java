package defpackage;

import android.os.Bundle;
public final class mib extends wx1 {
    public final boolean ie;
    public final vib je;

    public mib(vib vibVar, Bundle bundle, boolean z) {
        super(bundle);
        this.je = vibVar;
        this.ie = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.ie) {
            this.je.show();
        }
    }
}
