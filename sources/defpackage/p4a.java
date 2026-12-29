package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class p4a {
    public final o4a a;

    public p4a(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new n4a(nestedScrollView);
        } else {
            this.a = new wki((byte) 26);
        }
    }
}
