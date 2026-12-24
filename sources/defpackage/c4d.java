package defpackage;

import android.view.View;
import android.view.WindowInsets;
public abstract class c4d {
    public static WindowInsets a(View view, WindowInsets windowInsets) {
        int i = o4d.a;
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    public static WindowInsets b(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }

    public static void c(View view) {
        view.requestApplyInsets();
    }
}
