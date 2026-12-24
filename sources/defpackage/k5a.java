package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class k5a {
    public final j5a a;

    public k5a(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new i5a(nestedScrollView);
        } else {
            this.a = new qof((byte) 25);
        }
    }
}
