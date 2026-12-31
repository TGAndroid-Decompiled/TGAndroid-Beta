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
public final class ci9 {
    public static ci9 i;
    public WeakHashMap a;
    public zoa b;
    public pra c;
    public final WeakHashMap d = new WeakHashMap(0);
    public TypedValue e;
    public boolean f;
    public sq g;
    public static final PorterDuff.Mode h = PorterDuff.Mode.SRC_IN;
    public static final ai9 j = new lm6(6);

    public static synchronized ci9 d() {
        ci9 ci9Var;
        synchronized (ci9.class) {
            if (i == null) {
                ci9 ci9Var2 = new ci9();
                i = ci9Var2;
                j(ci9Var2);
            }
            ci9Var = i;
        }
        return ci9Var;
    }

    public static synchronized PorterDuffColorFilter h(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (ci9.class) {
            ai9 ai9Var = j;
            ai9Var.getClass();
            int i3 = (31 + i2) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) ai9Var.a(Integer.valueOf(mode.hashCode() + i3));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i2, mode);
                PorterDuffColorFilter porterDuffColorFilter2 = (PorterDuffColorFilter) ai9Var.b(Integer.valueOf(mode.hashCode() + i3), porterDuffColorFilter);
            }
        }
        return porterDuffColorFilter;
    }

    public static void j(ci9 ci9Var) {
        if (Build.VERSION.SDK_INT < 24) {
            ci9Var.a("vector", new bi9((byte) 3));
            ci9Var.a("animated-vector", new bi9((byte) 2));
            ci9Var.a("animated-selector", new bi9((byte) 1));
            ci9Var.a("drawable", new bi9((byte) 0));
        }
    }

    public static void n(android.graphics.drawable.Drawable r4, defpackage.k44 r5, int[] r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci9.n(android.graphics.drawable.Drawable, k44, int[]):void");
    }

    public final void a(String str, bi9 bi9Var) {
        zoa zoaVar = this.b;
        if (zoaVar == null) {
            zoaVar = new zoa(0);
            this.b = zoaVar;
        }
        zoaVar.put(str, bi9Var);
    }

    public final synchronized void b(Context context, long j2, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            bm6 bm6Var = (bm6) this.d.get(context);
            if (bm6Var == null) {
                bm6Var = new bm6();
                this.d.put(context, bm6Var);
            }
            bm6Var.k(j2, new WeakReference(constantState));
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
                layerDrawable = sq.j(this, context, 2131165243);
            } else if (i2 == 2131230833) {
                layerDrawable = sq.j(this, context, 2131165244);
            } else if (i2 == 2131230835) {
                layerDrawable = sq.j(this, context, 2131165245);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j2, layerDrawable);
        }
        return layerDrawable;
    }

    public final synchronized Drawable e(Context context, long j2) {
        bm6 bm6Var = (bm6) this.d.get(context);
        if (bm6Var == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) bm6Var.f(j2);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            bm6Var.l(j2);
        }
        return null;
    }

    public final synchronized Drawable f(int i2, Context context, boolean z) {
        Drawable k;
        if (!this.f) {
            this.f = true;
            Drawable g = g(context, 2131230861);
            if (g == null || (!(g instanceof zkf) && !"android.graphics.drawable.VectorDrawable".equals(g.getClass().getName()))) {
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
        pra praVar;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateList2 = null;
        if (weakHashMap != null && (praVar = (pra) weakHashMap.get(context)) != null) {
            colorStateList = (ColorStateList) erg.a(praVar, i2);
        } else {
            colorStateList = null;
        }
        if (colorStateList == null) {
            sq sqVar = this.g;
            if (sqVar != null) {
                colorStateList2 = sqVar.k(context, i2);
            }
            if (colorStateList2 != null) {
                WeakHashMap weakHashMap2 = this.a;
                if (weakHashMap2 == null) {
                    weakHashMap2 = new WeakHashMap();
                    this.a = weakHashMap2;
                }
                pra praVar2 = (pra) weakHashMap2.get(context);
                if (praVar2 == null) {
                    praVar2 = new pra();
                    this.a.put(context, praVar2);
                }
                praVar2.a(i2, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    public final Drawable k(Context context, int i2) {
        int next;
        zoa zoaVar = this.b;
        if (zoaVar != null && !zoaVar.isEmpty()) {
            pra praVar = this.c;
            if (praVar != null) {
                String str = (String) erg.a(praVar, i2);
                if (!"appcompat_skip_skip".equals(str)) {
                    if (str != null && this.b.get(str) == null) {
                        return null;
                    }
                } else {
                    return null;
                }
            } else {
                this.c = new pra();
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
                            bi9 bi9Var = (bi9) this.b.get(name);
                            if (bi9Var != null) {
                                e = bi9Var.a(context, xml, asAttributeSet, context.getTheme());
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

    public final synchronized void l(sq sqVar) {
        this.g = sqVar;
    }

    public final android.graphics.drawable.Drawable m(android.content.Context r9, int r10, boolean r11, android.graphics.drawable.Drawable r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ci9.m(android.content.Context, int, boolean, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
