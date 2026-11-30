package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class i2b extends ProfileActivity {
    public final boolean b7;
    public final s2b c7;

    public i2b(s2b s2bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.c7 = s2bVar;
        this.b7 = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.b7) {
            this.c7.show();
        }
    }
}
