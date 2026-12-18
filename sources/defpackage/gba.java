package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class gba {
    public final fba a;

    public gba(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new eba(nestedScrollView);
        } else {
            this.a = new jsf((byte) 26);
        }
    }
}
