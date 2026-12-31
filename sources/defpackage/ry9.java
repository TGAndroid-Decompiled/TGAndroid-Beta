package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class ry9 {
    public final qy9 a;

    public ry9(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new py9(nestedScrollView);
        } else {
            this.a = new yj2((byte) 27);
        }
    }
}
