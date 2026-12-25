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
public final class hu9 {
    public static hu9 i;
    public WeakHashMap a;
    public f4b b;
    public w6b c;
    public final WeakHashMap d = new WeakHashMap(0);
    public TypedValue e;
    public boolean f;
    public fr g;
    public static final PorterDuff.Mode h = PorterDuff.Mode.SRC_IN;
    public static final fu9 j = new tv6(6);

    public static synchronized hu9 d() {
        hu9 hu9Var;
        synchronized (hu9.class) {
            if (i == null) {
                hu9 hu9Var2 = new hu9();
                i = hu9Var2;
                j(hu9Var2);
            }
            hu9Var = i;
        }
        return hu9Var;
    }

    public static synchronized PorterDuffColorFilter h(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (hu9.class) {
            fu9 fu9Var = j;
            fu9Var.getClass();
            int i3 = (31 + i2) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) fu9Var.a(Integer.valueOf(mode.hashCode() + i3));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i2, mode);
                PorterDuffColorFilter porterDuffColorFilter2 = (PorterDuffColorFilter) fu9Var.b(Integer.valueOf(mode.hashCode() + i3), porterDuffColorFilter);
            }
        }
        return porterDuffColorFilter;
    }

    public static void j(hu9 hu9Var) {
        if (Build.VERSION.SDK_INT < 24) {
            hu9Var.a("vector", new gu9((byte) 3));
            hu9Var.a("animated-vector", new gu9((byte) 2));
            hu9Var.a("animated-selector", new gu9((byte) 1));
            hu9Var.a("drawable", new gu9((byte) 0));
        }
    }

    public static void n(android.graphics.drawable.Drawable r4, defpackage.ba4 r5, int[] r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu9.n(android.graphics.drawable.Drawable, ba4, int[]):void");
    }

    public final void a(String str, gu9 gu9Var) {
        f4b f4bVar = this.b;
        if (f4bVar == null) {
            f4bVar = new f4b(0);
            this.b = f4bVar;
        }
        f4bVar.put(str, gu9Var);
    }

    public final synchronized void b(Context context, long j2, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            jv6 jv6Var = (jv6) this.d.get(context);
            if (jv6Var == null) {
                jv6Var = new jv6();
                this.d.put(context, jv6Var);
            }
            jv6Var.k(j2, new WeakReference(constantState));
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
                layerDrawable = fr.g(this, context, 2131165243);
            } else if (i2 == 2131230833) {
                layerDrawable = fr.g(this, context, 2131165244);
            } else if (i2 == 2131230835) {
                layerDrawable = fr.g(this, context, 2131165245);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j2, layerDrawable);
        }
        return layerDrawable;
    }

    public final synchronized Drawable e(Context context, long j2) {
        jv6 jv6Var = (jv6) this.d.get(context);
        if (jv6Var == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) jv6Var.f(j2);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            jv6Var.l(j2);
        }
        return null;
    }

    public final synchronized Drawable f(int i2, Context context, boolean z) {
        Drawable k;
        if (!this.f) {
            this.f = true;
            Drawable g = g(context, 2131230861);
            if (g == null || (!(g instanceof eyc) && !"android.graphics.drawable.VectorDrawable".equals(g.getClass().getName()))) {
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
            xx3.a(k);
        }
        return k;
    }

    public final synchronized Drawable g(Context context, int i2) {
        return f(i2, context, false);
    }

    public final synchronized ColorStateList i(Context context, int i2) {
        ColorStateList colorStateList;
        w6b w6bVar;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateList2 = null;
        if (weakHashMap != null && (w6bVar = (w6b) weakHashMap.get(context)) != null) {
            colorStateList = (ColorStateList) u4e.a(w6bVar, i2);
        } else {
            colorStateList = null;
        }
        if (colorStateList == null) {
            fr frVar = this.g;
            if (frVar != null) {
                colorStateList2 = frVar.h(context, i2);
            }
            if (colorStateList2 != null) {
                WeakHashMap weakHashMap2 = this.a;
                if (weakHashMap2 == null) {
                    weakHashMap2 = new WeakHashMap();
                    this.a = weakHashMap2;
                }
                w6b w6bVar2 = (w6b) weakHashMap2.get(context);
                if (w6bVar2 == null) {
                    w6bVar2 = new w6b();
                    this.a.put(context, w6bVar2);
                }
                w6bVar2.a(i2, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    public final Drawable k(Context context, int i2) {
        int next;
        f4b f4bVar = this.b;
        if (f4bVar != null && !f4bVar.isEmpty()) {
            w6b w6bVar = this.c;
            if (w6bVar != null) {
                String str = (String) u4e.a(w6bVar, i2);
                if (!"appcompat_skip_skip".equals(str)) {
                    if (str != null && this.b.get(str) == null) {
                        return null;
                    }
                } else {
                    return null;
                }
            } else {
                this.c = new w6b();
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
                            gu9 gu9Var = (gu9) this.b.get(name);
                            if (gu9Var != null) {
                                e = gu9Var.a(context, xml, asAttributeSet, context.getTheme());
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

    public final synchronized void l(fr frVar) {
        this.g = frVar;
    }

    public final android.graphics.drawable.Drawable m(android.content.Context r9, int r10, boolean r11, android.graphics.drawable.Drawable r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu9.m(android.content.Context, int, boolean, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
