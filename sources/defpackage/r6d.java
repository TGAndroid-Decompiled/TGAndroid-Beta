package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class r6d extends x6d {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public os5[] d;
    public os5 e;
    public a7d f;
    public os5 g;
    public int h;

    public r6d(a7d a7dVar, WindowInsets windowInsets) {
        super(a7dVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private os5 u(int i2, boolean z) {
        os5 os5Var = os5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                os5Var = os5.a(os5Var, v(i3, z));
            }
        }
        return os5Var;
    }

    private os5 w() {
        a7d a7dVar = this.f;
        if (a7dVar != null) {
            return a7dVar.a.i();
        }
        return os5.e;
    }

    private os5 x(View view) {
        if (Build.VERSION.SDK_INT < 30) {
            if (!i) {
                z();
            }
            Method method = j;
            if (method != null && k != null && l != null) {
                try {
                    Object invoke = method.invoke(view, null);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) l.get(m.get(invoke));
                    if (rect != null) {
                        return os5.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        fhc.f("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        return null;
    }

    private static void z() {
        try {
            j = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            k = cls;
            l = cls.getDeclaredField("mVisibleInsets");
            m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            l.setAccessible(true);
            m.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        i = true;
    }

    public void A(os5 os5Var) {
        this.g = os5Var;
    }

    @Override
    public void d(View view) {
        os5 x = x(view);
        if (x == null) {
            x = os5.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        r6d r6dVar = (r6d) obj;
        if (!Objects.equals(this.g, r6dVar.g) || !B(this.h, r6dVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public os5 f(int i2) {
        return u(i2, false);
    }

    @Override
    public os5 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final os5 k() {
        os5 os5Var = this.e;
        if (os5Var == null) {
            WindowInsets windowInsets = this.c;
            os5 b = os5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return os5Var;
    }

    @Override
    public a7d m(int i2, int i3, int i4, int i5) {
        q6d m6dVar;
        a7d h = a7d.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            m6dVar = new p6d(h);
        } else if (i6 >= 30) {
            m6dVar = new o6d(h);
        } else if (i6 >= 29) {
            m6dVar = new n6d(h);
        } else {
            m6dVar = new m6d(h);
        }
        m6dVar.g(a7d.e(k(), i2, i3, i4, i5));
        m6dVar.e(a7d.e(i(), i2, i3, i4, i5));
        return m6dVar.b();
    }

    @Override
    public boolean o() {
        return this.c.isRound();
    }

    @Override
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void q(os5[] os5VarArr) {
        this.d = os5VarArr;
    }

    @Override
    public void r(a7d a7dVar) {
        this.f = a7dVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public os5 v(int i2, boolean z) {
        int i3;
        pp3 e;
        int i4;
        int i5;
        int i6;
        os5 os5Var = os5.e;
        int i7 = 0;
        if (i2 != 1) {
            os5 os5Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    a7d a7dVar = this.f;
                                    if (a7dVar != null) {
                                        e = a7dVar.a.e();
                                    } else {
                                        e = e();
                                    }
                                    if (e != null) {
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            int n = go.n(e.a);
                                            i5 = go.p(e.a);
                                            i6 = go.o(e.a);
                                            i7 = go.m(e.a);
                                            i4 = n;
                                        } else {
                                            i4 = 0;
                                            i5 = 0;
                                            i6 = 0;
                                        }
                                        return os5.b(i4, i5, i6, i7);
                                    }
                                }
                            } else {
                                return l();
                            }
                        } else {
                            return h();
                        }
                    } else {
                        return j();
                    }
                } else {
                    os5[] os5VarArr = this.d;
                    if (os5VarArr != null) {
                        os5Var2 = os5VarArr[t7f.a(8)];
                    }
                    if (os5Var2 != null) {
                        return os5Var2;
                    }
                    os5 k2 = k();
                    os5 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return os5.b(0, 0, 0, i8);
                    }
                    os5 os5Var3 = this.g;
                    if (os5Var3 != null && !os5Var3.equals(os5Var) && (i3 = this.g.d) > w.d) {
                        return os5.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                os5 w2 = w();
                os5 i9 = i();
                return os5.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                os5 k3 = k();
                a7d a7dVar2 = this.f;
                if (a7dVar2 != null) {
                    os5Var2 = a7dVar2.a.i();
                }
                int i10 = k3.d;
                if (os5Var2 != null) {
                    i10 = Math.min(i10, os5Var2.d);
                }
                return os5.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return os5.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return os5.b(0, k().b, 0, 0);
            }
        }
        return os5Var;
    }

    public boolean y(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !v(i2, false).equals(os5.e);
    }
}
