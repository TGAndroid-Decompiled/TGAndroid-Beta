package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class k5d extends q5d {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public gs5[] d;
    public gs5 e;
    public t5d f;
    public gs5 g;
    public int h;

    public k5d(t5d t5dVar, WindowInsets windowInsets) {
        super(t5dVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private gs5 u(int i2, boolean z) {
        gs5 gs5Var = gs5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                gs5Var = gs5.a(gs5Var, v(i3, z));
            }
        }
        return gs5Var;
    }

    private gs5 w() {
        t5d t5dVar = this.f;
        if (t5dVar != null) {
            return t5dVar.a.i();
        }
        return gs5.e;
    }

    private gs5 x(View view) {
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
                        return gs5.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        xjc.f("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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

    public void A(gs5 gs5Var) {
        this.g = gs5Var;
    }

    @Override
    public void d(View view) {
        gs5 x = x(view);
        if (x == null) {
            x = gs5.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        k5d k5dVar = (k5d) obj;
        if (!Objects.equals(this.g, k5dVar.g) || !B(this.h, k5dVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public gs5 f(int i2) {
        return u(i2, false);
    }

    @Override
    public gs5 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final gs5 k() {
        gs5 gs5Var = this.e;
        if (gs5Var == null) {
            WindowInsets windowInsets = this.c;
            gs5 b = gs5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return gs5Var;
    }

    @Override
    public t5d m(int i2, int i3, int i4, int i5) {
        j5d f5dVar;
        t5d h = t5d.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            f5dVar = new i5d(h);
        } else if (i6 >= 30) {
            f5dVar = new h5d(h);
        } else if (i6 >= 29) {
            f5dVar = new g5d(h);
        } else {
            f5dVar = new f5d(h);
        }
        f5dVar.g(t5d.e(k(), i2, i3, i4, i5));
        f5dVar.e(t5d.e(i(), i2, i3, i4, i5));
        return f5dVar.b();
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
    public void q(gs5[] gs5VarArr) {
        this.d = gs5VarArr;
    }

    @Override
    public void r(t5d t5dVar) {
        this.f = t5dVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public gs5 v(int i2, boolean z) {
        int i3;
        jq3 e;
        int i4;
        int i5;
        int i6;
        gs5 gs5Var = gs5.e;
        int i7 = 0;
        if (i2 != 1) {
            gs5 gs5Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    t5d t5dVar = this.f;
                                    if (t5dVar != null) {
                                        e = t5dVar.a.e();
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
                                        return gs5.b(i4, i5, i6, i7);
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
                    gs5[] gs5VarArr = this.d;
                    if (gs5VarArr != null) {
                        gs5Var2 = gs5VarArr[l6f.a(8)];
                    }
                    if (gs5Var2 != null) {
                        return gs5Var2;
                    }
                    gs5 k2 = k();
                    gs5 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return gs5.b(0, 0, 0, i8);
                    }
                    gs5 gs5Var3 = this.g;
                    if (gs5Var3 != null && !gs5Var3.equals(gs5Var) && (i3 = this.g.d) > w.d) {
                        return gs5.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                gs5 w2 = w();
                gs5 i9 = i();
                return gs5.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                gs5 k3 = k();
                t5d t5dVar2 = this.f;
                if (t5dVar2 != null) {
                    gs5Var2 = t5dVar2.a.i();
                }
                int i10 = k3.d;
                if (gs5Var2 != null) {
                    i10 = Math.min(i10, gs5Var2.d);
                }
                return gs5.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return gs5.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return gs5.b(0, k().b, 0, 0);
            }
        }
        return gs5Var;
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
        return !v(i2, false).equals(gs5.e);
    }
}
