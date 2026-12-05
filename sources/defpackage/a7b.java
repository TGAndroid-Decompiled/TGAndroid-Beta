package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class a7b extends ProfileActivity {
    public final boolean c7;
    public final k7b d7;

    public a7b(k7b k7bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.d7 = k7bVar;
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
