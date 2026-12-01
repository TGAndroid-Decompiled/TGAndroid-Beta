package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class l7d extends o7d {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final ea4 f = new ea4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, p7d p7dVar) {
        c7d i = i(view);
        if (i != null) {
            i.b(p7dVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), p7dVar);
            }
        }
    }

    public static void f(View view, p7d p7dVar, e8d e8dVar, boolean z) {
        c7d i = i(view);
        if (i != null) {
            i.a = e8dVar;
            if (!z) {
                i.c(p7dVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), p7dVar, e8dVar, z);
            }
        }
    }

    public static void g(View view, e8d e8dVar, List list) {
        c7d i = i(view);
        if (i != null) {
            i.d(e8dVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), e8dVar, list);
            }
        }
    }

    public static void h(View view, p7d p7dVar, whb whbVar) {
        c7d i = i(view);
        if (i != null) {
            i.e(p7dVar, whbVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), p7dVar, whbVar);
            }
        }
    }

    public static c7d i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof k7d) {
            return ((k7d) tag).a;
        }
        return null;
    }
}
