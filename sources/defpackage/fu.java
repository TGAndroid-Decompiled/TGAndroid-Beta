package defpackage;

import android.view.View;
import android.view.WindowInsets;
import org.telegram.ui.l;
public final class fu implements View.OnApplyWindowInsetsListener {
    public final byte a;

    public fu(l8a l8aVar) {
        this.a = (byte) 3;
    }

    @Override
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        switch (this.a) {
            case 0:
                return l.J(windowInsets);
            case 1:
                return iz0.c(view, windowInsets);
            case 2:
                view.setPadding(0, 0, 0, windowInsets.getSystemWindowInsetBottom());
                return windowInsets;
            default:
                return r9a.e(view, windowInsets);
        }
    }

    public fu(byte b) {
        this.a = b;
    }
}
