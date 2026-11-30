package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class hy9 {
    public final gy9 a;

    public hy9(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new fy9(nestedScrollView);
        } else {
            this.a = new uef((byte) 25);
        }
    }
}
