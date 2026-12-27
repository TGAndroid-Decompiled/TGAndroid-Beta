package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class djb extends ProfileActivity {
    public final boolean q7;
    public final njb r7;

    public djb(njb njbVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.r7 = njbVar;
        this.q7 = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.q7) {
            this.r7.show();
        }
    }
}
