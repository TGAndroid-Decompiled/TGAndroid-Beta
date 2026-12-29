package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class s3g extends y3g {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public ex5[] d;
    public ex5 e;
    public b4g f;
    public ex5 g;
    public int h;

    public s3g(b4g b4gVar, WindowInsets windowInsets) {
        super(b4gVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private ex5 u(int i2, boolean z) {
        ex5 ex5Var = ex5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                ex5Var = ex5.a(ex5Var, v(i3, z));
            }
        }
        return ex5Var;
    }

    private ex5 w() {
        b4g b4gVar = this.f;
        if (b4gVar != null) {
            return b4gVar.a.i();
        }
        return ex5.e;
    }

    private ex5 x(View view) {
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
                        return ex5.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        xwf.c("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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

    public void A(ex5 ex5Var) {
        this.g = ex5Var;
    }

    @Override
    public void d(View view) {
        ex5 x = x(view);
        if (x == null) {
            x = ex5.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        s3g s3gVar = (s3g) obj;
        if (!Objects.equals(this.g, s3gVar.g) || !B(this.h, s3gVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public ex5 f(int i2) {
        return u(i2, false);
    }

    @Override
    public ex5 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final ex5 k() {
        ex5 ex5Var = this.e;
        if (ex5Var == null) {
            WindowInsets windowInsets = this.c;
            ex5 b = ex5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return ex5Var;
    }

    @Override
    public b4g m(int i2, int i3, int i4, int i5) {
        r3g n3gVar;
        b4g h = b4g.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            n3gVar = new q3g(h);
        } else if (i6 >= 30) {
            n3gVar = new p3g(h);
        } else if (i6 >= 29) {
            n3gVar = new o3g(h);
        } else {
            n3gVar = new n3g(h);
        }
        n3gVar.h(b4g.e(k(), i2, i3, i4, i5));
        n3gVar.f(b4g.e(i(), i2, i3, i4, i5));
        return n3gVar.b();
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
    public void q(ex5[] ex5VarArr) {
        this.d = ex5VarArr;
    }

    @Override
    public void r(b4g b4gVar) {
        this.f = b4gVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public ex5 v(int i2, boolean z) {
        int i3;
        ss3 e;
        int i4;
        int i5;
        int i6;
        ex5 ex5Var = ex5.e;
        int i7 = 0;
        if (i2 != 1) {
            ex5 ex5Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    b4g b4gVar = this.f;
                                    if (b4gVar != null) {
                                        e = b4gVar.a.e();
                                    } else {
                                        e = e();
                                    }
                                    if (e != null) {
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            int n = sp.n(e.a);
                                            i5 = sp.p(e.a);
                                            i6 = sp.o(e.a);
                                            i7 = sp.m(e.a);
                                            i4 = n;
                                        } else {
                                            i4 = 0;
                                            i5 = 0;
                                            i6 = 0;
                                        }
                                        return ex5.b(i4, i5, i6, i7);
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
                    ex5[] ex5VarArr = this.d;
                    if (ex5VarArr != null) {
                        ex5Var2 = ex5VarArr[i6i.a(8)];
                    }
                    if (ex5Var2 != null) {
                        return ex5Var2;
                    }
                    ex5 k2 = k();
                    ex5 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return ex5.b(0, 0, 0, i8);
                    }
                    ex5 ex5Var3 = this.g;
                    if (ex5Var3 != null && !ex5Var3.equals(ex5Var) && (i3 = this.g.d) > w.d) {
                        return ex5.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                ex5 w2 = w();
                ex5 i9 = i();
                return ex5.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                ex5 k3 = k();
                b4g b4gVar2 = this.f;
                if (b4gVar2 != null) {
                    ex5Var2 = b4gVar2.a.i();
                }
                int i10 = k3.d;
                if (ex5Var2 != null) {
                    i10 = Math.min(i10, ex5Var2.d);
                }
                return ex5.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return ex5.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return ex5.b(0, k().b, 0, 0);
            }
        }
        return ex5Var;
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
        return !v(i2, false).equals(ex5.e);
    }
}
