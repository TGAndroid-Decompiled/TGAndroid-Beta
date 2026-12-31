package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;
public final class rq2 implements t66 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final byte a;
    public wq2 b;

    public rq2(wq2 wq2Var, byte b) {
        this.a = b;
        this.b = wq2Var;
    }

    @Override
    public final void b(w66 w66Var, m66 m66Var) {
        View view = null;
        switch (this.a) {
            case 0:
                if (m66Var == m66.ON_STOP) {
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
                if (m66Var == m66.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    uq2 uq2Var = this.b.r;
                    wq2 wq2Var = uq2Var.d;
                    wq2Var.getWindow().getDecorView().removeCallbacks(uq2Var);
                    wq2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(uq2Var);
                    return;
                }
                return;
            case 2:
                wq2 wq2Var2 = this.b;
                if (wq2Var2.f == null) {
                    tq2 tq2Var = (tq2) wq2Var2.getLastNonConfigurationInstance();
                    if (tq2Var != null) {
                        wq2Var2.f = tq2Var.a;
                    }
                    if (wq2Var2.f == null) {
                        wq2Var2.f = new rqf();
                    }
                }
                wq2Var2.d.b(this);
                return;
            case 3:
                if (m66Var == m66.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    tx7 tx7Var = this.b.n;
                    OnBackInvokedDispatcher a = sq2.a((wq2) w66Var);
                    tx7Var.getClass();
                    a.getClass();
                    tx7Var.e = a;
                    tx7Var.b(tx7Var.g);
                    return;
                }
                return;
            default:
                if (m66Var == m66.ON_DESTROY) {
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

    public rq2() {
        this.a = (byte) 4;
    }
}
