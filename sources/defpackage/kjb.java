package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class kjb extends ProfileActivity {
    public final boolean q7;
    public final ujb r7;

    public kjb(ujb ujbVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.r7 = ujbVar;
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
