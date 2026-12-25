package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
public final class am0 {
    public final zl0 a;
    public final BiometricManager b;
    public final zq4 c;

    public am0(zl0 zl0Var) {
        BiometricManager biometricManager;
        Context context = zl0Var.a;
        this.a = zl0Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            biometricManager = xl0.b(context);
        } else {
            biometricManager = null;
        }
        this.b = biometricManager;
        this.c = i <= 29 ? new zq4(context) : null;
    }

    public final int a(int i) {
        boolean b;
        boolean b2;
        BiometricPrompt.CryptoObject b3;
        boolean b4;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 1;
        if (i2 >= 30) {
            BiometricManager biometricManager = this.b;
            if (biometricManager == null) {
                Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                return 1;
            }
            return yl0.a(biometricManager, i);
        } else if (!mfe.c(i)) {
            return -2;
        } else {
            if (i != 0) {
                zl0 zl0Var = this.a;
                Context context = zl0Var.a;
                if (ra6.a(context) != null) {
                    int i4 = 0;
                    if (mfe.b(i)) {
                        KeyguardManager a = ra6.a(context);
                        if (a == null) {
                            b4 = false;
                        } else {
                            b4 = ra6.b(a);
                        }
                        if (b4) {
                            return 0;
                        }
                        return 11;
                    } else if (i2 == 29) {
                        if ((i & 255) == 255) {
                            BiometricManager biometricManager2 = this.b;
                            if (biometricManager2 == null) {
                                Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                                return 1;
                            }
                            return xl0.a(biometricManager2);
                        }
                        Method c = xl0.c();
                        if (c != null && (b3 = n4f.b(n4f.a())) != null) {
                            try {
                                Object invoke = c.invoke(this.b, b3);
                                if (invoke instanceof Integer) {
                                    return ((Integer) invoke).intValue();
                                }
                                Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                            }
                        }
                        BiometricManager biometricManager3 = this.b;
                        if (biometricManager3 == null) {
                            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                        } else {
                            i3 = xl0.a(biometricManager3);
                        }
                        String str = Build.MODEL;
                        if (Build.VERSION.SDK_INT < 30 && str != null) {
                            for (String str2 : context.getResources().getStringArray(2130903041)) {
                                if (str.equals(str2)) {
                                    return i3;
                                }
                            }
                        }
                        if (i3 == 0) {
                            KeyguardManager a2 = ra6.a(zl0Var.a);
                            if (a2 == null) {
                                b2 = false;
                            } else {
                                b2 = ra6.b(a2);
                            }
                            if (!b2) {
                                i4 = b();
                            } else if (b() != 0) {
                                i4 = -1;
                            }
                            return i4;
                        }
                        return i3;
                    } else if (i2 == 28) {
                        if (context == null || context.getPackageManager() == null || !ja8.a(context.getPackageManager())) {
                            return 12;
                        }
                        KeyguardManager a3 = ra6.a(zl0Var.a);
                        if (a3 == null) {
                            b = false;
                        } else {
                            b = ra6.b(a3);
                        }
                        if (!b) {
                            return b();
                        }
                        if (b() == 0) {
                            return 0;
                        }
                        return -1;
                    } else {
                        return b();
                    }
                }
            }
            return 12;
        }
    }

    public final int b() {
        zq4 zq4Var = this.c;
        if (zq4Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = zq4Var.a;
        FingerprintManager c = yq4.c(context);
        if (c != null && yq4.e(c)) {
            FingerprintManager c2 = yq4.c(context);
            if (c2 != null && yq4.d(c2)) {
                return 0;
            }
            return 11;
        }
        return 12;
    }
}
