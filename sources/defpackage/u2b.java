package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class u2b extends ProfileActivity {
    public final boolean q7;
    public final e3b r7;

    public u2b(e3b e3bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.r7 = e3bVar;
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
