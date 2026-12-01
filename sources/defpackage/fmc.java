package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class fmc {
    public static WindowInsets a(View view, WindowInsets windowInsets) {
        int i = rmc.a;
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    public static WindowInsets b(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    public static void c(View view) {
        view.requestApplyInsets();
    }
}
