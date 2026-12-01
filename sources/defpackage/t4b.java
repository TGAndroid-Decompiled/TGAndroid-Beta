package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class t4b extends ProfileActivity {
    public final boolean b7;
    public final d5b c7;

    public t4b(d5b d5bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.c7 = d5bVar;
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
