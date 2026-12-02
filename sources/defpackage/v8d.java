package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class v8d extends b9d {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public fu5[] d;
    public fu5 e;
    public e9d f;
    public fu5 g;
    public int h;

    public v8d(e9d e9dVar, WindowInsets windowInsets) {
        super(e9dVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private fu5 u(int i2, boolean z) {
        fu5 fu5Var = fu5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                fu5Var = fu5.a(fu5Var, v(i3, z));
            }
        }
        return fu5Var;
    }

    private fu5 w() {
        e9d e9dVar = this.f;
        if (e9dVar != null) {
            return e9dVar.a.i();
        }
        return fu5.e;
    }

    private fu5 x(View view) {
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
                        return fu5.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        rkc.e("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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

    public void A(fu5 fu5Var) {
        this.g = fu5Var;
    }

    @Override
    public void d(View view) {
        fu5 x = x(view);
        if (x == null) {
            x = fu5.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        v8d v8dVar = (v8d) obj;
        if (!Objects.equals(this.g, v8dVar.g) || !B(this.h, v8dVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public fu5 f(int i2) {
        return u(i2, false);
    }

    @Override
    public fu5 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final fu5 k() {
        fu5 fu5Var = this.e;
        if (fu5Var == null) {
            WindowInsets windowInsets = this.c;
            fu5 b = fu5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return fu5Var;
    }

    @Override
    public e9d m(int i2, int i3, int i4, int i5) {
        u8d q8dVar;
        e9d h = e9d.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            q8dVar = new t8d(h);
        } else if (i6 >= 30) {
            q8dVar = new s8d(h);
        } else if (i6 >= 29) {
            q8dVar = new r8d(h);
        } else {
            q8dVar = new q8d(h);
        }
        q8dVar.g(e9d.e(k(), i2, i3, i4, i5));
        q8dVar.e(e9d.e(i(), i2, i3, i4, i5));
        return q8dVar.b();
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
    public void q(fu5[] fu5VarArr) {
        this.d = fu5VarArr;
    }

    @Override
    public void r(e9d e9dVar) {
        this.f = e9dVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public fu5 v(int i2, boolean z) {
        int i3;
        dr3 e;
        int i4;
        int i5;
        int i6;
        fu5 fu5Var = fu5.e;
        int i7 = 0;
        if (i2 != 1) {
            fu5 fu5Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    e9d e9dVar = this.f;
                                    if (e9dVar != null) {
                                        e = e9dVar.a.e();
                                    } else {
                                        e = e();
                                    }
                                    if (e != null) {
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            int n = so.n(e.a);
                                            i5 = so.p(e.a);
                                            i6 = so.o(e.a);
                                            i7 = so.m(e.a);
                                            i4 = n;
                                        } else {
                                            i4 = 0;
                                            i5 = 0;
                                            i6 = 0;
                                        }
                                        return fu5.b(i4, i5, i6, i7);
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
                    fu5[] fu5VarArr = this.d;
                    if (fu5VarArr != null) {
                        fu5Var2 = fu5VarArr[x9f.a(8)];
                    }
                    if (fu5Var2 != null) {
                        return fu5Var2;
                    }
                    fu5 k2 = k();
                    fu5 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return fu5.b(0, 0, 0, i8);
                    }
                    fu5 fu5Var3 = this.g;
                    if (fu5Var3 != null && !fu5Var3.equals(fu5Var) && (i3 = this.g.d) > w.d) {
                        return fu5.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                fu5 w2 = w();
                fu5 i9 = i();
                return fu5.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                fu5 k3 = k();
                e9d e9dVar2 = this.f;
                if (e9dVar2 != null) {
                    fu5Var2 = e9dVar2.a.i();
                }
                int i10 = k3.d;
                if (fu5Var2 != null) {
                    i10 = Math.min(i10, fu5Var2.d);
                }
                return fu5.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return fu5.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return fu5.b(0, k().b, 0, 0);
            }
        }
        return fu5Var;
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
        return !v(i2, false).equals(fu5.e);
    }
}
