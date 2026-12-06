package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class qad extends wad {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public uu5[] d;
    public uu5 e;
    public zad f;
    public uu5 g;
    public int h;

    public qad(zad zadVar, WindowInsets windowInsets) {
        super(zadVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private uu5 u(int i2, boolean z) {
        uu5 uu5Var = uu5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                uu5Var = uu5.a(uu5Var, v(i3, z));
            }
        }
        return uu5Var;
    }

    private uu5 w() {
        zad zadVar = this.f;
        if (zadVar != null) {
            return zadVar.a.i();
        }
        return uu5.e;
    }

    private uu5 x(View view) {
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
                        return uu5.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        lec.f("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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

    public void A(uu5 uu5Var) {
        this.g = uu5Var;
    }

    @Override
    public void d(View view) {
        uu5 x = x(view);
        if (x == null) {
            x = uu5.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        qad qadVar = (qad) obj;
        if (!Objects.equals(this.g, qadVar.g) || !B(this.h, qadVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public uu5 f(int i2) {
        return u(i2, false);
    }

    @Override
    public uu5 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final uu5 k() {
        uu5 uu5Var = this.e;
        if (uu5Var == null) {
            WindowInsets windowInsets = this.c;
            uu5 b = uu5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return uu5Var;
    }

    @Override
    public zad m(int i2, int i3, int i4, int i5) {
        pad ladVar;
        zad h = zad.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            ladVar = new oad(h);
        } else if (i6 >= 30) {
            ladVar = new nad(h);
        } else if (i6 >= 29) {
            ladVar = new mad(h);
        } else {
            ladVar = new lad(h);
        }
        ladVar.g(zad.e(k(), i2, i3, i4, i5));
        ladVar.e(zad.e(i(), i2, i3, i4, i5));
        return ladVar.b();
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
    public void q(uu5[] uu5VarArr) {
        this.d = uu5VarArr;
    }

    @Override
    public void r(zad zadVar) {
        this.f = zadVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public uu5 v(int i2, boolean z) {
        int i3;
        jr3 e;
        int i4;
        int i5;
        int i6;
        uu5 uu5Var = uu5.e;
        int i7 = 0;
        if (i2 != 1) {
            uu5 uu5Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    zad zadVar = this.f;
                                    if (zadVar != null) {
                                        e = zadVar.a.e();
                                    } else {
                                        e = e();
                                    }
                                    if (e != null) {
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            int n = yo.n(e.a);
                                            i5 = yo.p(e.a);
                                            i6 = yo.o(e.a);
                                            i7 = yo.m(e.a);
                                            i4 = n;
                                        } else {
                                            i4 = 0;
                                            i5 = 0;
                                            i6 = 0;
                                        }
                                        return uu5.b(i4, i5, i6, i7);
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
                    uu5[] uu5VarArr = this.d;
                    if (uu5VarArr != null) {
                        uu5Var2 = uu5VarArr[ubf.a(8)];
                    }
                    if (uu5Var2 != null) {
                        return uu5Var2;
                    }
                    uu5 k2 = k();
                    uu5 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return uu5.b(0, 0, 0, i8);
                    }
                    uu5 uu5Var3 = this.g;
                    if (uu5Var3 != null && !uu5Var3.equals(uu5Var) && (i3 = this.g.d) > w.d) {
                        return uu5.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                uu5 w2 = w();
                uu5 i9 = i();
                return uu5.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                uu5 k3 = k();
                zad zadVar2 = this.f;
                if (zadVar2 != null) {
                    uu5Var2 = zadVar2.a.i();
                }
                int i10 = k3.d;
                if (uu5Var2 != null) {
                    i10 = Math.min(i10, uu5Var2.d);
                }
                return uu5.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return uu5.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return uu5.b(0, k().b, 0, 0);
            }
        }
        return uu5Var;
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
        return !v(i2, false).equals(uu5.e);
    }
}
