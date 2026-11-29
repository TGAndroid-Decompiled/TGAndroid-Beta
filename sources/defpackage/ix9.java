package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class ix9 {
    public final hx9 a;

    public ix9(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new gx9(nestedScrollView);
        } else {
            this.a = new odf((byte) 25);
        }
    }
}
