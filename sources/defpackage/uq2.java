package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;
public final class uq2 implements k56 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final byte a;
    public zq2 b;

    public uq2(zq2 zq2Var, byte b) {
        this.a = b;
        this.b = zq2Var;
    }

    @Override
    public final void b(n56 n56Var, d56 d56Var) {
        View view = null;
        switch (this.a) {
            case 0:
                if (d56Var == d56.ON_STOP) {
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
                if (d56Var == d56.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    xq2 xq2Var = this.b.r;
                    zq2 zq2Var = xq2Var.d;
                    zq2Var.getWindow().getDecorView().removeCallbacks(xq2Var);
                    zq2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(xq2Var);
                    return;
                }
                return;
            case 2:
                zq2 zq2Var2 = this.b;
                if (zq2Var2.f == null) {
                    wq2 wq2Var = (wq2) zq2Var2.getLastNonConfigurationInstance();
                    if (wq2Var != null) {
                        zq2Var2.f = wq2Var.a;
                    }
                    if (zq2Var2.f == null) {
                        zq2Var2.f = new qlc();
                    }
                }
                zq2Var2.d.b(this);
                return;
            case 3:
                if (d56Var == d56.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    yu7 yu7Var = this.b.n;
                    OnBackInvokedDispatcher a = vq2.a((zq2) n56Var);
                    yu7Var.getClass();
                    a.getClass();
                    yu7Var.e = a;
                    yu7Var.b(yu7Var.g);
                    return;
                }
                return;
            default:
                if (d56Var == d56.ON_DESTROY) {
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

    public uq2() {
        this.a = (byte) 4;
    }
}
