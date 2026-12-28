package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class u2a {
    public final t2a a;

    public u2a(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new s2a(nestedScrollView);
        } else {
            this.a = new chi((byte) 26);
        }
    }
}
