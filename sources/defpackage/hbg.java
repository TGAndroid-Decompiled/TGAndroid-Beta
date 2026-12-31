package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class hbg extends nbg {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public ut5[] d;
    public ut5 e;
    public qbg f;
    public ut5 g;
    public int h;

    public hbg(qbg qbgVar, WindowInsets windowInsets) {
        super(qbgVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private ut5 u(int i2, boolean z) {
        ut5 ut5Var = ut5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                ut5Var = ut5.a(ut5Var, v(i3, z));
            }
        }
        return ut5Var;
    }

    private ut5 w() {
        qbg qbgVar = this.f;
        if (qbgVar != null) {
            return qbgVar.a.i();
        }
        return ut5.e;
    }

    private ut5 x(View view) {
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
                        return ut5.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        w7g.c("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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

    public void A(ut5 ut5Var) {
        this.g = ut5Var;
    }

    @Override
    public void d(View view) {
        ut5 x = x(view);
        if (x == null) {
            x = ut5.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        hbg hbgVar = (hbg) obj;
        if (!Objects.equals(this.g, hbgVar.g) || !B(this.h, hbgVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public ut5 f(int i2) {
        return u(i2, false);
    }

    @Override
    public ut5 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final ut5 k() {
        ut5 ut5Var = this.e;
        if (ut5Var == null) {
            WindowInsets windowInsets = this.c;
            ut5 b = ut5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return ut5Var;
    }

    @Override
    public qbg m(int i2, int i3, int i4, int i5) {
        gbg cbgVar;
        qbg h = qbg.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            cbgVar = new fbg(h);
        } else if (i6 >= 30) {
            cbgVar = new ebg(h);
        } else if (i6 >= 29) {
            cbgVar = new dbg(h);
        } else {
            cbgVar = new cbg(h);
        }
        cbgVar.h(qbg.e(k(), i2, i3, i4, i5));
        cbgVar.f(qbg.e(i(), i2, i3, i4, i5));
        return cbgVar.b();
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
    public void q(ut5[] ut5VarArr) {
        this.d = ut5VarArr;
    }

    @Override
    public void r(qbg qbgVar) {
        this.f = qbgVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public ut5 v(int i2, boolean z) {
        int i3;
        cr3 e;
        int i4;
        int i5;
        int i6;
        ut5 ut5Var = ut5.e;
        int i7 = 0;
        if (i2 != 1) {
            ut5 ut5Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    qbg qbgVar = this.f;
                                    if (qbgVar != null) {
                                        e = qbgVar.a.e();
                                    } else {
                                        e = e();
                                    }
                                    if (e != null) {
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            int o = up.o(e.a);
                                            i5 = up.q(e.a);
                                            i6 = up.p(e.a);
                                            i7 = up.n(e.a);
                                            i4 = o;
                                        } else {
                                            i4 = 0;
                                            i5 = 0;
                                            i6 = 0;
                                        }
                                        return ut5.b(i4, i5, i6, i7);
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
                    ut5[] ut5VarArr = this.d;
                    if (ut5VarArr != null) {
                        ut5Var2 = ut5VarArr[afi.a(8)];
                    }
                    if (ut5Var2 != null) {
                        return ut5Var2;
                    }
                    ut5 k2 = k();
                    ut5 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return ut5.b(0, 0, 0, i8);
                    }
                    ut5 ut5Var3 = this.g;
                    if (ut5Var3 != null && !ut5Var3.equals(ut5Var) && (i3 = this.g.d) > w.d) {
                        return ut5.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                ut5 w2 = w();
                ut5 i9 = i();
                return ut5.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                ut5 k3 = k();
                qbg qbgVar2 = this.f;
                if (qbgVar2 != null) {
                    ut5Var2 = qbgVar2.a.i();
                }
                int i10 = k3.d;
                if (ut5Var2 != null) {
                    i10 = Math.min(i10, ut5Var2.d);
                }
                return ut5.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return ut5.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return ut5.b(0, k().b, 0, 0);
            }
        }
        return ut5Var;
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
        return !v(i2, false).equals(ut5.e);
    }
}
