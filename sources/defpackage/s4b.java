package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class s4b extends ProfileActivity {
    public final boolean b7;
    public final c5b c7;

    public s4b(c5b c5bVar, Bundle bundle, boolean z) {
        super(bundle, null);
        this.c7 = c5bVar;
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
