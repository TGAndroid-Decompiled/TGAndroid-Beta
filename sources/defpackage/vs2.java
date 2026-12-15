package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;
public final class vs2 implements v96 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final byte a;
    public at2 b;

    public vs2(at2 at2Var, byte b) {
        this.a = b;
        this.b = at2Var;
    }

    @Override
    public final void b(y96 y96Var, o96 o96Var) {
        View view = null;
        switch (this.a) {
            case 0:
                if (o96Var == o96.ON_STOP) {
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
                if (o96Var == o96.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    ys2 ys2Var = this.b.r;
                    at2 at2Var = ys2Var.d;
                    at2Var.getWindow().getDecorView().removeCallbacks(ys2Var);
                    at2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(ys2Var);
                    return;
                }
                return;
            case 2:
                at2 at2Var2 = this.b;
                if (at2Var2.f == null) {
                    xs2 xs2Var = (xs2) at2Var2.getLastNonConfigurationInstance();
                    if (xs2Var != null) {
                        at2Var2.f = xs2Var.a;
                    }
                    if (at2Var2.f == null) {
                        at2Var2.f = new csc();
                    }
                }
                at2Var2.d.b(this);
                return;
            case 3:
                if (o96Var == o96.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    e08 e08Var = this.b.n;
                    OnBackInvokedDispatcher a = ws2.a((at2) y96Var);
                    e08Var.getClass();
                    a.getClass();
                    e08Var.e = a;
                    e08Var.b(e08Var.g);
                    return;
                }
                return;
            default:
                if (o96Var == o96.ON_DESTROY) {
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

    public vs2() {
        this.a = (byte) 4;
    }
}
