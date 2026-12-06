package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;
public final class fs2 implements r76 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final byte a;
    public ks2 b;

    public fs2(ks2 ks2Var, byte b) {
        this.a = b;
        this.b = ks2Var;
    }

    @Override
    public final void b(u76 u76Var, k76 k76Var) {
        View view = null;
        switch (this.a) {
            case 0:
                if (k76Var == k76.ON_STOP) {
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
                if (k76Var == k76.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    is2 is2Var = this.b.r;
                    ks2 ks2Var = is2Var.d;
                    ks2Var.getWindow().getDecorView().removeCallbacks(is2Var);
                    ks2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(is2Var);
                    return;
                }
                return;
            case 2:
                ks2 ks2Var2 = this.b;
                if (ks2Var2.f == null) {
                    hs2 hs2Var = (hs2) ks2Var2.getLastNonConfigurationInstance();
                    if (hs2Var != null) {
                        ks2Var2.f = hs2Var.a;
                    }
                    if (ks2Var2.f == null) {
                        ks2Var2.f = new ppc();
                    }
                }
                ks2Var2.d.b(this);
                return;
            case 3:
                if (k76Var == k76.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    jy7 jy7Var = this.b.n;
                    OnBackInvokedDispatcher a = gs2.a((ks2) u76Var);
                    jy7Var.getClass();
                    a.getClass();
                    jy7Var.e = a;
                    jy7Var.b(jy7Var.g);
                    return;
                }
                return;
            default:
                if (k76Var == k76.ON_DESTROY) {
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

    public fs2() {
        this.a = (byte) 4;
    }
}
