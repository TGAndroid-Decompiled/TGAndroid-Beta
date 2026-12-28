package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class nzf extends qzf {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final pc4 f = new pc4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, rzf rzfVar) {
        ezf i = i(view);
        if (i != null) {
            i.b(rzfVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), rzfVar);
            }
        }
    }

    public static void f(View view, rzf rzfVar, g0g g0gVar, boolean z) {
        ezf i = i(view);
        if (i != null) {
            i.a = g0gVar;
            if (!z) {
                i.c(rzfVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), rzfVar, g0gVar, z);
            }
        }
    }

    public static void g(View view, g0g g0gVar, List list) {
        ezf i = i(view);
        if (i != null) {
            i.d(g0gVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), g0gVar, list);
            }
        }
    }

    public static void h(View view, rzf rzfVar, ck9 ck9Var) {
        ezf i = i(view);
        if (i != null) {
            i.e(rzfVar, ck9Var);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), rzfVar, ck9Var);
            }
        }
    }

    public static ezf i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof mzf) {
            return ((mzf) tag).a;
        }
        return null;
    }
}
