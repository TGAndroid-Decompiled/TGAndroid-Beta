package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class s1a {
    public final r1a a;

    public s1a(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new q1a(nestedScrollView);
        } else {
            this.a = new rif((byte) 25);
        }
    }
}
