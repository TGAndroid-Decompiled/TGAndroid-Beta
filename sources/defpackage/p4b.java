package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class p4b extends ProfileActivity {
    public final boolean b7;
    public final z4b c7;

    public p4b(z4b z4bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.c7 = z4bVar;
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
