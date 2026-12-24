package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class iqd extends oqd {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public b36[] d;
    public b36 e;
    public rqd f;
    public b36 g;
    public int h;

    public iqd(rqd rqdVar, WindowInsets windowInsets) {
        super(rqdVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private b36 u(int i2, boolean z) {
        b36 b36Var = b36.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                b36Var = b36.a(b36Var, v(i3, z));
            }
        }
        return b36Var;
    }

    private b36 w() {
        rqd rqdVar = this.f;
        if (rqdVar != null) {
            return rqdVar.a.i();
        }
        return b36.e;
    }

    private b36 x(View view) {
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
                        return b36.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        yid.d("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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

    public void A(b36 b36Var) {
        this.g = b36Var;
    }

    @Override
    public void d(View view) {
        b36 x = x(view);
        if (x == null) {
            x = b36.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        iqd iqdVar = (iqd) obj;
        if (!Objects.equals(this.g, iqdVar.g) || !B(this.h, iqdVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public b36 f(int i2) {
        return u(i2, false);
    }

    @Override
    public b36 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final b36 k() {
        b36 b36Var = this.e;
        if (b36Var == null) {
            WindowInsets windowInsets = this.c;
            b36 b = b36.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return b36Var;
    }

    @Override
    public rqd m(int i2, int i3, int i4, int i5) {
        hqd dqdVar;
        rqd h = rqd.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            dqdVar = new gqd(h);
        } else if (i6 >= 30) {
            dqdVar = new fqd(h);
        } else if (i6 >= 29) {
            dqdVar = new eqd(h);
        } else {
            dqdVar = new dqd(h);
        }
        dqdVar.h(rqd.e(k(), i2, i3, i4, i5));
        dqdVar.f(rqd.e(i(), i2, i3, i4, i5));
        return dqdVar.b();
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
    public void q(b36[] b36VarArr) {
        this.d = b36VarArr;
    }

    @Override
    public void r(rqd rqdVar) {
        this.f = rqdVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public b36 v(int i2, boolean z) {
        int i3;
        yv3 e;
        int i4;
        int i5;
        int i6;
        b36 b36Var = b36.e;
        int i7 = 0;
        if (i2 != 1) {
            b36 b36Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    rqd rqdVar = this.f;
                                    if (rqdVar != null) {
                                        e = rqdVar.a.e();
                                    } else {
                                        e = e();
                                    }
                                    if (e != null) {
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            int n = hq.n(e.a);
                                            i5 = hq.p(e.a);
                                            i6 = hq.o(e.a);
                                            i7 = hq.m(e.a);
                                            i4 = n;
                                        } else {
                                            i4 = 0;
                                            i5 = 0;
                                            i6 = 0;
                                        }
                                        return b36.b(i4, i5, i6, i7);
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
                    b36[] b36VarArr = this.d;
                    if (b36VarArr != null) {
                        b36Var2 = b36VarArr[asf.a(8)];
                    }
                    if (b36Var2 != null) {
                        return b36Var2;
                    }
                    b36 k2 = k();
                    b36 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return b36.b(0, 0, 0, i8);
                    }
                    b36 b36Var3 = this.g;
                    if (b36Var3 != null && !b36Var3.equals(b36Var) && (i3 = this.g.d) > w.d) {
                        return b36.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                b36 w2 = w();
                b36 i9 = i();
                return b36.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                b36 k3 = k();
                rqd rqdVar2 = this.f;
                if (rqdVar2 != null) {
                    b36Var2 = rqdVar2.a.i();
                }
                int i10 = k3.d;
                if (b36Var2 != null) {
                    i10 = Math.min(i10, b36Var2.d);
                }
                return b36.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return b36.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return b36.b(0, k().b, 0, 0);
            }
        }
        return b36Var;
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
        return !v(i2, false).equals(b36.e);
    }
}
