package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class jz9 {
    public final iz9 a;

    public jz9(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new hz9(nestedScrollView);
        } else {
            this.a = new wff((byte) 25);
        }
    }
}
