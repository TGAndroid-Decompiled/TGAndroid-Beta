package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class m5b extends ProfileActivity {
    public final boolean c7;
    public final w5b d7;

    public m5b(w5b w5bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.d7 = w5bVar;
        this.c7 = z;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.c7) {
            this.d7.show();
        }
    }
}
