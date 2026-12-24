package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
public final class fsb {
    public CharSequence A;
    public CharSequence B;
    public final gsb E;
    public final Menu a;
    public boolean h;
    public int i;
    public int j;
    public CharSequence k;
    public CharSequence l;
    public int m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public String x;
    public String y;
    public u97 z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public boolean f = true;
    public boolean g = true;

    public fsb(gsb gsbVar, Menu menu) {
        this.E = gsbVar;
        this.a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        boolean z;
        gsb gsbVar = this.E;
        Context context = gsbVar.c;
        MenuItem enabled = menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u);
        boolean z2 = false;
        if (this.r >= 1) {
            z = true;
        } else {
            z = false;
        }
        enabled.setCheckable(z).setTitleCondensed(this.l).setIcon(this.m);
        int i = this.v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        if (this.y != null) {
            if (!context.isRestricted()) {
                Object obj = gsbVar.d;
                if (obj == null) {
                    obj = gsb.a(context);
                    gsbVar.d = obj;
                }
                String str = this.y;
                esb esbVar = new esb();
                esbVar.b = obj;
                Class<?> cls = obj.getClass();
                try {
                    esbVar.c = cls.getMethod(str, esb.d);
                    menuItem.setOnMenuItemClickListener(esbVar);
                } catch (Exception e) {
                    StringBuilder p = vu8.p("Couldn't resolve menu item onClick handler ", str, " in class ");
                    p.append(cls.getName());
                    InflateException inflateException = new InflateException(p.toString());
                    inflateException.initCause(e);
                    throw inflateException;
                }
            } else {
                cub.b("The android:onClick attribute cannot be used within a restricted context");
                return;
            }
        }
        if (this.r >= 2) {
            if (menuItem instanceof t97) {
                t97 t97Var = (t97) menuItem;
                t97Var.x = (t97Var.x & (-5)) | 4;
            } else if (menuItem instanceof x97) {
                x97 x97Var = (x97) menuItem;
                hsb hsbVar = x97Var.c;
                try {
                    Method method = x97Var.d;
                    if (method == null) {
                        method = hsbVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        x97Var.d = method;
                    }
                    method.invoke(hsbVar, Boolean.TRUE);
                } catch (Exception e2) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
                }
            }
        }
        String str2 = this.x;
        if (str2 != null) {
            menuItem.setActionView((View) a(str2, gsb.e, gsbVar.a));
            z2 = true;
        }
        int i2 = this.w;
        if (i2 > 0) {
            if (!z2) {
                menuItem.setActionView(i2);
            } else {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            }
        }
        u97 u97Var = this.z;
        if (u97Var != null) {
            if (menuItem instanceof hsb) {
                ((hsb) menuItem).a(u97Var);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.A;
        boolean z3 = menuItem instanceof hsb;
        if (z3) {
            ((hsb) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            q10.l(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z3) {
            ((hsb) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            q10.p(menuItem, charSequence2);
        }
        char c = this.n;
        int i3 = this.o;
        if (z3) {
            ((hsb) menuItem).setAlphabeticShortcut(c, i3);
        } else if (Build.VERSION.SDK_INT >= 26) {
            q10.k(menuItem, c, i3);
        }
        char c2 = this.p;
        int i4 = this.q;
        if (z3) {
            ((hsb) menuItem).setNumericShortcut(c2, i4);
        } else if (Build.VERSION.SDK_INT >= 26) {
            q10.o(menuItem, c2, i4);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z3) {
                ((hsb) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                q10.n(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z3) {
                ((hsb) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                q10.m(menuItem, colorStateList);
            }
        }
    }
}
