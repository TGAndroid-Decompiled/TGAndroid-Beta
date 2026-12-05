package defpackage;

import android.app.ActivityManager;
import android.os.Build;
public abstract class k48 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = l48.d;
        boolean z = true;
        if (!wzd.a("robolectric", Build.FINGERPRINT) && (((classLoader = l48.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}
