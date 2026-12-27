package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class n9f extends t9f {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public t26[] d;
    public t26 e;
    public w9f f;
    public t26 g;
    public int h;

    public n9f(w9f w9fVar, WindowInsets windowInsets) {
        super(w9fVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private t26 u(int i2, boolean z) {
        t26 t26Var = t26.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                t26Var = t26.a(t26Var, v(i3, z));
            }
        }
        return t26Var;
    }

    private t26 w() {
        w9f w9fVar = this.f;
        if (w9fVar != null) {
            return w9fVar.a.i();
        }
        return t26.e;
    }

    private t26 x(View view) {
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
                        return t26.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        y5f.c("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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

    public void A(t26 t26Var) {
        this.g = t26Var;
    }

    @Override
    public void d(View view) {
        t26 x = x(view);
        if (x == null) {
            x = t26.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        n9f n9fVar = (n9f) obj;
        if (!Objects.equals(this.g, n9fVar.g) || !B(this.h, n9fVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public t26 f(int i2) {
        return u(i2, false);
    }

    @Override
    public t26 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final t26 k() {
        t26 t26Var = this.e;
        if (t26Var == null) {
            WindowInsets windowInsets = this.c;
            t26 b = t26.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return t26Var;
    }

    @Override
    public w9f m(int i2, int i3, int i4, int i5) {
        m9f i9fVar;
        w9f h = w9f.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            i9fVar = new l9f(h);
        } else if (i6 >= 30) {
            i9fVar = new k9f(h);
        } else if (i6 >= 29) {
            i9fVar = new j9f(h);
        } else {
            i9fVar = new i9f(h);
        }
        i9fVar.h(w9f.e(k(), i2, i3, i4, i5));
        i9fVar.f(w9f.e(i(), i2, i3, i4, i5));
        return i9fVar.b();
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
    public void q(t26[] t26VarArr) {
        this.d = t26VarArr;
    }

    @Override
    public void r(w9f w9fVar) {
        this.f = w9fVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public t26 v(int i2, boolean z) {
        int i3;
        sv3 e;
        int i4;
        int i5;
        int i6;
        t26 t26Var = t26.e;
        int i7 = 0;
        if (i2 != 1) {
            t26 t26Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    w9f w9fVar = this.f;
                                    if (w9fVar != null) {
                                        e = w9fVar.a.e();
                                    } else {
                                        e = e();
                                    }
                                    if (e != null) {
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            int n = fq.n(e.a);
                                            i5 = fq.p(e.a);
                                            i6 = fq.o(e.a);
                                            i7 = fq.m(e.a);
                                            i4 = n;
                                        } else {
                                            i4 = 0;
                                            i5 = 0;
                                            i6 = 0;
                                        }
                                        return t26.b(i4, i5, i6, i7);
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
                    t26[] t26VarArr = this.d;
                    if (t26VarArr != null) {
                        t26Var2 = t26VarArr[lbh.a(8)];
                    }
                    if (t26Var2 != null) {
                        return t26Var2;
                    }
                    t26 k2 = k();
                    t26 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return t26.b(0, 0, 0, i8);
                    }
                    t26 t26Var3 = this.g;
                    if (t26Var3 != null && !t26Var3.equals(t26Var) && (i3 = this.g.d) > w.d) {
                        return t26.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                t26 w2 = w();
                t26 i9 = i();
                return t26.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                t26 k3 = k();
                w9f w9fVar2 = this.f;
                if (w9fVar2 != null) {
                    t26Var2 = w9fVar2.a.i();
                }
                int i10 = k3.d;
                if (t26Var2 != null) {
                    i10 = Math.min(i10, t26Var2.d);
                }
                return t26.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return t26.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return t26.b(0, k().b, 0, 0);
            }
        }
        return t26Var;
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
        return !v(i2, false).equals(t26.e);
    }
}
