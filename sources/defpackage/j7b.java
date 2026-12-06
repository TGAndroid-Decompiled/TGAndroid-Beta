package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class j7b extends ProfileActivity {
    public final boolean u7;
    public final t7b v7;

    public j7b(t7b t7bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.v7 = t7bVar;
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
