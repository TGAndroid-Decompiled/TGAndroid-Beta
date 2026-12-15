package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class vcd extends bdd {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public sw5[] d;
    public sw5 e;
    public edd f;
    public sw5 g;
    public int h;

    public vcd(edd eddVar, WindowInsets windowInsets) {
        super(eddVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private sw5 u(int i2, boolean z) {
        sw5 sw5Var = sw5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                sw5Var = sw5.a(sw5Var, v(i3, z));
            }
        }
        return sw5Var;
    }

    private sw5 w() {
        edd eddVar = this.f;
        if (eddVar != null) {
            return eddVar.a.i();
        }
        return sw5.e;
    }

    private sw5 x(View view) {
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
                        return sw5.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        gfc.g("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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

    public void A(sw5 sw5Var) {
        this.g = sw5Var;
    }

    @Override
    public void d(View view) {
        sw5 x = x(view);
        if (x == null) {
            x = sw5.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        vcd vcdVar = (vcd) obj;
        if (!Objects.equals(this.g, vcdVar.g) || !B(this.h, vcdVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public sw5 f(int i2) {
        return u(i2, false);
    }

    @Override
    public sw5 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final sw5 k() {
        sw5 sw5Var = this.e;
        if (sw5Var == null) {
            WindowInsets windowInsets = this.c;
            sw5 b = sw5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return sw5Var;
    }

    @Override
    public edd m(int i2, int i3, int i4, int i5) {
        ucd qcdVar;
        edd h = edd.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            qcdVar = new tcd(h);
        } else if (i6 >= 30) {
            qcdVar = new scd(h);
        } else if (i6 >= 29) {
            qcdVar = new rcd(h);
        } else {
            qcdVar = new qcd(h);
        }
        qcdVar.h(edd.e(k(), i2, i3, i4, i5));
        qcdVar.f(edd.e(i(), i2, i3, i4, i5));
        return qcdVar.b();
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
    public void q(sw5[] sw5VarArr) {
        this.d = sw5VarArr;
    }

    @Override
    public void r(edd eddVar) {
        this.f = eddVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public sw5 v(int i2, boolean z) {
        int i3;
        zr3 e;
        int i4;
        int i5;
        int i6;
        sw5 sw5Var = sw5.e;
        int i7 = 0;
        if (i2 != 1) {
            sw5 sw5Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    edd eddVar = this.f;
                                    if (eddVar != null) {
                                        e = eddVar.a.e();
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
                                        return sw5.b(i4, i5, i6, i7);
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
                    sw5[] sw5VarArr = this.d;
                    if (sw5VarArr != null) {
                        sw5Var2 = sw5VarArr[cef.a(8)];
                    }
                    if (sw5Var2 != null) {
                        return sw5Var2;
                    }
                    sw5 k2 = k();
                    sw5 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return sw5.b(0, 0, 0, i8);
                    }
                    sw5 sw5Var3 = this.g;
                    if (sw5Var3 != null && !sw5Var3.equals(sw5Var) && (i3 = this.g.d) > w.d) {
                        return sw5.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                sw5 w2 = w();
                sw5 i9 = i();
                return sw5.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                sw5 k3 = k();
                edd eddVar2 = this.f;
                if (eddVar2 != null) {
                    sw5Var2 = eddVar2.a.i();
                }
                int i10 = k3.d;
                if (sw5Var2 != null) {
                    i10 = Math.min(i10, sw5Var2.d);
                }
                return sw5.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return sw5.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return sw5.b(0, k().b, 0, 0);
            }
        }
        return sw5Var;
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
        return !v(i2, false).equals(sw5.e);
    }
}
