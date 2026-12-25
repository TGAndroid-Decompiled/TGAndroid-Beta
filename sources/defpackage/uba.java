package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class uba {
    public final tba a;

    public uba(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new sba(nestedScrollView);
        } else {
            this.a = new ntf((byte) 26);
        }
    }
}
