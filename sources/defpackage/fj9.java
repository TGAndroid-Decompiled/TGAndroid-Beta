package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
public final class fj9 {
    public static fj9 i;
    public WeakHashMap a;
    public kra b;
    public cua c;
    public final WeakHashMap d = new WeakHashMap(0);
    public TypedValue e;
    public boolean f;
    public qp g;
    public static final PorterDuff.Mode h = PorterDuff.Mode.SRC_IN;
    public static final dj9 j = new jm6(6);

    public static synchronized fj9 d() {
        fj9 fj9Var;
        synchronized (fj9.class) {
            if (i == null) {
                fj9 fj9Var2 = new fj9();
                i = fj9Var2;
                j(fj9Var2);
            }
            fj9Var = i;
        }
        return fj9Var;
    }

    public static synchronized PorterDuffColorFilter h(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (fj9.class) {
            dj9 dj9Var = j;
            dj9Var.getClass();
            int i3 = (31 + i2) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) dj9Var.a(Integer.valueOf(mode.hashCode() + i3));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i2, mode);
                PorterDuffColorFilter porterDuffColorFilter2 = (PorterDuffColorFilter) dj9Var.b(Integer.valueOf(mode.hashCode() + i3), porterDuffColorFilter);
            }
        }
        return porterDuffColorFilter;
    }

    public static void j(fj9 fj9Var) {
        if (Build.VERSION.SDK_INT < 24) {
            fj9Var.a("vector", new ej9((byte) 3));
            fj9Var.a("animated-vector", new ej9((byte) 2));
            fj9Var.a("animated-selector", new ej9((byte) 1));
            fj9Var.a("drawable", new ej9((byte) 0));
        }
    }

    public static void n(android.graphics.drawable.Drawable r4, defpackage.f54 r5, int[] r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj9.n(android.graphics.drawable.Drawable, f54, int[]):void");
    }

    public final void a(String str, ej9 ej9Var) {
        kra kraVar = this.b;
        if (kraVar == null) {
            kraVar = new kra(0);
            this.b = kraVar;
        }
        kraVar.put(str, ej9Var);
    }

    public final synchronized void b(Context context, long j2, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            zl6 zl6Var = (zl6) this.d.get(context);
            if (zl6Var == null) {
                zl6Var = new zl6();
                this.d.put(context, zl6Var);
            }
            zl6Var.k(j2, new WeakReference(constantState));
        }
    }

    public final Drawable c(Context context, int i2) {
        TypedValue typedValue = this.e;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.e = typedValue;
        }
        context.getResources().getValue(i2, typedValue, true);
        long j2 = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable e = e(context, j2);
        if (e != null) {
            return e;
        }
        LayerDrawable layerDrawable = null;
        if (this.g != null) {
            if (i2 == 2131230799) {
                layerDrawable = new LayerDrawable(new Drawable[]{g(context, 2131230798), g(context, 2131230800)});
            } else if (i2 == 2131230834) {
                layerDrawable = qp.g(this, context, 2131165243);
            } else if (i2 == 2131230833) {
                layerDrawable = qp.g(this, context, 2131165244);
            } else if (i2 == 2131230835) {
                layerDrawable = qp.g(this, context, 2131165245);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j2, layerDrawable);
        }
        return layerDrawable;
    }

    public final synchronized Drawable e(Context context, long j2) {
        zl6 zl6Var = (zl6) this.d.get(context);
        if (zl6Var == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) zl6Var.f(j2);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            zl6Var.l(j2);
        }
        return null;
    }

    public final synchronized Drawable f(int i2, Context context, boolean z) {
        Drawable k;
        if (!this.f) {
            this.f = true;
            Drawable g = g(context, 2131230861);
            if (g == null || (!(g instanceof rjc) && !"android.graphics.drawable.VectorDrawable".equals(g.getClass().getName()))) {
                this.f = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
        k = k(context, i2);
        if (k == null) {
            k = c(context, i2);
        }
        if (k == null) {
            k = context.getDrawable(i2);
        }
        if (k != null) {
            k = m(context, i2, z, k);
        }
        if (k != null) {
            dt3.a(k);
        }
        return k;
    }

    public final synchronized Drawable g(Context context, int i2) {
        return f(i2, context, false);
    }

    public final synchronized ColorStateList i(Context context, int i2) {
        ColorStateList colorStateList;
        cua cuaVar;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateList2 = null;
        if (weakHashMap != null && (cuaVar = (cua) weakHashMap.get(context)) != null) {
            colorStateList = (ColorStateList) qod.a(cuaVar, i2);
        } else {
            colorStateList = null;
        }
        if (colorStateList == null) {
            qp qpVar = this.g;
            if (qpVar != null) {
                colorStateList2 = qpVar.h(context, i2);
            }
            if (colorStateList2 != null) {
                WeakHashMap weakHashMap2 = this.a;
                if (weakHashMap2 == null) {
                    weakHashMap2 = new WeakHashMap();
                    this.a = weakHashMap2;
                }
                cua cuaVar2 = (cua) weakHashMap2.get(context);
                if (cuaVar2 == null) {
                    cuaVar2 = new cua();
                    this.a.put(context, cuaVar2);
                }
                cuaVar2.a(i2, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    public final Drawable k(Context context, int i2) {
        int next;
        kra kraVar = this.b;
        if (kraVar != null && !kraVar.isEmpty()) {
            cua cuaVar = this.c;
            if (cuaVar != null) {
                String str = (String) qod.a(cuaVar, i2);
                if (!"appcompat_skip_skip".equals(str)) {
                    if (str != null && this.b.get(str) == null) {
                        return null;
                    }
                } else {
                    return null;
                }
            } else {
                this.c = new cua();
            }
            TypedValue typedValue = this.e;
            if (typedValue == null) {
                typedValue = new TypedValue();
                this.e = typedValue;
            }
            Resources resources = context.getResources();
            resources.getValue(i2, typedValue, true);
            long j2 = (typedValue.assetCookie << 32) | typedValue.data;
            Drawable e = e(context, j2);
            if (e != null) {
                return e;
            }
            CharSequence charSequence = typedValue.string;
            if (charSequence != null && charSequence.toString().endsWith(".xml")) {
                try {
                    XmlResourceParser xml = resources.getXml(i2);
                    AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                    do {
                        next = xml.next();
                        if (next == 2) {
                            String name = xml.getName();
                            this.c.a(i2, name);
                            ej9 ej9Var = (ej9) this.b.get(name);
                            if (ej9Var != null) {
                                e = ej9Var.a(context, xml, asAttributeSet, context.getTheme());
                            }
                            if (e != null) {
                                e.setChangingConfigurations(typedValue.changingConfigurations);
                                b(context, j2, e);
                            }
                        }
                    } while (next != 1);
                    throw new XmlPullParserException("No start tag found");
                } catch (Exception e2) {
                    Log.e("ResourceManagerInternal", "Exception while inflating drawable", e2);
                }
            }
            if (e == null) {
                this.c.a(i2, "appcompat_skip_skip");
            }
            return e;
        }
        return null;
    }

    public final synchronized void l(qp qpVar) {
        this.g = qpVar;
    }

    public final android.graphics.drawable.Drawable m(android.content.Context r9, int r10, boolean r11, android.graphics.drawable.Drawable r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj9.m(android.content.Context, int, boolean, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
