package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class a0a {
    public final zz9 a;

    public a0a(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new yz9(nestedScrollView);
        } else {
            this.a = new xgf((byte) 25);
        }
    }
}
