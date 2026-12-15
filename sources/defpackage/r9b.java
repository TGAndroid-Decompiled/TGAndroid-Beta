package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class r9b extends ProfileActivity {
    public final boolean u7;
    public final bab v7;

    public r9b(bab babVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.v7 = babVar;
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
