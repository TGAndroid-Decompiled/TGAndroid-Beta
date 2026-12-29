package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
public abstract class h6i {
    public static void a(Window window) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            tta.u(window);
        } else if (i >= 30) {
            tta.t(window);
        } else {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
        }
    }
}
