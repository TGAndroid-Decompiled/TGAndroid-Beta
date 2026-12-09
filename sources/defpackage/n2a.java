package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class n2a {
    public final m2a a;

    public n2a(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new l2a(nestedScrollView);
        } else {
            this.a = new kjf((byte) 25);
        }
    }
}
