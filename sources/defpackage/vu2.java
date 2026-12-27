package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;
public final class vu2 implements cg6 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final byte a;
    public av2 b;

    public vu2(av2 av2Var, byte b) {
        this.a = b;
        this.b = av2Var;
    }

    @Override
    public final void b(fg6 fg6Var, vf6 vf6Var) {
        View view = null;
        switch (this.a) {
            case 0:
                if (vf6Var == vf6.ON_STOP) {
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
                if (vf6Var == vf6.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    yu2 yu2Var = this.b.r;
                    av2 av2Var = yu2Var.d;
                    av2Var.getWindow().getDecorView().removeCallbacks(yu2Var);
                    av2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(yu2Var);
                    return;
                }
                return;
            case 2:
                av2 av2Var2 = this.b;
                if (av2Var2.f == null) {
                    xu2 xu2Var = (xu2) av2Var2.getLastNonConfigurationInstance();
                    if (xu2Var != null) {
                        av2Var2.f = xu2Var.a;
                    }
                    if (av2Var2.f == null) {
                        av2Var2.f = new coe();
                    }
                }
                av2Var2.d.b(this);
                return;
            case 3:
                if (vf6Var == vf6.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    a88 a88Var = this.b.n;
                    OnBackInvokedDispatcher a = wu2.a((av2) fg6Var);
                    a88Var.getClass();
                    a.getClass();
                    a88Var.e = a;
                    a88Var.b(a88Var.g);
                    return;
                }
                return;
            default:
                if (vf6Var == vf6.ON_DESTROY) {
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

    public vu2() {
        this.a = (byte) 4;
    }
}
