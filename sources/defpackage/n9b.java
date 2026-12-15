package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class n9b extends ProfileActivity {
    public final boolean u7;
    public final x9b v7;

    public n9b(x9b x9bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.v7 = x9bVar;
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
