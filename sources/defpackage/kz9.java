package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class kz9 {
    public final jz9 a;

    public kz9(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new iz9(nestedScrollView);
        } else {
            this.a = new xff((byte) 25);
        }
    }
}
