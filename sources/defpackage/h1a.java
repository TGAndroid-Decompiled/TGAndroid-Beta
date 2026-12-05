package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class h1a {
    public final g1a a;

    public h1a(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new f1a(nestedScrollView);
        } else {
            this.a = new lif((byte) 25);
        }
    }
}
