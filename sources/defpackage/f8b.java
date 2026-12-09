package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class f8b extends ProfileActivity {
    public final boolean u7;
    public final p8b v7;

    public f8b(p8b p8bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.v7 = p8bVar;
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
