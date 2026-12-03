package defpackage;

import android.view.View;
import android.view.WindowInsets;
import org.telegram.ui.o;
public final class gt implements View.OnApplyWindowInsetsListener {
    public final byte a;

    public gt(n5a n5aVar) {
        this.a = (byte) 3;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                return o.J(windowInsets);
            case 1:
                return ry0.c(view, windowInsets);
            case 2:
                view.setPadding(0, 0, 0, windowInsets.getSystemWindowInsetBottom());
                return windowInsets;
            default:
                return u6a.e(view, windowInsets);
        }
    }

    public gt(byte b) {
        this.a = b;
    }
}
