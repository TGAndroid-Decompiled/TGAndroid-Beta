package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class uca {
    public final tca a;

    public uca(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new sca(nestedScrollView);
        } else {
            this.a = new wuf((byte) 26);
        }
    }
}
