package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class o3b extends ProfileActivity {
    public final boolean b7;
    public final y3b c7;

    public o3b(y3b y3bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.c7 = y3bVar;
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
