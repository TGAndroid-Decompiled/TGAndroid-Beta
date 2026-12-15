package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import j$.util.Objects;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
public abstract class gdd extends mdd {
    public static boolean i = false;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public vw5[] d;
    public vw5 e;
    public pdd f;
    public vw5 g;
    public int h;

    public gdd(pdd pddVar, WindowInsets windowInsets) {
        super(pddVar);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        if ((i2 & 6) == (i3 & 6)) {
            return true;
        }
        return false;
    }

    private vw5 u(int i2, boolean z) {
        vw5 vw5Var = vw5.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                vw5Var = vw5.a(vw5Var, v(i3, z));
            }
        }
        return vw5Var;
    }

    private vw5 w() {
        pdd pddVar = this.f;
        if (pddVar != null) {
            return pddVar.a.i();
        }
        return vw5.e;
    }

    private vw5 x(View view) {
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
                        return vw5.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        pfc.g("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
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

    public void A(vw5 vw5Var) {
        this.g = vw5Var;
    }

    @Override
    public void d(View view) {
        vw5 x = x(view);
        if (x == null) {
            x = vw5.e;
        }
        A(x);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        gdd gddVar = (gdd) obj;
        if (!Objects.equals(this.g, gddVar.g) || !B(this.h, gddVar.h)) {
            return false;
        }
        return true;
    }

    @Override
    public vw5 f(int i2) {
        return u(i2, false);
    }

    @Override
    public vw5 g(int i2) {
        return u(i2, true);
    }

    @Override
    public final vw5 k() {
        vw5 vw5Var = this.e;
        if (vw5Var == null) {
            WindowInsets windowInsets = this.c;
            vw5 b = vw5.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            this.e = b;
            return b;
        }
        return vw5Var;
    }

    @Override
    public pdd m(int i2, int i3, int i4, int i5) {
        fdd bddVar;
        pdd h = pdd.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            bddVar = new edd(h);
        } else if (i6 >= 30) {
            bddVar = new ddd(h);
        } else if (i6 >= 29) {
            bddVar = new cdd(h);
        } else {
            bddVar = new bdd(h);
        }
        bddVar.h(pdd.e(k(), i2, i3, i4, i5));
        bddVar.f(pdd.e(i(), i2, i3, i4, i5));
        return bddVar.b();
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
    public void q(vw5[] vw5VarArr) {
        this.d = vw5VarArr;
    }

    @Override
    public void r(pdd pddVar) {
        this.f = pddVar;
    }

    @Override
    public void t(int i2) {
        this.h = i2;
    }

    public vw5 v(int i2, boolean z) {
        int i3;
        cs3 e;
        int i4;
        int i5;
        int i6;
        vw5 vw5Var = vw5.e;
        int i7 = 0;
        if (i2 != 1) {
            vw5 vw5Var2 = null;
            if (i2 != 2) {
                if (i2 != 8) {
                    if (i2 != 16) {
                        if (i2 != 32) {
                            if (i2 != 64) {
                                if (i2 == 128) {
                                    pdd pddVar = this.f;
                                    if (pddVar != null) {
                                        e = pddVar.a.e();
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
                                        return vw5.b(i4, i5, i6, i7);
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
                    vw5[] vw5VarArr = this.d;
                    if (vw5VarArr != null) {
                        vw5Var2 = vw5VarArr[oef.a(8)];
                    }
                    if (vw5Var2 != null) {
                        return vw5Var2;
                    }
                    vw5 k2 = k();
                    vw5 w = w();
                    int i8 = k2.d;
                    if (i8 > w.d) {
                        return vw5.b(0, 0, 0, i8);
                    }
                    vw5 vw5Var3 = this.g;
                    if (vw5Var3 != null && !vw5Var3.equals(vw5Var) && (i3 = this.g.d) > w.d) {
                        return vw5.b(0, 0, 0, i3);
                    }
                }
            } else if (z) {
                vw5 w2 = w();
                vw5 i9 = i();
                return vw5.b(Math.max(w2.a, i9.a), 0, Math.max(w2.c, i9.c), Math.max(w2.d, i9.d));
            } else if ((this.h & 2) == 0) {
                vw5 k3 = k();
                pdd pddVar2 = this.f;
                if (pddVar2 != null) {
                    vw5Var2 = pddVar2.a.i();
                }
                int i10 = k3.d;
                if (vw5Var2 != null) {
                    i10 = Math.min(i10, vw5Var2.d);
                }
                return vw5.b(k3.a, 0, k3.c, i10);
            }
        } else if (z) {
            return vw5.b(0, Math.max(w().b, k().b), 0, 0);
        } else {
            if ((this.h & 4) == 0) {
                return vw5.b(0, k().b, 0, 0);
            }
        }
        return vw5Var;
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
        return !v(i2, false).equals(vw5.e);
    }
}
