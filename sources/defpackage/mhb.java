package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class mhb extends ProfileActivity {
    public final boolean x7;
    public final whb y7;

    public mhb(whb whbVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.y7 = whbVar;
        this.x7 = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.x7) {
            this.y7.show();
        }
    }
}
