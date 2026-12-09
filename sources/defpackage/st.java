package defpackage;

import android.view.View;
import android.view.WindowInsets;
import org.telegram.ui.o;
public final class st implements View.OnApplyWindowInsetsListener {
    public final byte a;

    public st(a8a a8aVar) {
        this.a = (byte) 3;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                return o.J(windowInsets);
            case 1:
                return bz0.c(view, windowInsets);
            case 2:
                view.setPadding(0, 0, 0, windowInsets.getSystemWindowInsetBottom());
                return windowInsets;
            default:
                return i9a.e(view, windowInsets);
        }
    }

    public st(byte b) {
        this.a = b;
    }
}
