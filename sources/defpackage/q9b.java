package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class q9b extends ProfileActivity {
    public final boolean u7;
    public final aab v7;

    public q9b(aab aabVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.v7 = aabVar;
        this.u7 = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.u7) {
            this.v7.show();
        }
    }
}
