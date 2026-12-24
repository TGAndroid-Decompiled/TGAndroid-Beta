package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;
public final class ts2 implements ja6 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final byte a;
    public ys2 b;

    public ts2(ys2 ys2Var, byte b) {
        this.a = b;
        this.b = ys2Var;
    }

    @Override
    public final void b(ma6 ma6Var, ca6 ca6Var) {
        View view = null;
        switch (this.a) {
            case 0:
                if (ca6Var == ca6.ON_STOP) {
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
                if (ca6Var == ca6.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    ws2 ws2Var = this.b.r;
                    ys2 ys2Var = ws2Var.d;
                    ys2Var.getWindow().getDecorView().removeCallbacks(ws2Var);
                    ys2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(ws2Var);
                    return;
                }
                return;
            case 2:
                ys2 ys2Var2 = this.b;
                if (ys2Var2.f == null) {
                    vs2 vs2Var = (vs2) ys2Var2.getLastNonConfigurationInstance();
                    if (vs2Var != null) {
                        ys2Var2.f = vs2Var.a;
                    }
                    if (ys2Var2.f == null) {
                        ys2Var2.f = new lvc();
                    }
                }
                ys2Var2.d.b(this);
                return;
            case 3:
                if (ca6Var == ca6.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    t18 t18Var = this.b.n;
                    OnBackInvokedDispatcher a = us2.a((ys2) ma6Var);
                    t18Var.getClass();
                    a.getClass();
                    t18Var.e = a;
                    t18Var.b(t18Var.g);
                    return;
                }
                return;
            default:
                if (ca6Var == ca6.ON_DESTROY) {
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

    public ts2() {
        this.a = (byte) 4;
    }
}
