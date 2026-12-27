package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
public abstract class kbh {
    public static void a(Window window) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            y2b.u(window);
        } else if (i >= 30) {
            y2b.t(window);
        } else {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
        }
    }
}
