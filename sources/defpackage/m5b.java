package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class m5b extends ProfileActivity {
    public final boolean b7;
    public final w5b c7;

    public m5b(w5b w5bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.c7 = w5bVar;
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
