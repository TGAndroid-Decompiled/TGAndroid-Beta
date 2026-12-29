package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class s9b extends ProfileActivity {
    public final boolean q7;
    public final cab r7;

    public s9b(cab cabVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.r7 = cabVar;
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
