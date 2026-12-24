package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class sgd extends ygd {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public hx5[] d;
    public hx5 e;
    public bhd f;
    public hx5 g;
    public int h;

    public sgd(bhd bhdVar, WindowInsets windowInsets) {
        super(bhdVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private hx5 u(int i2, boolean z) {
        hx5 hx5Var = hx5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                hx5Var = hx5.a(hx5Var, v(i3, z));
            }
        }
        return hx5Var;
    }

    private hx5 w() {
        bhd bhdVar = this.f;
        if (bhdVar != null) {
            return bhdVar.a.i();
        }
        return hx5.e;
    }

    private hx5 x(View view) {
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
                        return hx5.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        xhc.g("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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

    public void A(hx5 hx5Var) {
        this.g = hx5Var;
    }

    @Override
    public void d(View view) {
        hx5 x = x(view);
        if (x == null) {
            x = hx5.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        sgd sgdVar = (sgd) obj;
        if (!Objects.equals(this.g, sgdVar.g) || !B(this.h, sgdVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public hx5 f(int i2) {
        return u(i2, false);
    }

    @Override
    public hx5 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final hx5 k() {
        hx5 hx5Var = this.e;
        if (hx5Var == null) {
            WindowInsets windowInsets = this.c;
            hx5 b = hx5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return hx5Var;
    }

    @Override
    public bhd m(int i2, int i3, int i4, int i5) {
        rgd ngdVar;
        bhd h = bhd.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            ngdVar = new qgd(h);
        } else if (i6 >= 30) {
            ngdVar = new pgd(h);
        } else if (i6 >= 29) {
            ngdVar = new ogd(h);
        } else {
            ngdVar = new ngd(h);
        }
        ngdVar.h(bhd.e(k(), i2, i3, i4, i5));
        ngdVar.f(bhd.e(i(), i2, i3, i4, i5));
        return ngdVar.b();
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
    public void q(hx5[] hx5VarArr) {
        this.d = hx5VarArr;
    }

    @Override
    public void r(bhd bhdVar) {
        this.f = bhdVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public hx5 v(int i2, boolean z) {
        int i3;
        fs3 e;
        int i4;
        int i5;
        int i6;
        hx5 hx5Var = hx5.e;
        int i7 = 0;
        if (i2 != 1) {
            hx5 hx5Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    bhd bhdVar = this.f;
                                    if (bhdVar != null) {
                                        e = bhdVar.a.e();
                                    } else {
                                        e = e();
                                    }
                                    if (e != null) {
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            int n = gp.n(e.a);
                                            i5 = gp.p(e.a);
                                            i6 = gp.o(e.a);
                                            i7 = gp.m(e.a);
                                            i4 = n;
                                        } else {
                                            i4 = 0;
                                            i5 = 0;
                                            i6 = 0;
                                        }
                                        return hx5.b(i4, i5, i6, i7);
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
                    hx5[] hx5VarArr = this.d;
                    if (hx5VarArr != null) {
                        hx5Var2 = hx5VarArr[uhf.a(8)];
                    }
                    if (hx5Var2 != null) {
                        return hx5Var2;
                    }
                    hx5 k2 = k();
                    hx5 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return hx5.b(0, 0, 0, i8);
                    }
                    hx5 hx5Var3 = this.g;
                    if (hx5Var3 != null && !hx5Var3.equals(hx5Var) && (i3 = this.g.d) > w.d) {
                        return hx5.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                hx5 w2 = w();
                hx5 i9 = i();
                return hx5.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                hx5 k3 = k();
                bhd bhdVar2 = this.f;
                if (bhdVar2 != null) {
                    hx5Var2 = bhdVar2.a.i();
                }
                int i10 = k3.d;
                if (hx5Var2 != null) {
                    i10 = Math.min(i10, hx5Var2.d);
                }
                return hx5.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return hx5.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return hx5.b(0, k().b, 0, 0);
            }
        }
        return hx5Var;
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
        return !v(i2, false).equals(hx5.e);
    }
}
