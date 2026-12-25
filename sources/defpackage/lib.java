package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class lib extends ProfileActivity {
    public final boolean q7;
    public final vib r7;

    public lib(vib vibVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.r7 = vibVar;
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
