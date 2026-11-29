package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class o2b extends ProfileActivity {
    public final boolean g7;
    public final y2b h7;

    public o2b(y2b y2bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.h7 = y2bVar;
        this.g7 = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.g7) {
            this.h7.show();
        }
    }
}
