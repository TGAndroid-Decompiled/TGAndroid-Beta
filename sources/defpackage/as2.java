package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;
public final class as2 implements c76 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final byte a;
    public fs2 b;

    public as2(fs2 fs2Var, byte b) {
        this.a = b;
        this.b = fs2Var;
    }

    @Override
    public final void b(f76 f76Var, v66 v66Var) {
        View view = null;
        switch (this.a) {
            case 0:
                if (v66Var == v66.ON_STOP) {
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
                if (v66Var == v66.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    ds2 ds2Var = this.b.r;
                    fs2 fs2Var = ds2Var.d;
                    fs2Var.getWindow().getDecorView().removeCallbacks(ds2Var);
                    fs2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(ds2Var);
                    return;
                }
                return;
            case 2:
                fs2 fs2Var2 = this.b;
                if (fs2Var2.f == null) {
                    cs2 cs2Var = (cs2) fs2Var2.getLastNonConfigurationInstance();
                    if (cs2Var != null) {
                        fs2Var2.f = cs2Var.a;
                    }
                    if (fs2Var2.f == null) {
                        fs2Var2.f = new tnc();
                    }
                }
                fs2Var2.d.b(this);
                return;
            case 3:
                if (v66Var == v66.ON_CREATE && Build.VERSION.SDK_INT >= 33) {
                    tw7 tw7Var = this.b.n;
                    OnBackInvokedDispatcher a = bs2.a((fs2) f76Var);
                    tw7Var.getClass();
                    a.getClass();
                    tw7Var.e = a;
                    tw7Var.b(tw7Var.g);
                    return;
                }
                return;
            default:
                if (v66Var == v66.ON_DESTROY) {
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

    public as2() {
        this.a = (byte) 4;
    }
}
