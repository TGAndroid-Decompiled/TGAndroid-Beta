package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class kad extends qad {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public nu5[] d;
    public nu5 e;
    public tad f;
    public nu5 g;
    public int h;

    public kad(tad tadVar, WindowInsets windowInsets) {
        super(tadVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private nu5 u(int i2, boolean z) {
        nu5 nu5Var = nu5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                nu5Var = nu5.a(nu5Var, v(i3, z));
            }
        }
        return nu5Var;
    }

    private nu5 w() {
        tad tadVar = this.f;
        if (tadVar != null) {
            return tadVar.a.i();
        }
        return nu5.e;
    }

    private nu5 x(View view) {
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
                        return nu5.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        ucc.f("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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

    public void A(nu5 nu5Var) {
        this.g = nu5Var;
    }

    @Override
    public void d(View view) {
        nu5 x = x(view);
        if (x == null) {
            x = nu5.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        kad kadVar = (kad) obj;
        if (!Objects.equals(this.g, kadVar.g) || !B(this.h, kadVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public nu5 f(int i2) {
        return u(i2, false);
    }

    @Override
    public nu5 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final nu5 k() {
        nu5 nu5Var = this.e;
        if (nu5Var == null) {
            WindowInsets windowInsets = this.c;
            nu5 b = nu5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return nu5Var;
    }

    @Override
    public tad m(int i2, int i3, int i4, int i5) {
        jad fadVar;
        tad h = tad.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            fadVar = new iad(h);
        } else if (i6 >= 30) {
            fadVar = new had(h);
        } else if (i6 >= 29) {
            fadVar = new gad(h);
        } else {
            fadVar = new fad(h);
        }
        fadVar.g(tad.e(k(), i2, i3, i4, i5));
        fadVar.e(tad.e(i(), i2, i3, i4, i5));
        return fadVar.b();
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
    public void q(nu5[] nu5VarArr) {
        this.d = nu5VarArr;
    }

    @Override
    public void r(tad tadVar) {
        this.f = tadVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public nu5 v(int i2, boolean z) {
        int i3;
        er3 e;
        int i4;
        int i5;
        int i6;
        nu5 nu5Var = nu5.e;
        int i7 = 0;
        if (i2 != 1) {
            nu5 nu5Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    tad tadVar = this.f;
                                    if (tadVar != null) {
                                        e = tadVar.a.e();
                                    } else {
                                        e = e();
                                    }
                                    if (e != null) {
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            int n = to.n(e.a);
                                            i5 = to.p(e.a);
                                            i6 = to.o(e.a);
                                            i7 = to.m(e.a);
                                            i4 = n;
                                        } else {
                                            i4 = 0;
                                            i5 = 0;
                                            i6 = 0;
                                        }
                                        return nu5.b(i4, i5, i6, i7);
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
                    nu5[] nu5VarArr = this.d;
                    if (nu5VarArr != null) {
                        nu5Var2 = nu5VarArr[obf.a(8)];
                    }
                    if (nu5Var2 != null) {
                        return nu5Var2;
                    }
                    nu5 k2 = k();
                    nu5 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return nu5.b(0, 0, 0, i8);
                    }
                    nu5 nu5Var3 = this.g;
                    if (nu5Var3 != null && !nu5Var3.equals(nu5Var) && (i3 = this.g.d) > w.d) {
                        return nu5.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                nu5 w2 = w();
                nu5 i9 = i();
                return nu5.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                nu5 k3 = k();
                tad tadVar2 = this.f;
                if (tadVar2 != null) {
                    nu5Var2 = tadVar2.a.i();
                }
                int i10 = k3.d;
                if (nu5Var2 != null) {
                    i10 = Math.min(i10, nu5Var2.d);
                }
                return nu5.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return nu5.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return nu5.b(0, k().b, 0, 0);
            }
        }
        return nu5Var;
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
        return !v(i2, false).equals(nu5.e);
    }
}
