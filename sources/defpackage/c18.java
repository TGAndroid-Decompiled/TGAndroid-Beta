package defpackage;

import android.content.pm.PackageManager;
public abstract class c18 {
    public static boolean a(PackageManager packageManager) {
        return packageManager.hasSystemFeature("android.hardware.fingerprint");
    }
}
