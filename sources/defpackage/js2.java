package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;
public final class js2 implements w86 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final byte a;
    public os2 b;

    public js2(os2 os2Var, byte b) {
        this.a = b;
        this.b = os2Var;
    }

    @Override
    public final void b(z86 z86Var, p86 p86Var) {
        View view = null;
        switch (this.a) {
            case 0:
                if (p86Var == p86.ON_STOP) {
                    Window window = this.b.getWindow();
                    if (window != null) {
                        view = window.peekDecorView();
                    }
                    if (view != null) {
                        view.cancelPendingInputEvents();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (p86Var == p86.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    ms2 ms2Var = this.b.r;
                    os2 os2Var = ms2Var.d;
                    os2Var.getWindow().getDecorView().removeCallbacks(ms2Var);
                    os2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(ms2Var);
                    return;
                }
                return;
            case 2:
                os2 os2Var2 = this.b;
                if (os2Var2.f == null) {
                    ls2 ls2Var = (ls2) os2Var2.getLastNonConfigurationInstance();
                    if (ls2Var != null) {
                        os2Var2.f = ls2Var.a;
                    }
                    if (os2Var2.f == null) {
                        os2Var2.f = new zpc();
                    }
                }
                os2Var2.d.b(this);
                return;
            case 3:
                if (p86Var == p86.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    bz7 bz7Var = this.b.n;
                    OnBackInvokedDispatcher a = ks2.a((os2) z86Var);
                    bz7Var.getClass();
                    a.getClass();
                    bz7Var.e = a;
                    bz7Var.b(bz7Var.g);
                    return;
                }
                return;
            default:
                if (p86Var == p86.ON_DESTROY) {
                    if (c == 0) {
                        try {
                            c = (byte) 2;
                            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                            e = declaredField;
                            declaredField.setAccessible(true);
                            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                            f = declaredField2;
                            declaredField2.setAccessible(true);
                            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                            d = declaredField3;
                            declaredField3.setAccessible(true);
                            c = (byte) 1;
                        } catch (NoSuchFieldException unused) {
                        }
                    }
                    if (c == 1) {
                        InputMethodManager inputMethodManager = (InputMethodManager) this.b.getSystemService("input_method");
                        try {
                            Object obj = d.get(inputMethodManager);
                            if (obj != null) {
                                synchronized (obj) {
                                    try {
                                        try {
                                            View view2 = (View) e.get(inputMethodManager);
                                            if (view2 != null) {
                                                if (!view2.isAttachedToWindow()) {
                                                    try {
                                                        f.set(inputMethodManager, null);
                                                        inputMethodManager.isActive();
                                                    } catch (IllegalAccessException unused2) {
                                                    }
                                                }
                                            }
                                        } catch (IllegalAccessException unused3) {
                                        }
                                    } catch (ClassCastException unused4) {
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (IllegalAccessException unused5) {
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    public js2() {
        this.a = (byte) 4;
    }
}
