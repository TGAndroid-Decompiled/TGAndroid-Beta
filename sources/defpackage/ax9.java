package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class ax9 {
    public final zw9 a;

    public ax9(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new yw9(nestedScrollView);
        } else {
            this.a = new cdf((byte) 25);
        }
    }
}
