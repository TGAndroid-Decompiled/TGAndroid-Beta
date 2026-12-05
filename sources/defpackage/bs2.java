package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;
public final class bs2 implements m76 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final byte a;
    public gs2 b;

    public bs2(gs2 gs2Var, byte b) {
        this.a = b;
        this.b = gs2Var;
    }

    @Override
    public final void b(p76 p76Var, f76 f76Var) {
        View view = null;
        switch (this.a) {
            case 0:
                if (f76Var == f76.ON_STOP) {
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
                if (f76Var == f76.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    es2 es2Var = this.b.r;
                    gs2 gs2Var = es2Var.d;
                    gs2Var.getWindow().getDecorView().removeCallbacks(es2Var);
                    gs2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(es2Var);
                    return;
                }
                return;
            case 2:
                gs2 gs2Var2 = this.b;
                if (gs2Var2.f == null) {
                    ds2 ds2Var = (ds2) gs2Var2.getLastNonConfigurationInstance();
                    if (ds2Var != null) {
                        gs2Var2.f = ds2Var.a;
                    }
                    if (gs2Var2.f == null) {
                        gs2Var2.f = new ipc();
                    }
                }
                gs2Var2.d.b(this);
                return;
            case 3:
                if (f76Var == f76.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    cy7 cy7Var = this.b.n;
                    OnBackInvokedDispatcher a = cs2.a((gs2) p76Var);
                    cy7Var.getClass();
                    a.getClass();
                    cy7Var.e = a;
                    cy7Var.b(cy7Var.g);
                    return;
                }
                return;
            default:
                if (f76Var == f76.ON_DESTROY) {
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

    public bs2() {
        this.a = (byte) 4;
    }
}
