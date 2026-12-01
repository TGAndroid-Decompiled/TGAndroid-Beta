package defpackage;

import android.app.ActivityManager;
import android.os.Build;
public abstract class l28 {
    public static final boolean a;

    static {
        ClassLoader classLoader;
        char[] cArr = m28.d;
        boolean z = true;
        if (!gxd.a("robolectric", Build.FINGERPRINT) && (((classLoader = m28.class.getClassLoader()) == null || (classLoader.getResource("androidx/test/espresso/Espresso.class") == null && classLoader.getResource("org/junit/runner/Runner.class") == null && classLoader.getResource("androidx/test/platform/app/InstrumentationRegistry.class") == null)) && !ActivityManager.isRunningInTestHarness())) {
            z = false;
        }
        a = z;
    }
}
