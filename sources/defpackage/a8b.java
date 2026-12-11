package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class a8b extends ProfileActivity {
    public final boolean u7;
    public final k8b v7;

    public a8b(k8b k8bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.v7 = k8bVar;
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
