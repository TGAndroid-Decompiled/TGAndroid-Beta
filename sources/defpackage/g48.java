package defpackage;

import android.app.ActivityManager;
import android.os.Build;
public abstract class g48 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = h48.d;
        boolean z = true;
        if (!r1h.a("robolectric", Build.FINGERPRINT) && (((classLoader = h48.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}
