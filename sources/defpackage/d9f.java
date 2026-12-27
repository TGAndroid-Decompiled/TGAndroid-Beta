package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class d9f extends g9f {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final fg4 f = new fg4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, h9f h9fVar) {
        u8f i = i(view);
        if (i != null) {
            i.b(h9fVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), h9fVar);
            }
        }
    }

    public static void f(View view, h9f h9fVar, w9f w9fVar, boolean z) {
        u8f i = i(view);
        if (i != null) {
            i.a = w9fVar;
            if (!z) {
                i.c(h9fVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), h9fVar, w9fVar, z);
            }
        }
    }

    public static void g(View view, w9f w9fVar, List list) {
        u8f i = i(view);
        if (i != null) {
            i.d(w9fVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), w9fVar, list);
            }
        }
    }

    public static void h(View view, h9f h9fVar, x5b x5bVar) {
        u8f i = i(view);
        if (i != null) {
            i.e(h9fVar, x5bVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), h9fVar, x5bVar);
            }
        }
    }

    public static u8f i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof c9f) {
            return ((c9f) tag).a;
        }
        return null;
    }
}
