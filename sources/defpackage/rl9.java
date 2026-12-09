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
public final class rl9 {
    public static rl9 i;
    public WeakHashMap a;
    public hua b;
    public uwa c;
    public final WeakHashMap d = new WeakHashMap(0);
    public TypedValue e;
    public boolean f;
    public dq g;
    public static final PorterDuff.Mode h = PorterDuff.Mode.SRC_IN;
    public static final pl9 j = new go6(6);

    public static synchronized rl9 d() {
        rl9 rl9Var;
        synchronized (rl9.class) {
            if (i == null) {
                rl9 rl9Var2 = new rl9();
                i = rl9Var2;
                j(rl9Var2);
            }
            rl9Var = i;
        }
        return rl9Var;
    }

    public static synchronized PorterDuffColorFilter h(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (rl9.class) {
            pl9 pl9Var = j;
            pl9Var.getClass();
            int i3 = (31 + i2) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) pl9Var.a(Integer.valueOf(mode.hashCode() + i3));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i2, mode);
                PorterDuffColorFilter porterDuffColorFilter2 = (PorterDuffColorFilter) pl9Var.b(Integer.valueOf(mode.hashCode() + i3), porterDuffColorFilter);
            }
        }
        return porterDuffColorFilter;
    }

    public static void j(rl9 rl9Var) {
        if (Build.VERSION.SDK_INT < 24) {
            rl9Var.a("vector", new ql9((byte) 3));
            rl9Var.a("animated-vector", new ql9((byte) 2));
            rl9Var.a("animated-selector", new ql9((byte) 1));
            rl9Var.a("drawable", new ql9((byte) 0));
        }
    }

    public static void n(android.graphics.drawable.Drawable r4, defpackage.o54 r5, int[] r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl9.n(android.graphics.drawable.Drawable, o54, int[]):void");
    }

    public final void a(String str, ql9 ql9Var) {
        hua huaVar = this.b;
        if (huaVar == null) {
            huaVar = new hua(0);
            this.b = huaVar;
        }
        huaVar.put(str, ql9Var);
    }

    public final synchronized void b(Context context, long j2, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            wn6 wn6Var = (wn6) this.d.get(context);
            if (wn6Var == null) {
                wn6Var = new wn6();
                this.d.put(context, wn6Var);
            }
            wn6Var.k(j2, new WeakReference(constantState));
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
                layerDrawable = dq.g(this, context, 2131165243);
            } else if (i2 == 2131230833) {
                layerDrawable = dq.g(this, context, 2131165244);
            } else if (i2 == 2131230835) {
                layerDrawable = dq.g(this, context, 2131165245);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j2, layerDrawable);
        }
        return layerDrawable;
    }

    public final synchronized Drawable e(Context context, long j2) {
        wn6 wn6Var = (wn6) this.d.get(context);
        if (wn6Var == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) wn6Var.f(j2);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            wn6Var.l(j2);
        }
        return null;
    }

    public final synchronized Drawable f(int i2, Context context, boolean z) {
        Drawable k;
        if (!this.f) {
            this.f = true;
            Drawable g = g(context, 2131230861);
            if (g == null || (!(g instanceof imc) && !"android.graphics.drawable.VectorDrawable".equals(g.getClass().getName()))) {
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
            nt3.a(k);
        }
        return k;
    }

    public final synchronized Drawable g(Context context, int i2) {
        return f(i2, context, false);
    }

    public final synchronized ColorStateList i(Context context, int i2) {
        ColorStateList colorStateList;
        uwa uwaVar;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateList2 = null;
        if (weakHashMap != null && (uwaVar = (uwa) weakHashMap.get(context)) != null) {
            colorStateList = (ColorStateList) drd.a(uwaVar, i2);
        } else {
            colorStateList = null;
        }
        if (colorStateList == null) {
            dq dqVar = this.g;
            if (dqVar != null) {
                colorStateList2 = dqVar.h(context, i2);
            }
            if (colorStateList2 != null) {
                WeakHashMap weakHashMap2 = this.a;
                if (weakHashMap2 == null) {
                    weakHashMap2 = new WeakHashMap();
                    this.a = weakHashMap2;
                }
                uwa uwaVar2 = (uwa) weakHashMap2.get(context);
                if (uwaVar2 == null) {
                    uwaVar2 = new uwa();
                    this.a.put(context, uwaVar2);
                }
                uwaVar2.a(i2, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    public final Drawable k(Context context, int i2) {
        int next;
        hua huaVar = this.b;
        if (huaVar != null && !huaVar.isEmpty()) {
            uwa uwaVar = this.c;
            if (uwaVar != null) {
                String str = (String) drd.a(uwaVar, i2);
                if (!"appcompat_skip_skip".equals(str)) {
                    if (str != null && this.b.get(str) == null) {
                        return null;
                    }
                } else {
                    return null;
                }
            } else {
                this.c = new uwa();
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
                            ql9 ql9Var = (ql9) this.b.get(name);
                            if (ql9Var != null) {
                                e = ql9Var.a(context, xml, asAttributeSet, context.getTheme());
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

    public final synchronized void l(dq dqVar) {
        this.g = dqVar;
    }

    public final android.graphics.drawable.Drawable m(android.content.Context r9, int r10, boolean r11, android.graphics.drawable.Drawable r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl9.m(android.content.Context, int, boolean, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
