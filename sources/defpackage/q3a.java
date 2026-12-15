package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class q3a {
    public final p3a a;

    public q3a(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new o3a(nestedScrollView);
        } else {
            this.a = new ilf((byte) 25);
        }
    }
}
