package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class bbd extends hbd {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public xv5[] d;
    public xv5 e;
    public kbd f;
    public xv5 g;
    public int h;

    public bbd(kbd kbdVar, WindowInsets windowInsets) {
        super(kbdVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private xv5 u(int i2, boolean z) {
        xv5 xv5Var = xv5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                xv5Var = xv5.a(xv5Var, v(i3, z));
            }
        }
        return xv5Var;
    }

    private xv5 w() {
        kbd kbdVar = this.f;
        if (kbdVar != null) {
            return kbdVar.a.i();
        }
        return xv5.e;
    }

    private xv5 x(View view) {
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
                        return xv5.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        odc.f("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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

    public void A(xv5 xv5Var) {
        this.g = xv5Var;
    }

    @Override
    public void d(View view) {
        xv5 x = x(view);
        if (x == null) {
            x = xv5.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        bbd bbdVar = (bbd) obj;
        if (!Objects.equals(this.g, bbdVar.g) || !B(this.h, bbdVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public xv5 f(int i2) {
        return u(i2, false);
    }

    @Override
    public xv5 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final xv5 k() {
        xv5 xv5Var = this.e;
        if (xv5Var == null) {
            WindowInsets windowInsets = this.c;
            xv5 b = xv5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return xv5Var;
    }

    @Override
    public kbd m(int i2, int i3, int i4, int i5) {
        abd wadVar;
        kbd h = kbd.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            wadVar = new zad(h);
        } else if (i6 >= 30) {
            wadVar = new yad(h);
        } else if (i6 >= 29) {
            wadVar = new xad(h);
        } else {
            wadVar = new wad(h);
        }
        wadVar.h(kbd.e(k(), i2, i3, i4, i5));
        wadVar.f(kbd.e(i(), i2, i3, i4, i5));
        return wadVar.b();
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
    public void q(xv5[] xv5VarArr) {
        this.d = xv5VarArr;
    }

    @Override
    public void r(kbd kbdVar) {
        this.f = kbdVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public xv5 v(int i2, boolean z) {
        int i3;
        lr3 e;
        int i4;
        int i5;
        int i6;
        xv5 xv5Var = xv5.e;
        int i7 = 0;
        if (i2 != 1) {
            xv5 xv5Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    kbd kbdVar = this.f;
                                    if (kbdVar != null) {
                                        e = kbdVar.a.e();
                                    } else {
                                        e = e();
                                    }
                                    if (e != null) {
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            int n = fp.n(e.a);
                                            i5 = fp.p(e.a);
                                            i6 = fp.o(e.a);
                                            i7 = fp.m(e.a);
                                            i4 = n;
                                        } else {
                                            i4 = 0;
                                            i5 = 0;
                                            i6 = 0;
                                        }
                                        return xv5.b(i4, i5, i6, i7);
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
                    xv5[] xv5VarArr = this.d;
                    if (xv5VarArr != null) {
                        xv5Var2 = xv5VarArr[icf.a(8)];
                    }
                    if (xv5Var2 != null) {
                        return xv5Var2;
                    }
                    xv5 k2 = k();
                    xv5 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return xv5.b(0, 0, 0, i8);
                    }
                    xv5 xv5Var3 = this.g;
                    if (xv5Var3 != null && !xv5Var3.equals(xv5Var) && (i3 = this.g.d) > w.d) {
                        return xv5.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                xv5 w2 = w();
                xv5 i9 = i();
                return xv5.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                xv5 k3 = k();
                kbd kbdVar2 = this.f;
                if (kbdVar2 != null) {
                    xv5Var2 = kbdVar2.a.i();
                }
                int i10 = k3.d;
                if (xv5Var2 != null) {
                    i10 = Math.min(i10, xv5Var2.d);
                }
                return xv5.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return xv5.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return xv5.b(0, k().b, 0, 0);
            }
        }
        return xv5Var;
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
        return !v(i2, false).equals(xv5.e);
    }
}
