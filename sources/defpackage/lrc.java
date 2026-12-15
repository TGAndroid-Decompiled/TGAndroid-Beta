package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class lrc {
    public static WindowInsets a(View view, WindowInsets windowInsets) {
        int i = xrc.a;
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    public static WindowInsets b(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    public static void c(View view) {
        view.requestApplyInsets();
    }
}
