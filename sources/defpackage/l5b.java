package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class l5b extends ProfileActivity {
    public final boolean b7;
    public final v5b c7;

    public l5b(v5b v5bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.c7 = v5bVar;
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
