package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class o3a {
    public final n3a a;

    public o3a(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new m3a(nestedScrollView);
        } else {
            this.a = new glf((byte) 25);
        }
    }
}
