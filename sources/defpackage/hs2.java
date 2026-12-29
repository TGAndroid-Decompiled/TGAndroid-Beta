package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;
public final class hs2 implements ea6 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final byte a;
    public ms2 b;

    public hs2(ms2 ms2Var, byte b) {
        this.a = b;
        this.b = ms2Var;
    }

    @Override
    public final void b(ha6 ha6Var, x96 x96Var) {
        View view = null;
        switch (this.a) {
            case 0:
                if (x96Var == x96.ON_STOP) {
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
                if (x96Var == x96.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    ks2 ks2Var = this.b.r;
                    ms2 ms2Var = ks2Var.d;
                    ms2Var.getWindow().getDecorView().removeCallbacks(ks2Var);
                    ms2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(ks2Var);
                    return;
                }
                return;
            case 2:
                ms2 ms2Var2 = this.b;
                if (ms2Var2.f == null) {
                    js2 js2Var = (js2) ms2Var2.getLastNonConfigurationInstance();
                    if (js2Var != null) {
                        ms2Var2.f = js2Var.a;
                    }
                    if (ms2Var2.f == null) {
                        ms2Var2.f = new nif();
                    }
                }
                ms2Var2.d.b(this);
                return;
            case 3:
                if (x96Var == x96.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    b28 b28Var = this.b.n;
                    OnBackInvokedDispatcher a = is2.a((ms2) ha6Var);
                    b28Var.getClass();
                    a.getClass();
                    b28Var.e = a;
                    b28Var.b(b28Var.g);
                    return;
                }
                return;
            default:
                if (x96Var == x96.ON_DESTROY) {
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

    public hs2() {
        this.a = (byte) 4;
    }
}
