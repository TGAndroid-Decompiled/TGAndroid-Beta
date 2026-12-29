package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class h3g extends l3g {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final qc4 f = new qc4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, m3g m3gVar) {
        y2g i = i(view);
        if (i != null) {
            i.b(m3gVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), m3gVar);
            }
        }
    }

    public static void f(View view, m3g m3gVar, b4g b4gVar, boolean z) {
        y2g i = i(view);
        if (i != null) {
            i.a = b4gVar;
            if (!z) {
                i.c(m3gVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), m3gVar, b4gVar, z);
            }
        }
    }

    public static void g(View view, b4g b4gVar, List list) {
        y2g i = i(view);
        if (i != null) {
            i.d(b4gVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), b4gVar, list);
            }
        }
    }

    public static void h(View view, m3g m3gVar, ul9 ul9Var) {
        y2g i = i(view);
        if (i != null) {
            i.e(m3gVar, ul9Var);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), m3gVar, ul9Var);
            }
        }
    }

    public static y2g i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof g3g) {
            return ((g3g) tag).a;
        }
        return null;
    }
}
