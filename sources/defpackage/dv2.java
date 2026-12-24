package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;
public final class dv2 implements kg6 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final byte a;
    public iv2 b;

    public dv2(iv2 iv2Var, byte b) {
        this.a = b;
        this.b = iv2Var;
    }

    @Override
    public final void b(ng6 ng6Var, dg6 dg6Var) {
        View view = null;
        switch (this.a) {
            case 0:
                if (dg6Var == dg6.ON_STOP) {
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
                if (dg6Var == dg6.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    gv2 gv2Var = this.b.r;
                    iv2 iv2Var = gv2Var.d;
                    iv2Var.getWindow().getDecorView().removeCallbacks(gv2Var);
                    iv2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(gv2Var);
                    return;
                }
                return;
            case 2:
                iv2 iv2Var2 = this.b;
                if (iv2Var2.f == null) {
                    fv2 fv2Var = (fv2) iv2Var2.getLastNonConfigurationInstance();
                    if (fv2Var != null) {
                        iv2Var2.f = fv2Var.a;
                    }
                    if (iv2Var2.f == null) {
                        iv2Var2.f = new w4d();
                    }
                }
                iv2Var2.d.b(this);
                return;
            case 3:
                if (dg6Var == dg6.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    f88 f88Var = this.b.n;
                    OnBackInvokedDispatcher a = ev2.a((iv2) ng6Var);
                    f88Var.getClass();
                    a.getClass();
                    f88Var.e = a;
                    f88Var.b(f88Var.g);
                    return;
                }
                return;
            default:
                if (dg6Var == dg6.ON_DESTROY) {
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

    public dv2() {
        this.a = (byte) 4;
    }
}
