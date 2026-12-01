package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class gz9 {
    public final fz9 a;

    public gz9(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new ez9(nestedScrollView);
        } else {
            this.a = new tff((byte) 25);
        }
    }
}
