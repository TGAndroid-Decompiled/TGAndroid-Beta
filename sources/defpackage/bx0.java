package defpackage;

import android.view.View;
import android.view.WindowInsets;
import org.telegram.ui.SecretMediaViewer;
public final class bx0 implements View.OnApplyWindowInsetsListener {
    public final byte a;
    public final Object b;

    public bx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((ux0) obj).r(view, windowInsets);
            case 1:
                return ((ky0) obj).S(windowInsets);
            default:
                return ((SecretMediaViewer) obj).f(windowInsets);
        }
    }
}
