package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class u8d extends a9d {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public eu5[] d;
    public eu5 e;
    public d9d f;
    public eu5 g;
    public int h;

    public u8d(d9d d9dVar, WindowInsets windowInsets) {
        super(d9dVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private eu5 u(int i2, boolean z) {
        eu5 eu5Var = eu5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                eu5Var = eu5.a(eu5Var, v(i3, z));
            }
        }
        return eu5Var;
    }

    private eu5 w() {
        d9d d9dVar = this.f;
        if (d9dVar != null) {
            return d9dVar.a.i();
        }
        return eu5.e;
    }

    private eu5 x(View view) {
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
                        return eu5.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        qkc.e("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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

    public void A(eu5 eu5Var) {
        this.g = eu5Var;
    }

    @Override
    public void d(View view) {
        eu5 x = x(view);
        if (x == null) {
            x = eu5.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        u8d u8dVar = (u8d) obj;
        if (!Objects.equals(this.g, u8dVar.g) || !B(this.h, u8dVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public eu5 f(int i2) {
        return u(i2, false);
    }

    @Override
    public eu5 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final eu5 k() {
        eu5 eu5Var = this.e;
        if (eu5Var == null) {
            WindowInsets windowInsets = this.c;
            eu5 b = eu5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return eu5Var;
    }

    @Override
    public d9d m(int i2, int i3, int i4, int i5) {
        t8d p8dVar;
        d9d h = d9d.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            p8dVar = new s8d(h);
        } else if (i6 >= 30) {
            p8dVar = new r8d(h);
        } else if (i6 >= 29) {
            p8dVar = new q8d(h);
        } else {
            p8dVar = new p8d(h);
        }
        p8dVar.g(d9d.e(k(), i2, i3, i4, i5));
        p8dVar.e(d9d.e(i(), i2, i3, i4, i5));
        return p8dVar.b();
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
    public void q(eu5[] eu5VarArr) {
        this.d = eu5VarArr;
    }

    @Override
    public void r(d9d d9dVar) {
        this.f = d9dVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public eu5 v(int i2, boolean z) {
        int i3;
        dr3 e;
        int i4;
        int i5;
        int i6;
        eu5 eu5Var = eu5.e;
        int i7 = 0;
        if (i2 != 1) {
            eu5 eu5Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    d9d d9dVar = this.f;
                                    if (d9dVar != null) {
                                        e = d9dVar.a.e();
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
                                        return eu5.b(i4, i5, i6, i7);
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
                    eu5[] eu5VarArr = this.d;
                    if (eu5VarArr != null) {
                        eu5Var2 = eu5VarArr[w9f.a(8)];
                    }
                    if (eu5Var2 != null) {
                        return eu5Var2;
                    }
                    eu5 k2 = k();
                    eu5 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return eu5.b(0, 0, 0, i8);
                    }
                    eu5 eu5Var3 = this.g;
                    if (eu5Var3 != null && !eu5Var3.equals(eu5Var) && (i3 = this.g.d) > w.d) {
                        return eu5.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                eu5 w2 = w();
                eu5 i9 = i();
                return eu5.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                eu5 k3 = k();
                d9d d9dVar2 = this.f;
                if (d9dVar2 != null) {
                    eu5Var2 = d9dVar2.a.i();
                }
                int i10 = k3.d;
                if (eu5Var2 != null) {
                    i10 = Math.min(i10, eu5Var2.d);
                }
                return eu5.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return eu5.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return eu5.b(0, k().b, 0, 0);
            }
        }
        return eu5Var;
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
        return !v(i2, false).equals(eu5.e);
    }
}
