package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class mca {
    public final lca a;

    public mca(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new kca(nestedScrollView);
        } else {
            this.a = new ceh((byte) 26);
        }
    }
}
