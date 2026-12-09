package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;
public final class ks2 implements y86 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final byte a;
    public ps2 b;

    public ks2(ps2 ps2Var, byte b) {
        this.a = b;
        this.b = ps2Var;
    }

    @Override
    public final void b(b96 b96Var, r86 r86Var) {
        View view = null;
        switch (this.a) {
            case 0:
                if (r86Var == r86.ON_STOP) {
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
                if (r86Var == r86.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    ns2 ns2Var = this.b.r;
                    ps2 ps2Var = ns2Var.d;
                    ps2Var.getWindow().getDecorView().removeCallbacks(ns2Var);
                    ps2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(ns2Var);
                    return;
                }
                return;
            case 2:
                ps2 ps2Var2 = this.b;
                if (ps2Var2.f == null) {
                    ms2 ms2Var = (ms2) ps2Var2.getLastNonConfigurationInstance();
                    if (ms2Var != null) {
                        ps2Var2.f = ms2Var.a;
                    }
                    if (ps2Var2.f == null) {
                        ps2Var2.f = new jqc();
                    }
                }
                ps2Var2.d.b(this);
                return;
            case 3:
                if (r86Var == r86.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    oz7 oz7Var = this.b.n;
                    OnBackInvokedDispatcher a = ls2.a((ps2) b96Var);
                    oz7Var.getClass();
                    a.getClass();
                    oz7Var.e = a;
                    oz7Var.b(oz7Var.g);
                    return;
                }
                return;
            default:
                if (r86Var == r86.ON_DESTROY) {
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

    public ks2() {
        this.a = (byte) 4;
    }
}
