package defpackage;

import android.app.ActivityManager;
import android.os.Build;
public abstract class a08 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = b08.d;
        boolean z = true;
        if (!gud.a("robolectric", Build.FINGERPRINT) && (((classLoader = b08.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}
