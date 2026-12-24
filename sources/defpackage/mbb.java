package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class mbb extends ProfileActivity {
    public final boolean i7;
    public final wbb j7;

    public mbb(wbb wbbVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.j7 = wbbVar;
        this.i7 = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.i7) {
            this.j7.show();
        }
    }
}
