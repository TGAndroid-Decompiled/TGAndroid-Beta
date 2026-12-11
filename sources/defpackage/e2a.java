package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class e2a {
    public final d2a a;

    public e2a(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new c2a(nestedScrollView);
        } else {
            this.a = new cjf((byte) 25);
        }
    }
}
