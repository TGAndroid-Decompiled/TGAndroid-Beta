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
public final class ok0 {
    public final nk0 a;
    public final BiometricManager b;
    public final fl0 c;

    public ok0(nk0 nk0Var) {
        BiometricManager biometricManager;
        Context context = nk0Var.a;
        this.a = nk0Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            biometricManager = lk0.b(context);
        } else {
            biometricManager = null;
        }
        this.b = biometricManager;
        this.c = i <= 29 ? new fl0(context, (byte) 1) : null;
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
            return mk0.a(biometricManager, i);
        } else if (!q1e.c(i)) {
            return -2;
        } else {
            if (i != 0) {
                nk0 nk0Var = this.a;
                Context context = nk0Var.a;
                if (j36.a(context) != null) {
                    int i4 = 0;
                    if (q1e.b(i)) {
                        KeyguardManager a = j36.a(context);
                        if (a == null) {
                            b4 = false;
                        } else {
                            b4 = j36.b(a);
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
                            return lk0.a(biometricManager2);
                        }
                        Method c = lk0.c();
                        if (c != null && (b3 = gpe.b(gpe.a())) != null) {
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
                            i3 = lk0.a(biometricManager3);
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
                            KeyguardManager a2 = j36.a(nk0Var.a);
                            if (a2 == null) {
                                b2 = false;
                            } else {
                                b2 = j36.b(a2);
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
                        if (context == null || context.getPackageManager() == null || !h28.a(context.getPackageManager())) {
                            return 12;
                        }
                        KeyguardManager a3 = j36.a(nk0Var.a);
                        if (a3 == null) {
                            b = false;
                        } else {
                            b = j36.b(a3);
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
        fl0 fl0Var = this.c;
        if (fl0Var == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = fl0Var.a;
        FingerprintManager c = ml4.c(context);
        if (c != null && ml4.e(c)) {
            FingerprintManager c2 = ml4.c(context);
            if (c2 != null && ml4.d(c2)) {
                return 0;
            }
            return 11;
        }
        return 12;
    }
}
