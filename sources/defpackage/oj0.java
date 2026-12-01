package defpackage;

import android.hardware.biometrics.BiometricManager;
public abstract class oj0 {
    public static int a(BiometricManager biometricManager, int i) {
        return biometricManager.canAuthenticate(i);
    }
}
