package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class t9b extends ProfileActivity {
    public final boolean u7;
    public final dab v7;

    public t9b(dab dabVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.v7 = dabVar;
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
