package defpackage;

import androidx.core.widget.NestedScrollView;
public abstract class qx7 {
    public static void a(NestedScrollView nestedScrollView, float f) {
        try {
            nestedScrollView.setFrameContentVelocity(f);
        } catch (LinkageError unused) {
        }
    }
}
