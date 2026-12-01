package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;
public final class nr2 implements h66 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final byte a;
    public sr2 b;

    public nr2(sr2 sr2Var, byte b) {
        this.a = b;
        this.b = sr2Var;
    }

    @Override
    public final void b(k66 k66Var, a66 a66Var) {
        View view = null;
        switch (this.a) {
            case 0:
                if (a66Var == a66.ON_STOP) {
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
                if (a66Var == a66.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    qr2 qr2Var = this.b.r;
                    sr2 sr2Var = qr2Var.d;
                    sr2Var.getWindow().getDecorView().removeCallbacks(qr2Var);
                    sr2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(qr2Var);
                    return;
                }
                return;
            case 2:
                sr2 sr2Var2 = this.b;
                if (sr2Var2.f == null) {
                    pr2 pr2Var = (pr2) sr2Var2.getLastNonConfigurationInstance();
                    if (pr2Var != null) {
                        sr2Var2.f = pr2Var.a;
                    }
                    if (sr2Var2.f == null) {
                        sr2Var2.f = new ymc();
                    }
                }
                sr2Var2.d.b(this);
                return;
            case 3:
                if (a66Var == a66.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    dw7 dw7Var = this.b.n;
                    OnBackInvokedDispatcher a = or2.a((sr2) k66Var);
                    dw7Var.getClass();
                    a.getClass();
                    dw7Var.e = a;
                    dw7Var.b(dw7Var.g);
                    return;
                }
                return;
            default:
                if (a66Var == a66.ON_DESTROY) {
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

    public nr2() {
        this.a = (byte) 4;
    }
}
