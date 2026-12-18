package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;
public final class au2 implements bf6 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final byte a;
    public fu2 b;

    public au2(fu2 fu2Var, byte b) {
        this.a = b;
        this.b = fu2Var;
    }

    @Override
    public final void b(ef6 ef6Var, ue6 ue6Var) {
        View view = null;
        switch (this.a) {
            case 0:
                if (ue6Var == ue6.ON_STOP) {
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
                if (ue6Var == ue6.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    du2 du2Var = this.b.r;
                    fu2 fu2Var = du2Var.d;
                    fu2Var.getWindow().getDecorView().removeCallbacks(du2Var);
                    fu2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(du2Var);
                    return;
                }
                return;
            case 2:
                fu2 fu2Var2 = this.b;
                if (fu2Var2.f == null) {
                    cu2 cu2Var = (cu2) fu2Var2.getLastNonConfigurationInstance();
                    if (cu2Var != null) {
                        fu2Var2.f = cu2Var.a;
                    }
                    if (fu2Var2.f == null) {
                        fu2Var2.f = new m2d();
                    }
                }
                fu2Var2.d.b(this);
                return;
            case 3:
                if (ue6Var == ue6.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    q68 q68Var = this.b.n;
                    OnBackInvokedDispatcher a = bu2.a((fu2) ef6Var);
                    q68Var.getClass();
                    a.getClass();
                    q68Var.e = a;
                    q68Var.b(q68Var.g);
                    return;
                }
                return;
            default:
                if (ue6Var == ue6.ON_DESTROY) {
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

    public au2() {
        this.a = (byte) 4;
    }
}
