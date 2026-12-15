package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class k3a {
    public final j3a a;

    public k3a(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new i3a(nestedScrollView);
        } else {
            this.a = new ukf((byte) 25);
        }
    }
}
