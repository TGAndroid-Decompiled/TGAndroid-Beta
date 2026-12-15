package defpackage;

import android.os.Build;
import androidx.core.widget.NestedScrollView;
public final class n3a {
    public final m3a a;

    public n3a(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.a = new l3a(nestedScrollView);
        } else {
            this.a = new elf((byte) 25);
        }
    }
}
