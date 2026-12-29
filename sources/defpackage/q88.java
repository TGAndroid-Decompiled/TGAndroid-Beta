package defpackage;

import android.app.ActivityManager;
import android.os.Build;
public abstract class q88 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = r88.d;
        boolean z = true;
        if (!aug.a("robolectric", Build.FINGERPRINT) && (((classLoader = r88.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}
